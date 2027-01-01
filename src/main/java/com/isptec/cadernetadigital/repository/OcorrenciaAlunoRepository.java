package com.isptec.cadernetadigital.repository;

import com.isptec.cadernetadigital.entity.OcorrenciaAluno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OcorrenciaAlunoRepository
        extends JpaRepository<OcorrenciaAluno, Long> {

    boolean existsByOcorrenciaIdAndAlunoId(Long ocorrenciaId, Long alunoId);

    Optional<OcorrenciaAluno> findByOcorrenciaIdAndAlunoId(
            Long ocorrenciaId,
            Long alunoId
    );

    List<OcorrenciaAluno>
    findAllByAlunoIdOrderByOcorrencia_OcorridoEmDesc(Long alunoId);
}