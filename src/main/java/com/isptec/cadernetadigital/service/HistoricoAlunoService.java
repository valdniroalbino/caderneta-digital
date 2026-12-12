package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.dto.HistoricoAlunoDTO;
import com.isptec.cadernetadigital.entity.Aluno;
import com.isptec.cadernetadigital.entity.Medida;
import com.isptec.cadernetadigital.entity.OcorrenciaAluno;

import com.isptec.cadernetadigital.repository.AlunoRepository;
import com.isptec.cadernetadigital.repository.MedidaRepository;
import com.isptec.cadernetadigital.repository.OcorrenciaAlunoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class HistoricoAlunoService {

    private final AlunoRepository alunoRepository;
    private final OcorrenciaAlunoRepository ocorrenciaAlunoRepository;
    private final MedidaRepository medidaRepository;

    public HistoricoAlunoService(
            AlunoRepository alunoRepository,
            OcorrenciaAlunoRepository ocorrenciaAlunoRepository,
            MedidaRepository medidaRepository) {

        this.alunoRepository = alunoRepository;
        this.ocorrenciaAlunoRepository = ocorrenciaAlunoRepository;
        this.medidaRepository = medidaRepository;
    }

    @Transactional(readOnly = true)
    public HistoricoAlunoDTO consultarHistorico(Long alunoId) {

        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Aluno não encontrado com ID: " + alunoId
                    )
                );

        List<OcorrenciaAluno> participacoes =
                ocorrenciaAlunoRepository
                        .findAllByAlunoIdOrderByOcorrencia_OcorridoEmDesc(
                                alunoId
                        );

        List<HistoricoAlunoDTO.OcorrenciaHistorico> ocorrencias =
                participacoes.stream()
                        .map(participacao -> {

                            var ocorrencia = participacao.getOcorrencia();

                            return new HistoricoAlunoDTO.OcorrenciaHistorico(
                                    ocorrencia.getId(),
                                    ocorrencia.getTipoOcorrencia().getNome(),
                                    ocorrencia.getGravidade(),
                                    ocorrencia.getDescricao(),
                                    ocorrencia.getLocal(),
                                    participacao.getPapel(),
                                    ocorrencia.getOcorridoEm()
                            );
                        })
                        .toList();

        List<Medida> medidasEncontradas =
                medidaRepository
                        .findAllByAlunoIdOrderByAtualizadoEmDesc(alunoId);

        List<HistoricoAlunoDTO.MedidaHistorico> medidas =
                medidasEncontradas.stream()
                        .map(medida ->
                            new HistoricoAlunoDTO.MedidaHistorico(
                                    medida.getId(),
                                    medida.getOcorrencia().getId(),
                                    medida.getTipoMedida().getNome(),
                                    medida.getDescricao(),
                                    medida.getEstado(),
                                    medida.getDataInicio(),
                                    medida.getDataLimite(),
                                    medida.getObservacoes(),
                                    medida.getAtualizadoEm()
                            )
                        )
                        .toList();

        return new HistoricoAlunoDTO(
                aluno.getId(),
                aluno.getNome(),
                aluno.getNumeroProcesso(),
                ocorrencias,
                medidas
        );
    }
}