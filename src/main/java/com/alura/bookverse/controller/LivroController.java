package com.alura.bookverse.controller;


import com.alura.bookverse.dto.LivroDTO;
import com.alura.bookverse.service.LivroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService livroService;

    // Injeção de dependência via construtor
    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @GetMapping
    public List<LivroDTO> listarLivros() {
        return livroService.listarTodos();
    }

    @GetMapping("/buscar")
    public List<LivroDTO> buscarLivro(@RequestParam String titulo) {
        return livroService.buscarPorTitulo(titulo);
    }

    /** Importa livro da Gutendex e salva no banco */
    @PostMapping("/importar")
    public LivroDTO importarLivro(@RequestParam String titulo) {
        return livroService.importarPorTitulo(titulo); // método correto da Service
    }

    @GetMapping("/idioma/{idioma}")
    public long contarPorIdioma(@PathVariable String idioma) {
        return livroService.contarPorIdioma(idioma);
    }
}
