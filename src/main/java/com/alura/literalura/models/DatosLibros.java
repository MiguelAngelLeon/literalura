package com.alura.literalura.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosLibros(
        @JsonAlias("id") Integer id,
        @JsonAlias("title") String titulo,
        @JsonAlias("authors") List<DatosAutores> autores,
        @JsonAlias("subjects") List<String> personajes,
        @JsonAlias("bookshelves") List<String> librerias,
        @JsonAlias("languages") List<String> idiomas,
        @JsonAlias("copyright") String derechos,
        @JsonAlias("media_type") String medio,
        @JsonAlias("download_count") Integer descargas
){
}
