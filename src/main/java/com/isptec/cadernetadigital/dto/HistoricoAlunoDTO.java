package com.isptec.cadernetadigital.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record HistoricoAlunoDTO(

        Long alunoId,
        String nomeAluno,
        String numeroProcesso,

        List<OcorrenciaHistorico> ocorrencias,

        List<MedidaHistorico> medidas

) {

    public record OcorrenciaHistorico(
            Long id,
            String tipo,
            String gravidade,
            String descricao,
            String local,
            String papel,
            LocalDateTime ocorridoEm
    ) {}

    public record MedidaHistorico(
            Long id,
            Long ocorrenciaId,
            String tipoMedida,
            String descricao,
            String estado,
            LocalDate dataInicio,
            LocalDate dataLimite,
            String observacoes,
            LocalDateTime atualizadoEm
    ) {}
}