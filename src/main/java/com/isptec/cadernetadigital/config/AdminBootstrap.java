package com.isptec.cadernetadigital.config;

import com.isptec.cadernetadigital.entity.Perfil;
import com.isptec.cadernetadigital.entity.Utilizador;
import com.isptec.cadernetadigital.repository.PerfilRepository;
import com.isptec.cadernetadigital.repository.UtilizadorRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
public class AdminBootstrap {

    @Bean
    CommandLineRunner criarAdministradorInicial(
            UtilizadorRepository utilizadorRepository,
            PerfilRepository perfilRepository,
            PasswordEncoder passwordEncoder,

            @Value("${app.admin.email:}") String email,
            @Value("${app.admin.password:}") String password,
            @Value("${app.admin.nome:Administrador}") String nome) {

        return args -> {

            if (email.isBlank() || password.isBlank()) {
                return;
            }

            String emailNormalizado = email.trim().toLowerCase();

            if (utilizadorRepository.existsByEmail(emailNormalizado)) {
                return;
            }

            Perfil perfil = perfilRepository.findAll()
                    .stream()
                    .filter(p -> p.getNome()
                            .equalsIgnoreCase("ADMINISTRADOR"))
                    .findFirst()
                    .orElseThrow(() ->
                        new IllegalStateException(
                            "O perfil ADMINISTRADOR não existe na base de dados."
                        )
                    );

            Utilizador administrador = new Utilizador();

            administrador.setNome(nome);
            administrador.setEmail(emailNormalizado);
            administrador.setPasswordHash(
                    passwordEncoder.encode(password)
            );
            administrador.setPerfil(perfil);
            administrador.setAtivo(true);
            administrador.setAtualizadoEm(LocalDateTime.now());

            utilizadorRepository.save(administrador);
        };
    }
}