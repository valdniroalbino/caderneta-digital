package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.Perfil;
import com.isptec.cadernetadigital.repository.PerfilRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerfilService {

    private final PerfilRepository perfilRepository;

    public PerfilService(PerfilRepository perfilRepository) {
        this.perfilRepository = perfilRepository;
    }

    public List<Perfil> listarTodos() {
        return perfilRepository.findAll();
    }

    public Perfil criar(Perfil perfil) {
         perfil.setId(null);
        return perfilRepository.save(perfil);
    }
}
