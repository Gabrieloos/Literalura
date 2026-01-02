package com.alura.literalura.model;

import jakarta.persistence.*;

@Entity
@Table(name = "livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String idiomas;

    private Integer downloads;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "autor_id", nullable = true)
    private Autor autor;

    // ================= CONSTRUTORES =================

    public Livro() {
        // construtor padrão exigido pelo JPA
    }

    public Livro(String titulo, String idiomas, Integer downloads, Autor autor) {
        this.titulo = titulo;
        this.idiomas = idiomas;
        this.downloads = downloads;
        this.autor = autor;
    }

    // ================= GETTERS =================

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getIdiomas() {
        return idiomas;
    }

    public Integer getDownloads() {
        return downloads;
    }

    public Autor getAutor() {
        return autor;
    }
}
