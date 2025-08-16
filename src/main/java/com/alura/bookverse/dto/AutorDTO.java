package com.alura.bookverse.dto;


import com.alura.bookverse.model.Autor;

public record AutorDTO(
        Long id,
        String nome,
        Integer anoNascimento,
        Integer anoFalecimento
) {
    public static AutorDTO of(Autor a) {
        return new AutorDTO(a.getId(), a.getNome(), a.getAnoNascimento(), a.getAnoFalecimento());
    }
}

