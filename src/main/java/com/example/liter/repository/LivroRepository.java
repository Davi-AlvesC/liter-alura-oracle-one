package com.example.liter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.liter.model.Livro;
import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    List<Livro> findByIdioma(String idioma);
}
