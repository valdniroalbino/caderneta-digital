package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.TipoMedida;
import com.isptec.cadernetadigital.repository.TipoMedidaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoMedidaService {

    private final TipoMedidaRepository tipoMedidaRepository;

    public TipoMedidaService(TipoMedidaRepository tipoMedidaRepository) {
        this.tipoMedidaRepository = tipoMedidaRepository;
    }

    public List<TipoMedida> listarTodos() {
        return tipoMedidaRepository.findAll();
    }

    public TipoMedida buscarPorId(Long id) {
        return tipoMedidaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tipo de medida nao encontrado com id: " + id));
    }

    public TipoMedida criar(TipoMedida tipo) {
             tipo.setId(null);
        if (tipo.getApoio() == null) {
            tipo.setApoio(false);
        }
        if (tipo.getAtivo() == null) {
            tipo.setAtivo(true);
        }
        return tipoMedidaRepository.save(tipo);
    }
}
