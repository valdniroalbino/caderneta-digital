package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.Aluno;
import com.isptec.cadernetadigital.entity.Turma;
import com.isptec.cadernetadigital.repository.AlunoRepository;
import com.isptec.cadernetadigital.repository.TurmaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final TurmaRepository turmaRepository;

    public AlunoService(AlunoRepository alunoRepository, TurmaRepository turmaRepository) {
        this.alunoRepository = alunoRepository;
        this.turmaRepository = turmaRepository;
    }

    public List<Aluno> listarTodos() {
        return alunoRepository.findAll();
    }

    public Aluno buscarPorId(Long id) {
        return alunoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Aluno nao encontrado com id: " + id));
    }

    public Aluno criar(Aluno aluno, Long turmaId) {
        if (turmaId != null) {
            Turma turma = turmaRepository.findById(turmaId)
                    .orElseThrow(() -> new IllegalArgumentException("Turma nao encontrada com id: " + turmaId));
            aluno.setTurma(turma);
        }
        if (aluno.getAtivo() == null) {
            aluno.setAtivo(true);
        }
        return alunoRepository.save(aluno);
    }
}
