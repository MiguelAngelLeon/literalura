package com.alura.literalura.repositorio;

import com.alura.literalura.models.Autor;
import com.alura.literalura.models.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LibroRepositorio extends JpaRepository<Autor,Long> {
    @Query("SELECT l FROM Autor a JOIN a.libros l")
    List<Libro> MostrarLibros();
    @Query("SELECT a FROM Autor a WHERE a.nacimiento <= :anioInicio AND a.fallecimiento >= :anioFinal ORDER BY a.fallecimiento DESC LIMIT 10")
    List<Autor> BuscarAutorPorFecha(int anioInicio, int anioFinal);

    @Query("SELECT l FROM Autor a JOIN a.libros l WHERE l.titulo ILIKE %:titulo%")
    List<Libro> BuscarLibroPorNombre(String titulo);

    @Query("SELECT a from Autor a WHERE a.nombre ILIKE %:nombre%")
    List<Autor> BuscarAutorPorNombre(String nombre);

    @Query("SELECT l FROM Autor a JOIN a.libros l WHERE :idioma MEMBER OF l.idiomas")
    List<Libro> BuscarLibroPorIdioma(String idioma);
}
