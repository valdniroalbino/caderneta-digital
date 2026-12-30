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
        turma.setId(null);   // nunca atualizar uma turma existente a partir do corpo do pedido
        if (turma.getCodigo() == null || turma.getCodigo().isBlank()
                || turma.getNome() == null || turma.getNome().isBlank()
                || turma.getAnoLetivo() == null || turma.getAnoLetivo().isBlank()) {
            throw new IllegalArgumentException("Codigo, nome e ano letivo da turma sao obrigatorios.");
        }
        if (turma.getAtiva() == null) {
            turma.setAtiva(true);
        }
        return turmaRepository.save(turma);
    }

        public Turma atualizar(Long id, Turma dados) {
        Turma existente = buscarPorId(id);
        if (dados.getCodigo() == null || dados.getCodigo().isBlank()
                || dados.getNome() == null || dados.getNome().isBlank()
                || dados.getAnoLetivo() == null || dados.getAnoLetivo().isBlank()) {
            throw new IllegalArgumentException("Codigo, nome e ano letivo da turma sao obrigatorios.");
        }
        existente.setCodigo(dados.getCodigo().trim().toUpperCase());
        existente.setNome(dados.getNome().trim());
        existente.setAnoLetivo(dados.getAnoLetivo().trim());
        existente.setCurso(dados.getCurso());
        existente.setClasse(dados.getClasse());
        existente.setTurno(dados.getTurno());
        return turmaRepository.save(existente);   // o estado (ativa) só muda em alterarEstado
    }

    public Turma alterarEstado(Long id, boolean ativa) {
        Turma existente = buscarPorId(id);
        existente.setAtiva(ativa);
        return turmaRepository.save(existente);
    }
}
