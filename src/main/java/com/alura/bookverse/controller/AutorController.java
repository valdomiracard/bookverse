package com.alura.bookverse.controller;



import com.alura.bookverse.dto.AutorDTO;
import com.alura.bookverse.service.AutorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutorController {

    private final AutorService autorService;

    // Injeção de dependência via construtor
    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @GetMapping
    public List<AutorDTO> listarAutores() {
        return autorService.listarTodos();
    }

    @GetMapping("/vivos/{ano}")
    public List<AutorDTO> listarAutoresVivos(@PathVariable int ano) {
        return autorService.listarVivosNoAno(ano);
    }
}


