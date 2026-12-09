package com.isptec.cadernetadigital.repository;

import com.isptec.cadernetadigital.entity.Medida;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MedidaRepository extends JpaRepository<Medida, Long> {
    List<Medida> findAllByAlunoIdOrderByAtualizadoEmDesc(Long alunoId);
}
