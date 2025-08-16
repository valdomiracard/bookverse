package com.alura.bookverse.dto;

import com.alura.bookverse.model.Livro;
import com.alura.bookverse.model.Autor;

import java.util.List;
import java.util.stream.Collectors;

public record LivroDTO(
        String titulo,
        String idioma,
        Integer downloadCount,
        List<String> autores
) {
    public static LivroDTO of(Livro livro) {
        List<String> nomesAutores = livro.getAutores() == null ? List.of()
                : livro.getAutores().stream()
                .map(Autor::getNome)
                .collect(Collectors.toList());

        return new LivroDTO(
                livro.getTitulo(),
                livro.getIdioma(),
                livro.getDownloadCount(),
                nomesAutores
        );
    }
}
