package com.example.liter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.liter.model.Autor;
import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    List<Autor> findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(Integer ano, Integer ano2);
}
