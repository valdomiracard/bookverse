package com.alura.bookverse.service;


import com.alura.bookverse.model.Autor;
import com.alura.bookverse.dto.AutorDTO;
import com.alura.bookverse.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository repo;

    public AutorService(AutorRepository repo) {
        this.repo = repo;
    }

    public Autor obterOuCriar(String nome, Integer nasc, Integer fal) {
        return repo.findByNomeIgnoreCase(nome)
                .orElseGet(() -> repo.save(new Autor(nome, nasc, fal)));
    }

    public List<AutorDTO> listarTodos() {
        return repo.findAll().stream().map(AutorDTO::of).toList();
    }

    public List<AutorDTO> listarVivosNoAno(int ano) {
        // lidar com possíveis nulos nos campos usando o método vivoEm
        return repo.findAll().stream()
                .filter(a -> a.vivoEm(ano))
                .map(AutorDTO::of)
                .toList();
    }
}

