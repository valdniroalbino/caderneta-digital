package com.isptec.cadernetadigital.repository;

import com.isptec.cadernetadigital.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}
