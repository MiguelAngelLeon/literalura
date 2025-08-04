package com.alura.literalura.models;

import jakarta.persistence.*;


import java.util.List;


@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String titulo;
    @ManyToOne
    private Autor autor;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "libro_personajes", joinColumns = @JoinColumn(name = "libro_id"))
    @Column(name = "personaje")
    private List<String> personajes;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "libro_librerias", joinColumns = @JoinColumn(name = "libro_id"))
    @Column(name = "libreria")
    private List<String> librerias;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "libro_idiomas", joinColumns = @JoinColumn(name = "libro_id"))
    @Column(name = "idioma")
    private List<String> idiomas;
    private String derechos;
    private String medio;
    private Integer descargas;

    public Libro(){}
    public Libro(DatosLibros datos) {
        this.titulo = datos.titulo();
        this.personajes = datos.personajes();
        this.librerias = datos.librerias();
        this.idiomas = datos.idiomas();
        this.derechos = datos.derechos();
        this.medio = datos.medio();
        this.descargas = datos.descargas();
    }

    @Override
    public String toString() {
        return "Libro{"+
                "titulo='" + titulo + '\'' +
                ", autores=" + autor +
                ", idiomas=" + idiomas +
                ", descargas=" + descargas +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public List<String> getPersonajes() {
        return personajes;
    }

    public void setPersonajes(List<String> personajes) {
        this.personajes = personajes;
    }

    public List<String> getLibrerias() {
        return librerias;
    }

    public void setLibrerias(List<String> librerias) {
        this.librerias = librerias;
    }

    public List<String> getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(List<String> idiomas) {
        this.idiomas = idiomas;
    }

    public String getDerechos() {
        return derechos;
    }

    public void setDerechos(String derechos) {
        this.derechos = derechos;
    }

    public String getMedio() {
        return medio;
    }

    public void setMedio(String medio) {
        this.medio = medio;
    }

    public Integer getDescargas() {
        return descargas;
    }

    public void setDescargas(Integer descargas) {
        this.descargas = descargas;
    }
}
