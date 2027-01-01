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
        aluno.setId(null);   // nunca atualizar um aluno existente a partir do corpo do pedido
        if (aluno.getNome() == null || aluno.getNome().isBlank()
                || aluno.getNumeroProcesso() == null || aluno.getNumeroProcesso().isBlank()) {
            throw new IllegalArgumentException("Nome e numero de processo do aluno sao obrigatorios.");
        }
        aluno.setNome(aluno.getNome().trim());
        aluno.setNumeroProcesso(aluno.getNumeroProcesso().trim());
        if (turmaId != null) {
            aluno.setTurma(obterTurmaAtiva(turmaId, null));
        }
        if (aluno.getAtivo() == null) {
            aluno.setAtivo(true);
        }
        return alunoRepository.save(aluno);
    }

    public Aluno atualizar(Long id, Aluno dados, Long turmaId) {
        Aluno existente = buscarPorId(id);

        if (dados.getNumeroProcesso() != null && !dados.getNumeroProcesso().isBlank()) {
            existente.setNumeroProcesso(dados.getNumeroProcesso().trim());
        }
        if (dados.getNome() != null && !dados.getNome().isBlank()) {
            existente.setNome(dados.getNome().trim());
        }
        if (dados.getDataNascimento() != null) {
            existente.setDataNascimento(dados.getDataNascimento());
        }
        if (dados.getAtivo() != null) {
            existente.setAtivo(dados.getAtivo());
        }
        if (turmaId != null) {
            existente.setTurma(obterTurmaAtiva(turmaId, existente.getTurma()));
        }

        return alunoRepository.save(existente);
    }

    public Aluno desativar(Long id) {
        Aluno existente = buscarPorId(id);
        existente.setAtivo(false);
        return alunoRepository.save(existente);
    }

    // Devolve a turma pedida, recusando turmas desativadas.
    // Exceção: em edição, o aluno pode manter a turma onde já está, mesmo que tenha sido desativada.
    private Turma obterTurmaAtiva(Long turmaId, Turma turmaAtual) {
        Turma turma = turmaRepository.findById(turmaId)
                .orElseThrow(() -> new IllegalArgumentException("Turma nao encontrada com id: " + turmaId));
        boolean mantemAtual = turmaAtual != null && turmaAtual.getId().equals(turma.getId());
        if (!Boolean.TRUE.equals(turma.getAtiva()) && !mantemAtual) {
            throw new IllegalArgumentException("A turma " + turma.getCodigo() + " esta desativada.");
        }
        return turma;
    }
}
