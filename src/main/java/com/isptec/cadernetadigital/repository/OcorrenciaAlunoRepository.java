package com.isptec.cadernetadigital.repository;

import com.isptec.cadernetadigital.entity.OcorrenciaAluno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OcorrenciaAlunoRepository extends JpaRepository<OcorrenciaAluno, Long> {
    Optional<OcorrenciaAluno> findByOcorrenciaIdAndAlunoId(Long ocorrenciaId, Long alunoId);
}
