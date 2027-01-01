package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.Turma;
import com.isptec.cadernetadigital.repository.TurmaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class TurmaService {

    private final TurmaRepository turmaRepository;
    private static final Pattern ANO_LETIVO = Pattern.compile("^(\\d{4})/(\\d{4})$");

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
        validarENormalizar(turma);
        if (turma.getAtiva() == null) {
            turma.setAtiva(true);
        }
        return turmaRepository.save(turma);
    }

    public Turma atualizar(Long id, Turma dados) {
        Turma existente = buscarPorId(id);
        validarENormalizar(dados);
        existente.setCodigo(dados.getCodigo());
        existente.setNome(dados.getNome());
        existente.setAnoLetivo(dados.getAnoLetivo());
        existente.setCurso(dados.getCurso());
        existente.setClasse(dados.getClasse());
        existente.setTurno(dados.getTurno());
        return turmaRepository.save(existente);   // o estado (ativa) só muda em alterarEstado
    }

    // Regras comuns a criar e editar: campos obrigatórios, normalização e formato do ano letivo
    private void validarENormalizar(Turma t) {
        if (t.getCodigo() == null || t.getCodigo().isBlank()
                || t.getNome() == null || t.getNome().isBlank()
                || t.getAnoLetivo() == null || t.getAnoLetivo().isBlank()) {
            throw new IllegalArgumentException("Codigo, nome e ano letivo da turma sao obrigatorios.");
        }
        t.setCodigo(t.getCodigo().trim().toUpperCase());
        t.setNome(t.getNome().trim());
        t.setAnoLetivo(t.getAnoLetivo().trim());

        Matcher ano = ANO_LETIVO.matcher(t.getAnoLetivo());
        if (!ano.matches() || Integer.parseInt(ano.group(2)) != Integer.parseInt(ano.group(1)) + 1) {
            throw new IllegalArgumentException("O ano letivo deve ter o formato 2026/2027.");
        }
    }

    public Turma alterarEstado(Long id, boolean ativa) {
        Turma existente = buscarPorId(id);
        existente.setAtiva(ativa);
        return turmaRepository.save(existente);
    }
}
