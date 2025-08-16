package com.alura.bookverse.model;



import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    /** código ISO 639-1 minúsculo (ex.: "en","pt","es","fr") */
    private String idioma;

    private Integer downloadCount;

    @ManyToMany
    @JoinTable(
            name = "livro_autor",
            joinColumns = @JoinColumn(name = "livro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private Set<Autor> autores = new HashSet<>();

    public Livro() {}

    public Livro(String titulo, String idioma, Integer downloadCount) {
        this.titulo = titulo;
        this.idioma = idioma;
        this.downloadCount = downloadCount;
    }

    public void addAutor(Autor a) { this.autores.add(a); }

    // getters/setters
    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getIdioma() { return idioma; }
    public Integer getDownloadCount() { return downloadCount; }
    public Set<Autor> getAutores() { return autores; }
    public void setId(Long id) { this.id = id; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
    public void setDownloadCount(Integer downloadCount) { this.downloadCount = downloadCount; }
    public void setAutores(Set<Autor> autores) { this.autores = autores; }

    @Override public boolean equals(Object o) {
        if (this == o) return true; if (!(o instanceof Livro l)) return false;
        return Objects.equals(titulo, l.titulo) && Objects.equals(idioma, l.idioma);
    }
    @Override public int hashCode() { return Objects.hash(titulo, idioma); }
}

