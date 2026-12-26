package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.*;
import com.isptec.cadernetadigital.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
public class MedidaService {

    private static final Set<String> ESTADOS_VALIDOS = Set.of("pendente", "cumprida", "nao_cumprida");

    private final MedidaRepository medidaRepository;
    private final OcorrenciaRepository ocorrenciaRepository;
    private final AlunoRepository alunoRepository;
    private final TipoMedidaRepository tipoMedidaRepository;
    private final UtilizadorRepository utilizadorRepository;
    private final OcorrenciaAlunoRepository ocorrenciaAlunoRepository;

    public MedidaService(MedidaRepository medidaRepository,
                         OcorrenciaRepository ocorrenciaRepository,
                         AlunoRepository alunoRepository,
                         TipoMedidaRepository tipoMedidaRepository,
                         UtilizadorRepository utilizadorRepository,
                         OcorrenciaAlunoRepository ocorrenciaAlunoRepository) {
        this.medidaRepository = medidaRepository;
        this.ocorrenciaRepository = ocorrenciaRepository;
        this.alunoRepository = alunoRepository;
        this.tipoMedidaRepository = tipoMedidaRepository;
        this.utilizadorRepository = utilizadorRepository;
        this.ocorrenciaAlunoRepository = ocorrenciaAlunoRepository;
    }

    public List<Medida> listarTodas() {
        return medidaRepository.findAll();
    }

    public Medida criar(Medida medida, Long ocorrenciaId, Long alunoId, Long tipoMedidaId, String emailResponsavel) {
        medida.setId(null);   // nunca atualizar uma medida existente a partir do corpo do pedido

        Ocorrencia ocorrencia = ocorrenciaRepository.findById(ocorrenciaId)
                .orElseThrow(() -> new IllegalArgumentException("Ocorrencia nao encontrada com id: " + ocorrenciaId));
        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new IllegalArgumentException("Aluno nao encontrado com id: " + alunoId));
        if (!Boolean.TRUE.equals(aluno.getAtivo())) {
            throw new IllegalArgumentException("O aluno esta inativo e nao pode receber medidas.");
        }
        TipoMedida tipoMedida = tipoMedidaRepository.findById(tipoMedidaId)
                .orElseThrow(() -> new IllegalArgumentException("Tipo de medida nao encontrado com id: " + tipoMedidaId));
        if (Boolean.FALSE.equals(tipoMedida.getAtivo())) {
            throw new IllegalArgumentException("Este tipo de medida esta inativo.");
        }
        // O responsavel e sempre o utilizador autenticado (nao vem do cliente)
        Utilizador responsavel = utilizadorRepository.findByEmail(emailResponsavel)
                .orElseThrow(() -> new IllegalArgumentException("Utilizador autenticado nao encontrado."));
        if (!Boolean.TRUE.equals(responsavel.getAtivo())) { throw new IllegalStateException("Conta inativa ou revogada."); }

        OcorrenciaAluno participacao = ocorrenciaAlunoRepository.findByOcorrenciaIdAndAlunoId(ocorrenciaId, alunoId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "O aluno com id " + alunoId + " nao esta associado a ocorrencia com id " + ocorrenciaId));

        String papel = participacao.getPapel() == null ? "" : participacao.getPapel().trim().toLowerCase();
        boolean isMedidaApoio = Boolean.TRUE.equals(tipoMedida.getApoio());
        if (!isMedidaApoio && !"autor".equals(papel)) {
            throw new IllegalArgumentException(
                    "Medida disciplinar nao permitida para aluno com papel '" + papel + "' na ocorrencia.");
        }

        if (medida.getDataInicio() != null && medida.getDataLimite() != null
                && medida.getDataInicio().isAfter(medida.getDataLimite())) {
            throw new IllegalArgumentException("A data de inicio nao pode ser posterior a data limite.");
        }
        // Tolerancia de 1 dia: o frontend calcula "hoje" em UTC e o servidor na hora local
        if (medida.getDataLimite() != null && medida.getDataLimite().isBefore(LocalDate.now().minusDays(1))) {
            throw new IllegalArgumentException("O prazo nao pode ser anterior a hoje.");
        }

        String estado = (medida.getEstado() == null || medida.getEstado().isBlank())
                ? "pendente"
                : medida.getEstado().trim().toLowerCase();
        if (!ESTADOS_VALIDOS.contains(estado)) {
            throw new IllegalArgumentException("Estado invalido. Use: pendente, cumprida ou nao_cumprida.");
        }

        medida.setOcorrencia(ocorrencia);
        medida.setAluno(aluno);
        medida.setTipoMedida(tipoMedida);
        medida.setResponsavel(responsavel);
        medida.setDescricao(medida.getDescricao() != null ? medida.getDescricao().trim() : null);
        medida.setDataInicio(medida.getDataInicio());
        medida.setDataLimite(medida.getDataLimite());
        medida.setEstado(estado);
        medida.setAtualizadoEm(LocalDateTime.now());
        return medidaRepository.save(medida);
    }

    public Medida atualizarEstado(Long id, String novoEstado, String observacoes, String emailEditor) {
        Medida medida = medidaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Medida nao encontrada com id: " + id));

        String estadoNormalizado = novoEstado == null ? "" : novoEstado.trim().toLowerCase();
        if (!ESTADOS_VALIDOS.contains(estadoNormalizado)) {
            throw new IllegalArgumentException("Estado invalido. Use: pendente, cumprida ou nao_cumprida.");
        }

        Utilizador editor = utilizadorRepository.findByEmail(emailEditor)
                .orElseThrow(() -> new IllegalArgumentException("Utilizador autenticado nao encontrado."));
        if (!Boolean.TRUE.equals(editor.getAtivo())) { throw new IllegalStateException("Conta inativa ou revogada."); }
        medida.setAlteradoPor(editor);
        if (observacoes != null && !observacoes.isBlank()) {
            medida.setObservacoes(observacoes);
        }

        medida.setEstado(estadoNormalizado);
        medida.setAtualizadoEm(LocalDateTime.now());
        return medidaRepository.save(medida);
    }
}
