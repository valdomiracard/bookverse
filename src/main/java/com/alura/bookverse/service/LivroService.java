package com.alura.bookverse.service;

import com.alura.bookverse.client.GutendexClient;
import com.alura.bookverse.model.Autor;
import com.alura.bookverse.model.Livro;
import com.alura.bookverse.dto.LivroDTO;
import com.alura.bookverse.repository.LivroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LivroService {

    private final LivroRepository repo;
    private final AutorService autorService;
    private final GutendexClient gutendex;

    public LivroService(LivroRepository repo, AutorService autorService, GutendexClient gutendex) {
        this.repo = repo;
        this.autorService = autorService;
        this.gutendex = gutendex;
    }

    /** Lista todos os livros com autores carregados */
    @Transactional(readOnly = true)
    public List<LivroDTO> listarTodos() {
        return repo.findAll().stream()
                .map(LivroDTO::of)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<LivroDTO> buscarPorTitulo(String titulo) {
        return repo.findByTituloContainingIgnoreCase(titulo).stream()
                .map(LivroDTO::of)
                .toList();
    }

    @Transactional(readOnly = true)
    public long contarPorIdioma(String idioma) {
        return repo.countByIdiomaIgnoreCase(idioma);
    }

    @Transactional
    public LivroDTO importarPorTitulo(String titulo) {
        var opt = gutendex.buscarPrimeiroPorTitulo(titulo);
        if (opt.isEmpty())
            throw new IllegalArgumentException("Nenhum livro encontrado na Gutendex para: " + titulo);

        var b = opt.get();
        String idioma = (b.idiomas != null && !b.idiomas.isEmpty()) ? b.idiomas.get(0) : "nd";
        Integer downloads = b.downloads == null ? 0 : b.downloads;

        Livro livro = new Livro(b.titulo, idioma, downloads);

        if (b.autores != null) {
            for (var a : b.autores) {
                Autor autor = autorService.obterOuCriar(a.nome, a.nascimento, a.falecimento);

                boolean existe = repo.existsByTituloIgnoreCaseAndAutores_NomeIgnoreCase(b.titulo, autor.getNome());
                if (existe) {
                    var existentes = repo.findByTituloContainingIgnoreCase(b.titulo);
                    return existentes.stream().findFirst().map(LivroDTO::of)
                            .orElseThrow(() -> new IllegalStateException("Livro existente não encontrado."));
                }

                livro.addAutor(autor);
            }
        }

        Livro salvo = repo.save(livro);
        return LivroDTO.of(salvo);
    }
}
