package com.alura.bookverse.cli;


import com.alura.bookverse.dto.LivroDTO;
import com.alura.bookverse.service.AutorService;
import com.alura.bookverse.service.LivroService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class MenuCLI {

    private final LivroService livroService;
    private final AutorService autorService;

    public MenuCLI(LivroService livroService, AutorService autorService) {
        this.livroService = livroService;
        this.autorService = autorService;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        int op;
        do {
            System.out.println("""
                    \n==== BookVerse CLI ====
                    1 - Buscar & importar livro por título (Gutendex)
                    2 - Listar todos os livros
                    3 - Listar autores
                    4 - Listar autores vivos em um ano
                    5 - Contar livros por idioma (ISO 639-1)
                    0 - Sair
                    """);
            System.out.print("Escolha: ");
            op = safeInt(sc);

            try {
                switch (op) {
                    case 1 -> {
                        System.out.print("Título: ");
                        String titulo = sc.nextLine();
                        LivroDTO dto = livroService.importarPorTitulo(titulo);
                        System.out.println("Importado: " + dto);
                    }
                    case 2 -> {
                        List<LivroDTO> todos = livroService.listarTodos();
                        todos.forEach(l -> System.out.println(l.titulo() + " - " + l.idioma()));
                    }
                    case 3 -> autorService.listarTodos().forEach(a ->
                            System.out.println(a.nome() + " (" + a.anoNascimento() + " - " + a.anoFalecimento() + ")"));
                    case 4 -> {
                        System.out.print("Ano: ");
                        int ano = safeInt(sc);
                        autorService.listarVivosNoAno(ano)
                                .forEach(a -> System.out.println(a.nome()));
                    }
                    case 5 -> {
                        System.out.print("Idioma (ex: pt, en, es, fr): ");
                        String i = sc.nextLine();
                        long c = livroService.contarPorIdioma(i);
                        System.out.println("Total: " + c);
                    }
                    case 0 -> System.out.println("Até mais!");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (op != 0);
    }

    private int safeInt(Scanner sc) {
        String s = sc.nextLine();
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return -1; }
    }
}

