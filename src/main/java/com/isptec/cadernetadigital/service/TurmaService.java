package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.Turma;
import com.isptec.cadernetadigital.repository.TurmaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TurmaService {

    private final TurmaRepository turmaRepository;

    public TurmaService(TurmaRepository turmaRepository) {
        this.turmaRepository = turmaRepository;
    }

    public List<Turma> listarTodas() {
        return turmaRepository.findAll();
    }

    public Turma buscarPorId(Long id) {
        return turmaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Turma nao encontrada com id: " + id));
    }

    public Turma criar(Turma turma) {
        if (turma.getAtiva() == null) {
            turma.setAtiva(true);
        }
        return turmaRepository.save(turma);
    }
}
