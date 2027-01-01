package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.Ocorrencia;
import com.isptec.cadernetadigital.entity.OcorrenciaAluno;
import com.isptec.cadernetadigital.entity.OcorrenciaExterno;
import com.isptec.cadernetadigital.entity.Aluno;
import com.isptec.cadernetadigital.dto.RegistarOcorrenciaRequest;
import com.isptec.cadernetadigital.repository.AlunoRepository;
import com.isptec.cadernetadigital.repository.OcorrenciaAlunoRepository;
import com.isptec.cadernetadigital.repository.OcorrenciaExternoRepository;
import org.springframework.transaction.annotation.Transactional;
import com.isptec.cadernetadigital.entity.TipoOcorrencia;
import com.isptec.cadernetadigital.entity.Utilizador;
import com.isptec.cadernetadigital.repository.OcorrenciaRepository;
import com.isptec.cadernetadigital.repository.TipoOcorrenciaRepository;
import com.isptec.cadernetadigital.repository.UtilizadorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Set;

@Service
public class OcorrenciaService {

    // Hora de Luanda: o servidor online corre em UTC, por isso "agora" tem de ser calculado neste fuso
    private static final ZoneId FUSO = ZoneId.of("Africa/Luanda");

    private static final Set<String> GRAVIDADES_VALIDAS = Set.of("leve", "grave", "muito grave");

    private final OcorrenciaRepository ocorrenciaRepository;
    private final TipoOcorrenciaRepository tipoOcorrenciaRepository;
    private final UtilizadorRepository utilizadorRepository;
    private final AlunoRepository alunoRepository;
    private final OcorrenciaAlunoRepository ocorrenciaAlunoRepository;
    private final OcorrenciaExternoRepository ocorrenciaExternoRepository;

    public OcorrenciaService(OcorrenciaRepository ocorrenciaRepository,
                             TipoOcorrenciaRepository tipoOcorrenciaRepository,
                             UtilizadorRepository utilizadorRepository,
                             AlunoRepository alunoRepository,
                             OcorrenciaAlunoRepository ocorrenciaAlunoRepository,
                             OcorrenciaExternoRepository ocorrenciaExternoRepository) {
        this.ocorrenciaRepository = ocorrenciaRepository;
        this.tipoOcorrenciaRepository = tipoOcorrenciaRepository;
        this.utilizadorRepository = utilizadorRepository;
        this.alunoRepository = alunoRepository;
        this.ocorrenciaAlunoRepository = ocorrenciaAlunoRepository;
        this.ocorrenciaExternoRepository = ocorrenciaExternoRepository;
    }

    public List<Ocorrencia> listarTodas() {
        return ocorrenciaRepository.findAll();
    }

    public Ocorrencia buscarPorId(Long id) {
        return ocorrenciaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ocorrencia nao encontrada com id: " + id));
    }

    public Ocorrencia criar(Ocorrencia ocorrencia, Long tipoOcorrenciaId, String emailRegistador) {
        ocorrencia.setId(null);   // nunca atualizar uma ocorrencia existente a partir do corpo do pedido
        if (ocorrencia.getDescricao() == null || ocorrencia.getDescricao().isBlank()) {
            throw new IllegalArgumentException("A descricao da ocorrencia e obrigatoria.");
        }
        if (ocorrencia.getGravidade() == null || !GRAVIDADES_VALIDAS.contains(ocorrencia.getGravidade().toLowerCase())) {
            throw new IllegalArgumentException("Gravidade invalida. Valores aceites: leve, grave, muito grave");
        }
        ocorrencia.setGravidade(ocorrencia.getGravidade().toLowerCase());

        TipoOcorrencia tipo = tipoOcorrenciaRepository.findById(tipoOcorrenciaId)
                .orElseThrow(() -> new IllegalArgumentException("Tipo de ocorrencia nao encontrado com id: " + tipoOcorrenciaId));
        ocorrencia.setTipoOcorrencia(tipo);

        // Quem regista e sempre o utilizador autenticado (nao vem do cliente)
        ocorrencia.setRegistadoPor(utilizadorAutenticado(emailRegistador));

        if (ocorrencia.getOcorridoEm() == null) {
            ocorrencia.setOcorridoEm(LocalDateTime.now(FUSO));   // hora de Luanda, não a do servidor
        } else if (ocorrencia.getOcorridoEm().isAfter(LocalDateTime.now(FUSO))) {
            throw new IllegalArgumentException("A data e hora da ocorrencia nao podem ser no futuro.");
        }
        if (ocorrencia.getLocal() != null && ocorrencia.getLocal().trim().length() > 150) {
            throw new IllegalArgumentException("O local nao pode ter mais de 150 caracteres.");
        }

        return ocorrenciaRepository.save(ocorrencia);
    }


