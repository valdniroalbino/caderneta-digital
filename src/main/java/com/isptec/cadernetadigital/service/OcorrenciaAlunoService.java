package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.Aluno;
import com.isptec.cadernetadigital.entity.Ocorrencia;
import com.isptec.cadernetadigital.entity.OcorrenciaAluno;
import com.isptec.cadernetadigital.repository.AlunoRepository;
import com.isptec.cadernetadigital.repository.OcorrenciaAlunoRepository;
import com.isptec.cadernetadigital.repository.OcorrenciaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class OcorrenciaAlunoService {

    private static final Set<String> PAPEIS_VALIDOS = Set.of("autor", "vitima", "testemunha");

    private final OcorrenciaAlunoRepository ocorrenciaAlunoRepository;
    private final OcorrenciaRepository ocorrenciaRepository;
    private final AlunoRepository alunoRepository;

    public OcorrenciaAlunoService(OcorrenciaAlunoRepository ocorrenciaAlunoRepository,
                                  OcorrenciaRepository ocorrenciaRepository,
                                  AlunoRepository alunoRepository) {
        this.ocorrenciaAlunoRepository = ocorrenciaAlunoRepository;
        this.ocorrenciaRepository = ocorrenciaRepository;
        this.alunoRepository = alunoRepository;
    }

    public List<OcorrenciaAluno> listarTodos() {
        return ocorrenciaAlunoRepository.findAll();
    }

    public OcorrenciaAluno associar(Long ocorrenciaId, Long alunoId, String papel) {
        Ocorrencia ocorrencia = ocorrenciaRepository.findById(ocorrenciaId)
                .orElseThrow(() -> new IllegalArgumentException("Ocorrencia nao encontrada com id: " + ocorrenciaId));
        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new IllegalArgumentException("Aluno nao encontrado com id: " + alunoId));

        if (!Boolean.TRUE.equals(aluno.getAtivo())) {
            throw new IllegalArgumentException("O aluno " + aluno.getNome() + " esta inativo e nao pode ser associado a uma ocorrencia.");
        }

        String papelNormalizado = papel == null ? "" : papel.trim().toLowerCase();
        if (!PAPEIS_VALIDOS.contains(papelNormalizado)) {
            throw new IllegalArgumentException("Papel invalido. Use: autor, vitima ou testemunha.");
        }

        if (ocorrenciaAlunoRepository.existsByOcorrenciaIdAndAlunoId(ocorrenciaId, alunoId)) {
            throw new IllegalArgumentException("O aluno ja esta associado a esta ocorrencia.");
        }

        OcorrenciaAluno vinculo = new OcorrenciaAluno();
        vinculo.setOcorrencia(ocorrencia);
        vinculo.setAluno(aluno);
        vinculo.setPapel(papelNormalizado);
        return ocorrenciaAlunoRepository.save(vinculo);
    }
}
