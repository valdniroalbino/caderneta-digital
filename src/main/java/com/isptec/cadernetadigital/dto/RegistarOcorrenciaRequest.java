package com.isptec.cadernetadigital.dto;

import com.isptec.cadernetadigital.entity.Ocorrencia;
import java.util.List;

/** Pedido único para registar a ocorrência e todos os intervenientes numa transação. */
public record RegistarOcorrenciaRequest(
        Ocorrencia ocorrencia,
        Long tipoOcorrenciaId,
        List<AlunoEnvolvido> alunos,
        List<ExternoEnvolvido> externos
) {
    public record AlunoEnvolvido(Long alunoId, String papel) {}
    public record ExternoEnvolvido(String nome, String papel, String observacoes, String contacto) {}
}