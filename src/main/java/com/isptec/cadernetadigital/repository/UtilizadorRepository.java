package com.isptec.cadernetadigital.repository;

import com.isptec.cadernetadigital.entity.Utilizador;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;
public interface UtilizadorRepository extends JpaRepository<Utilizador, Long> {
    Optional<Utilizador> findByEmail(String email);

    boolean existsByEmail(String email);
    List<Utilizador> findAllByAtivoTrueOrderByNomeAsc();
}
