package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.Ocorrencia;
import com.isptec.cadernetadigital.entity.TipoOcorrencia;
import com.isptec.cadernetadigital.entity.Utilizador;
import com.isptec.cadernetadigital.repository.OcorrenciaRepository;
import com.isptec.cadernetadigital.repository.TipoOcorrenciaRepository;
import com.isptec.cadernetadigital.repository.UtilizadorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
public class OcorrenciaService {

    private static final Set<String> GRAVIDADES_VALIDAS = Set.of("leve", "grave", "muito grave");

    private final OcorrenciaRepository ocorrenciaRepository;
    private final TipoOcorrenciaRepository tipoOcorrenciaRepository;
    private final UtilizadorRepository utilizadorRepository;

    public OcorrenciaService(OcorrenciaRepository ocorrenciaRepository,
                             TipoOcorrenciaRepository tipoOcorrenciaRepository,
                             UtilizadorRepository utilizadorRepository) {
        this.ocorrenciaRepository = ocorrenciaRepository;
        this.tipoOcorrenciaRepository = tipoOcorrenciaRepository;
        this.utilizadorRepository = utilizadorRepository;
    }

    public List<Ocorrencia> listarTodas() {
        return ocorrenciaRepository.findAll();
    }

    public Ocorrencia buscarPorId(Long id) {
        return ocorrenciaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ocorrencia nao encontrada com id: " + id));
    }

    public Ocorrencia criar(Ocorrencia ocorrencia, Long tipoOcorrenciaId, Long registadoPorId) {
        if (ocorrencia.getGravidade() == null || !GRAVIDADES_VALIDAS.contains(ocorrencia.getGravidade().toLowerCase())) {
            throw new IllegalArgumentException("Gravidade invalida. Valores aceites: leve, grave, muito grave");
        }
        ocorrencia.setGravidade(ocorrencia.getGravidade().toLowerCase());

        TipoOcorrencia tipo = tipoOcorrenciaRepository.findById(tipoOcorrenciaId)
                .orElseThrow(() -> new IllegalArgumentException("Tipo de ocorrencia nao encontrado com id: " + tipoOcorrenciaId));
        ocorrencia.setTipoOcorrencia(tipo);

        if (registadoPorId != null) {
            Utilizador registadoPor = utilizadorRepository.findById(registadoPorId)
                    .orElseThrow(() -> new IllegalArgumentException("Utilizador nao encontrado com id: " + registadoPorId));
            ocorrencia.setRegistadoPor(registadoPor);
        }

        if (ocorrencia.getOcorridoEm() == null) {
            ocorrencia.setOcorridoEm(LocalDateTime.now());
        }

        return ocorrenciaRepository.save(ocorrencia);
    }

    public Ocorrencia atualizar(Long id, Ocorrencia dados, Long tipoOcorrenciaId, Long alteradoPorId) {
        Ocorrencia existente = buscarPorId(id);

        if (dados.getGravidade() != null && !dados.getGravidade().isBlank()) {
            String gravidadeNorm = dados.getGravidade().toLowerCase();
            if (!GRAVIDADES_VALIDAS.contains(gravidadeNorm)) {
                throw new IllegalArgumentException("Gravidade invalida. Valores aceites: leve, grave, muito grave");
            }
            existente.setGravidade(gravidadeNorm);
        }

        if (dados.getDescricao() != null && !dados.getDescricao().isBlank()) {
            existente.setDescricao(dados.getDescricao());
        }

        if (tipoOcorrenciaId != null) {
            TipoOcorrencia tipo = tipoOcorrenciaRepository.findById(tipoOcorrenciaId)
                    .orElseThrow(() -> new IllegalArgumentException("Tipo de ocorrencia nao encontrado com id: " + tipoOcorrenciaId));
            existente.setTipoOcorrencia(tipo);
        }

        if (alteradoPorId != null) {
            Utilizador alteradoPor = utilizadorRepository.findById(alteradoPorId)
                    .orElseThrow(() -> new IllegalArgumentException("Utilizador nao encontrado com id: " + alteradoPorId));
            existente.setAlteradoPor(alteradoPor);
        }

        existente.setAlteradoEm(LocalDateTime.now());
        return ocorrenciaRepository.save(existente);
    }
}
