package dev.java10x.CRUD.Emakers.Model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String Titulo;
    private String Autor;

    public Livro() {
    }

    public Livro(String titulo,String autor) {
        this.Titulo = titulo;
        this.Autor = autor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    @ManyToMany(mappedBy = "livros")
    private Set<Pessoa> pessoas = new HashSet<>();

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String titulo) {
        Titulo = titulo;
    }

    public String getAutor() {
        return Autor;
    }

    public void setAutor(String autor) {
        Autor = autor;
    }
}
