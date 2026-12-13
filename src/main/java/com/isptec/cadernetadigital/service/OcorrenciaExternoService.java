package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.Ocorrencia;
import com.isptec.cadernetadigital.entity.OcorrenciaExterno;
import com.isptec.cadernetadigital.repository.OcorrenciaExternoRepository;
import com.isptec.cadernetadigital.repository.OcorrenciaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class OcorrenciaExternoService {

    private static final Set<String> PAPEIS_VALIDOS = Set.of("interveniente", "testemunha");

    private final OcorrenciaExternoRepository ocorrenciaExternoRepository;
    private final OcorrenciaRepository ocorrenciaRepository;

    public OcorrenciaExternoService(OcorrenciaExternoRepository ocorrenciaExternoRepository,
                                    OcorrenciaRepository ocorrenciaRepository) {
        this.ocorrenciaExternoRepository = ocorrenciaExternoRepository;
        this.ocorrenciaRepository = ocorrenciaRepository;
    }

    public List<OcorrenciaExterno> listarTodos() {
        return ocorrenciaExternoRepository.findAll();
    }

    public OcorrenciaExterno criar(OcorrenciaExterno externo, Long ocorrenciaId) {
        externo.setId(null);
        if (externo.getNome() == null || externo.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome do interveniente externo e obrigatorio.");
        }
        if (externo.getPapel() == null || externo.getPapel().isBlank()) {
            throw new IllegalArgumentException("Papel do interveniente externo e obrigatorio.");
        }
        String papelNorm = externo.getPapel().toLowerCase();
        if (!PAPEIS_VALIDOS.contains(papelNorm)) {
            throw new IllegalArgumentException("Papel invalido. Valores aceites: interveniente, testemunha");
        }
        externo.setPapel(papelNorm);

        Ocorrencia ocorrencia = ocorrenciaRepository.findById(ocorrenciaId)
                .orElseThrow(() -> new IllegalArgumentException("Ocorrencia nao encontrada com id: " + ocorrenciaId));
        externo.setOcorrencia(ocorrencia);
        return ocorrenciaExternoRepository.save(externo);
    }
}
