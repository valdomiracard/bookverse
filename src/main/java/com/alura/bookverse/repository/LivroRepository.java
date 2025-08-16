package com.alura.bookverse.repository;


import com.alura.bookverse.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    List<Livro> findByTituloContainingIgnoreCase(String titulo);

    boolean existsByTituloIgnoreCaseAndAutores_NomeIgnoreCase(String titulo, String nomeAutor);

    long countByIdiomaIgnoreCase(String idioma);
}

