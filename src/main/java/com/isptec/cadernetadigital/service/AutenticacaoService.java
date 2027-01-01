package com.isptec.cadernetadigital.service;

import com.isptec.cadernetadigital.entity.Utilizador;
import com.isptec.cadernetadigital.repository.UtilizadorRepository;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Locale;

import org.springframework.transaction.annotation.Transactional;

@Service
public class AutenticacaoService implements UserDetailsService {

    private final UtilizadorRepository utilizadorRepository;

    public AutenticacaoService(
            UtilizadorRepository utilizadorRepository) {
        this.utilizadorRepository = utilizadorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        String emailNormalizado = email == null
                ? ""
                : email.trim().toLowerCase(Locale.ROOT);

        Utilizador utilizador = utilizadorRepository
                .findByEmail(emailNormalizado)
                .orElseThrow(() ->
                    new UsernameNotFoundException(
                        "Utilizador não encontrado."
                    )
                );

        if (!Boolean.TRUE.equals(utilizador.getAtivo())) {
            throw new UsernameNotFoundException(
                "Esta conta encontra-se desativada."
            );
        }

        String perfil = utilizador.getPerfil()
                .getNome()
                .trim()
                .toUpperCase(Locale.ROOT)
                .replaceAll("[^A-Z0-9]+", "_");

        return User.withUsername(utilizador.getEmail())
                .password(utilizador.getPasswordHash())
                .authorities("ROLE_" + perfil)
                .build();
    }
}