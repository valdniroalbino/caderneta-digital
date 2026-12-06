package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.Perfil;
import com.isptec.cadernetadigital.entity.Utilizador;
import com.isptec.cadernetadigital.repository.PerfilRepository;
import com.isptec.cadernetadigital.repository.UtilizadorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UtilizadorService {

    private final UtilizadorRepository utilizadorRepository;
    private final PerfilRepository perfilRepository;

    public UtilizadorService(UtilizadorRepository utilizadorRepository,
                             PerfilRepository perfilRepository) {
        this.utilizadorRepository = utilizadorRepository;
        this.perfilRepository = perfilRepository;
    }

    public List<Utilizador> listarTodos() {
        return utilizadorRepository.findAll();
    }

    public Utilizador buscarPorId(Long id) {
        return utilizadorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Utilizador nao encontrado com id: " + id));
    }

    public Utilizador criar(Utilizador utilizador, Long perfilId) {
        Perfil perfil = perfilRepository.findById(perfilId)
                .orElseThrow(() -> new IllegalArgumentException("Perfil nao encontrado com id: " + perfilId));
        utilizador.setPerfil(perfil);
        if (utilizador.getAtivo() == null) {
            utilizador.setAtivo(true);
        }
        if (utilizador.getPasswordHash() == null || utilizador.getPasswordHash().isBlank()) {
            utilizador.setPasswordHash("changeme-dev-hash");
        }
        if (utilizador.getAtualizadoEm() == null) {
            utilizador.setAtualizadoEm(LocalDateTime.now());
        }
        return utilizadorRepository.save(utilizador);
    }
}
