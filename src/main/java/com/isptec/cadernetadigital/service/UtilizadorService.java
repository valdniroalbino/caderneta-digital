package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.dto.CriarUtilizadorRequest;
import com.isptec.cadernetadigital.entity.Perfil;
import com.isptec.cadernetadigital.entity.Utilizador;
import com.isptec.cadernetadigital.repository.PerfilRepository;
import com.isptec.cadernetadigital.repository.UtilizadorRepository;
import com.isptec.cadernetadigital.dto.UtilizadorResponsavelDTO;
import java.util.Locale;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UtilizadorService {

    private final UtilizadorRepository utilizadorRepository;
    private final PerfilRepository perfilRepository;
    private final PasswordEncoder passwordEncoder;

    public UtilizadorService(
            UtilizadorRepository utilizadorRepository,
            PerfilRepository perfilRepository,
            PasswordEncoder passwordEncoder) {

        this.utilizadorRepository = utilizadorRepository;
        this.perfilRepository = perfilRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Utilizador> listarTodos() {
        return utilizadorRepository.findAll();
    }

    public Utilizador buscarPorId(Long id) {
        return utilizadorRepository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Utilizador não encontrado: " + id
                    )
                );
    }

    public Utilizador criar(CriarUtilizadorRequest dados) {

        if (dados.nome() == null || dados.nome().isBlank()
                || dados.email() == null || dados.email().isBlank()
                || dados.password() == null || dados.password().length() < 8
                || dados.perfilId() == null) {

            throw new IllegalArgumentException(
                "Preencha todos os campos. A palavra-passe deve ter pelo menos 8 caracteres."
            );
        }

        String email = dados.email().trim().toLowerCase();

        if (utilizadorRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                "Já existe um utilizador com este email."
            );
        }

        Perfil perfil = perfilRepository.findById(dados.perfilId())
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Perfil não encontrado."
                    )
                );

        Utilizador utilizador = new Utilizador();

        utilizador.setNome(dados.nome().trim());
        utilizador.setEmail(email);

        // A palavra-passe é armazenada através de BCrypt.
        utilizador.setPasswordHash(
                passwordEncoder.encode(dados.password())
        );

        utilizador.setPerfil(perfil);
        utilizador.setAtivo(true);
        utilizador.setAtualizadoEm(LocalDateTime.now());

        return utilizadorRepository.save(utilizador);
    }

    public List<UtilizadorResponsavelDTO> listarResponsaveis() {

        return utilizadorRepository
                .findAllByAtivoTrueOrderByNomeAsc()
                .stream()
                .filter(u -> u.getPerfil() != null)
                .filter(u -> !u.getPerfil().getNome()
                        .trim()
                        .toUpperCase(Locale.ROOT)
                        .equals("ADMINISTRADOR"))
                .map(u -> new UtilizadorResponsavelDTO(
                        u.getId(),
                        u.getNome()
                ))
                .toList();
    }

    public Utilizador desativar(Long id) {

        Utilizador utilizador = buscarPorId(id);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getName() != null
                && auth.getName().trim().equalsIgnoreCase(utilizador.getEmail())) {
            throw new IllegalStateException(
                "Não é possível desativar a própria conta autenticada."
            );
        }

        utilizador.setAtivo(false);
        utilizador.setAtualizadoEm(LocalDateTime.now());

        return utilizadorRepository.save(utilizador);
    }
}