    /**
     * Regista a ocorrência e os seus participantes numa única transação.
     * Se qualquer associação falhar, o Spring faz rollback de todas as gravações.
     */
    @Transactional(rollbackFor = Exception.class)
    public Ocorrencia criarCompleta(RegistarOcorrenciaRequest pedido, String emailRegistador) {
        if (pedido == null || pedido.ocorrencia() == null) {
            throw new IllegalArgumentException("Os dados da ocorrência são obrigatórios.");
        }
        if (pedido.tipoOcorrenciaId() == null) {
            throw new IllegalArgumentException("O tipo de ocorrência é obrigatório.");
        }
        if (pedido.alunos() == null || pedido.alunos().isEmpty()) {
            throw new IllegalArgumentException("Associe pelo menos um aluno à ocorrência.");
        }

        // Validar todos os participantes antes de iniciar as gravações.
        Set<Long> idsAlunos = new java.util.HashSet<>();
        for (RegistarOcorrenciaRequest.AlunoEnvolvido item : pedido.alunos()) {
            if (item == null || item.alunoId() == null) {
                throw new IllegalArgumentException("Todos os alunos devem ter um identificador válido.");
            }
            if (!idsAlunos.add(item.alunoId())) {
                throw new IllegalArgumentException("O mesmo aluno não pode ser associado duas vezes à ocorrência.");
            }
            String papel = item.papel() == null ? "" : item.papel().trim().toLowerCase();
            if (!Set.of("autor", "vitima", "testemunha").contains(papel)) {
                throw new IllegalArgumentException("Papel de aluno inválido: use autor, vitima ou testemunha.");
            }
            Aluno aluno = alunoRepository.findById(item.alunoId())
                    .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado: " + item.alunoId()));
            if (!Boolean.TRUE.equals(aluno.getAtivo())) {
                throw new IllegalArgumentException("O aluno " + aluno.getNome() + " está inativo.");
            }
        }

        if (pedido.externos() != null) {
            for (RegistarOcorrenciaRequest.ExternoEnvolvido item : pedido.externos()) {
                if (item == null || item.nome() == null || item.nome().isBlank()) {
                    throw new IllegalArgumentException("O nome de cada interveniente externo é obrigatório.");
                }
                String papel = item.papel() == null ? "" : item.papel().trim().toLowerCase();
                if (!Set.of("interveniente", "testemunha").contains(papel)) {
                    throw new IllegalArgumentException("Papel externo inválido: use interveniente ou testemunha.");
                }
            }
        }

        Ocorrencia ocorrencia = pedido.ocorrencia();
        ocorrencia.setId(null);
        Ocorrencia criada = criar(ocorrencia, pedido.tipoOcorrenciaId(), emailRegistador);

        for (RegistarOcorrenciaRequest.AlunoEnvolvido item : pedido.alunos()) {
            Aluno aluno = alunoRepository.findById(item.alunoId())
                    .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado: " + item.alunoId()));
            OcorrenciaAluno vinculo = new OcorrenciaAluno();
            vinculo.setOcorrencia(criada);
            vinculo.setAluno(aluno);
            vinculo.setPapel(item.papel().trim().toLowerCase());
            ocorrenciaAlunoRepository.save(vinculo);
        }

        if (pedido.externos() != null) {
            for (RegistarOcorrenciaRequest.ExternoEnvolvido item : pedido.externos()) {
                OcorrenciaExterno externo = new OcorrenciaExterno();
                externo.setOcorrencia(criada);
                externo.setNome(item.nome().trim());
                externo.setPapel(item.papel().trim().toLowerCase());
                externo.setObservacoes(item.observacoes());
                externo.setContacto(item.contacto());
                ocorrenciaExternoRepository.save(externo);
            }
        }
        return criada;
    }

    public Ocorrencia atualizar(Long id, Ocorrencia dados, Long tipoOcorrenciaId, String emailEditor) {
        Ocorrencia existente = buscarPorId(id);

        if (dados.getGravidade() != null && !dados.getGravidade().isBlank()) {
            String gravidadeNorm = dados.getGravidade().toLowerCase();
            if (!GRAVIDADES_VALIDAS.contains(gravidadeNorm)) {
                throw new IllegalArgumentException("Gravidade invalida. Valores aceites: leve, grave, muito grave");
            }
            existente.setGravidade(gravidadeNorm);
        }

        if (dados.getDescricao() != null && !dados.getDescricao().isBlank()) {
            existente.setDescricao(dados.getDescricao());
        }


        if (dados.getLocal() != null) {
            if (dados.getLocal().isBlank()) {
                throw new IllegalArgumentException("O local da ocorrencia nao pode ficar vazio.");
            }
            String local = dados.getLocal().trim();
            if (local.length() > 150) {
                throw new IllegalArgumentException("O local nao pode ter mais de 150 caracteres.");
            }
            existente.setLocal(local);
        }

        if (dados.getOcorridoEm() != null) {
            if (dados.getOcorridoEm().isAfter(LocalDateTime.now(FUSO))) {
                throw new IllegalArgumentException("A data e hora da ocorrencia nao podem ser no futuro.");
            }
            existente.setOcorridoEm(dados.getOcorridoEm());
        }

        if (tipoOcorrenciaId != null) {
            TipoOcorrencia tipo = tipoOcorrenciaRepository.findById(tipoOcorrenciaId)
                    .orElseThrow(() -> new IllegalArgumentException("Tipo de ocorrencia nao encontrado com id: " + tipoOcorrenciaId));
            existente.setTipoOcorrencia(tipo);
        }

        existente.setAlteradoPor(utilizadorAutenticado(emailEditor));

        existente.setAlteradoEm(LocalDateTime.now(FUSO));
        return ocorrenciaRepository.save(existente);
    }

    private Utilizador utilizadorAutenticado(String email) {
           Utilizador utilizador = utilizadorRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Utilizador autenticado nao encontrado: " + email));
                
            //verifica se a conta continua ativa
            if (!Boolean.TRUE.equals(utilizador.getAtivo())) {
                throw new IllegalArgumentException("Conta inativa ou revogada.");
            }
            return utilizador;
    }
}