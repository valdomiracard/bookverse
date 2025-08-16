package com.alura.bookverse.model;


import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Integer anoNascimento;
    private Integer anoFalecimento;

    @ManyToMany(mappedBy = "autores")
    private Set<Livro> livros = new HashSet<>();

    public Autor() {}

    public Autor(String nome, Integer anoNascimento, Integer anoFalecimento) {
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.anoFalecimento = anoFalecimento;
    }

    public boolean vivoEm(Integer ano) {
        if (ano == null) return false;
        Integer nasc = this.anoNascimento;
        Integer fal = this.anoFalecimento;
        boolean aposNasc = (nasc == null) || (ano >= nasc);
        boolean antesFal = (fal == null) || (ano <= fal);
        return aposNasc && antesFal;
    }

    // getters/setters
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public Integer getAnoNascimento() { return anoNascimento; }
    public Integer getAnoFalecimento() { return anoFalecimento; }
    public Set<Livro> getLivros() { return livros; }
    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setAnoNascimento(Integer anoNascimento) { this.anoNascimento = anoNascimento; }
    public void setAnoFalecimento(Integer anoFalecimento) { this.anoFalecimento = anoFalecimento; }
    public void setLivros(Set<Livro> livros) { this.livros = livros; }

    @Override public boolean equals(Object o) {
        if (this == o) return true; if (!(o instanceof Autor a)) return false;
        return Objects.equals(nome, a.nome) &&
                Objects.equals(anoNascimento, a.anoNascimento) &&
                Objects.equals(anoFalecimento, a.anoFalecimento);
    }
    @Override public int hashCode() { return Objects.hash(nome, anoNascimento, anoFalecimento); }
}
