package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.Ocorrencia;
import com.isptec.cadernetadigital.entity.TipoOcorrencia;
import com.isptec.cadernetadigital.repository.OcorrenciaRepository;
import com.isptec.cadernetadigital.repository.TipoOcorrenciaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
public class OcorrenciaService {

    private static final Set<String> GRAVIDADES_VALIDAS = Set.of("leve", "grave", "muito grave");

    private final OcorrenciaRepository ocorrenciaRepository;
    private final TipoOcorrenciaRepository tipoOcorrenciaRepository;

    public OcorrenciaService(OcorrenciaRepository ocorrenciaRepository,
                              TipoOcorrenciaRepository tipoOcorrenciaRepository) {
        this.ocorrenciaRepository = ocorrenciaRepository;
        this.tipoOcorrenciaRepository = tipoOcorrenciaRepository;
    }

    public List<Ocorrencia> listarTodas() {
        return ocorrenciaRepository.findAll();
    }

    public Ocorrencia buscarPorId(Long id) {
        return ocorrenciaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ocorrencia nao encontrada com id: " + id));
    }

    public Ocorrencia criar(Ocorrencia ocorrencia, Long tipoOcorrenciaId) {
        if (tipoOcorrenciaId == null) {
            throw new IllegalArgumentException("tipoOcorrenciaId e obrigatorio.");
        }
        TipoOcorrencia tipo = tipoOcorrenciaRepository.findById(tipoOcorrenciaId)
                .orElseThrow(() -> new IllegalArgumentException("Tipo de ocorrencia nao encontrado com id: " + tipoOcorrenciaId));

        String gravidade = ocorrencia.getGravidade() == null ? "" : ocorrencia.getGravidade().trim().toLowerCase();
        if (!GRAVIDADES_VALIDAS.contains(gravidade)) {
            throw new IllegalArgumentException("Gravidade invalida. Use: leve, grave ou muito grave.");
        }

        ocorrencia.setTipoOcorrencia(tipo);
        ocorrencia.setGravidade(gravidade);
        if (ocorrencia.getOcorridoEm() == null) {
            ocorrencia.setOcorridoEm(LocalDateTime.now());
        }
        return ocorrenciaRepository.save(ocorrencia);
    }
}
