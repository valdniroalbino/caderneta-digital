package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.TipoOcorrencia;
import com.isptec.cadernetadigital.repository.TipoOcorrenciaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoOcorrenciaService {

    private final TipoOcorrenciaRepository tipoOcorrenciaRepository;

    public TipoOcorrenciaService(TipoOcorrenciaRepository tipoOcorrenciaRepository) {
        this.tipoOcorrenciaRepository = tipoOcorrenciaRepository;
    }

    public List<TipoOcorrencia> listarTodos() {
        return tipoOcorrenciaRepository.findAll();
    }

    public TipoOcorrencia buscarPorId(Long id) {
        return tipoOcorrenciaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tipo de ocorrencia nao encontrado com id: " + id));
    }

    public TipoOcorrencia criar(TipoOcorrencia tipo) {
          tipo.setId(null);
        if (tipo.getAtivo() == null) {
            tipo.setAtivo(true);
        }
        return tipoOcorrenciaRepository.save(tipo);
    }
}
