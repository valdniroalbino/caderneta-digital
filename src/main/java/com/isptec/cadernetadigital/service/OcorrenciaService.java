package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.Ocorrencia;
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

    public OcorrenciaService(OcorrenciaRepository ocorrenciaRepository,
                             TipoOcorrenciaRepository tipoOcorrenciaRepository,
                             UtilizadorRepository utilizadorRepository) {
        this.ocorrenciaRepository = ocorrenciaRepository;
        this.tipoOcorrenciaRepository = tipoOcorrenciaRepository;
        this.utilizadorRepository = utilizadorRepository;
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

        // Quem regista e sempre o utilizador autenticado e ativo (nao vem do cliente)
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
                .orElseThrow(() -> new IllegalArgumentException("Utilizador autenticado nao encontrado."));
        if (!Boolean.TRUE.equals(utilizador.getAtivo())) {
            throw new IllegalStateException("Conta inativa ou revogada.");
        }
        return utilizador;
    }
}
