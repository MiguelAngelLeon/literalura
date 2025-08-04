package com.alura.literalura.principal;

import com.alura.literalura.models.*;
import com.alura.literalura.repositorio.LibroRepositorio;
import com.alura.literalura.servicio.ConsumoAPI;
import com.alura.literalura.servicio.ConvierteDatos;

import java.util.*;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoApi = new ConsumoAPI();
    private final String URL_BASE = "https://gutendex.com/books/";
    private ConvierteDatos conversor = new ConvierteDatos();
    private LibroRepositorio repositorio;

    public Principal(LibroRepositorio repository) {
        this.repositorio = repository;
    }

    public void muestraElMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    1 - Buscar libros 
                    2 - Mostrar todos los libro buscados
                    3 - Buscar autores por nombre
                    4 - Buscar autores segun lapso de tiempo en la que estuvieron vivos
                    5 - Mostrar todos los autores buscados
                    6 - Mostrar libros por idioma
                    7 - Mostra autores segun lapso de tiempo en la que estuvieron vivos entre los buscados
                                  
                    0 - Salir
                    """;
            System.out.println(menu);
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:
                    buscarLibroWeb();
                    break;
                case 2:
                    mostrarLibrosBuscadas();
                    break;
                case 3:
                    buscarAutores();
                    break;
                case 4:
                    buscarAutoresPorFecha();
                    break;
                case 5:
                    mostrarAutoresBuscados();
                    break;
                case 6:
                    mostrarLibrosPorIdiomas();
                    break;
                case 7:
                    listarAutoresPorFecha();
                    break;
  //              case 5:
  //                  buscarTop5Series();
  //                  break;
  //              case 6:
  //                  buscarSeriesPorCategoria();
  //                  break;
  //              case 7:
  //                  filtrarSeriePorTemporada();
  //                  break;
  //              case 8:
  //                  buscarEpisodiosPorTitulo();
  //                  break;
  //              case 9:
  //                  buscarTop5Episodios();
  //                  break;
                case 0:
                    System.out.println("Cerrando la aplicación...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
    }


    private Optional<DatosLibros> getDatosLibro() {
        System.out.println("Escribe el nombre del libro que deseas buscar");
        var nombreLibro = teclado.nextLine();
        var json = consumoApi.obtenerDatos(URL_BASE + "?search=" + nombreLibro.replace(" ", "+"));
        System.out.println(json);
        DatosResultados datos = conversor.obtenerDatos(json, DatosResultados.class);
        List<DatosLibros> datosLibros = datos.resultados();
        Optional<DatosLibros> datosLibro = datosLibros.stream().findFirst();
        return datosLibro;
    }

    private void nuevoLibro(DatosLibros datosLibros, List<Libro> libros){
        List<DatosAutores> datosAutoresRespaldo = datosLibros.autores();
        Autor autor = new Autor(datosAutoresRespaldo.stream().findFirst().get());
        Libro nuevoLibro = new Libro(datosLibros);
        nuevoLibro.setAutor(autor);
        libroVerificacion(nuevoLibro);
        List<Libro> nuevosLibros = autor.getLibros();
        nuevosLibros.add(nuevoLibro);
        autor.setLibros(nuevosLibros);
        libros.add(nuevoLibro);
    }
    private void libroVerificacion(Libro libroVerificado){
        List<Libro> listaLibroVerificacion = repositorio.BuscarLibroPorNombre(libroVerificado.getTitulo());
        Optional<Libro> libroVerificacion = listaLibroVerificacion.stream().findFirst();
        List<Autor> listaAutorVerificaion = repositorio.BuscarAutorPorNombre(libroVerificado.getAutor().getNombre());
        Optional<Autor> autorVerificacion = listaAutorVerificaion.stream().findFirst();
        if(autorVerificacion.isPresent()){
            libroVerificado.getAutor().setId(autorVerificacion.get().getId());
        }
        if (libroVerificacion.isPresent()){
            libroVerificado.setId(libroVerificacion.get().getId());
            repositorio.save(libroVerificado.getAutor());
        }else{
            repositorio.save(libroVerificado.getAutor());
        }

    }
    private void buscarLibroWeb() {
        Optional<DatosLibros> datosLibros = getDatosLibro();
        if (datosLibros.isPresent()) {
            var datos = datosLibros.get();
            Libro libro = new Libro(datos);
            List<DatosAutores> datosAutoresRespaldo = datos.autores();
            Autor autor = new Autor(datosAutoresRespaldo.stream().findFirst().get());
            libro.setAutor(autor);
            libroVerificacion(libro);
            libro.setAutor(autor);
            List<Libro> nuevosLibros = autor.getLibros();
            nuevosLibros.add(libro);
            autor.setLibros(nuevosLibros);
            libroVerificacion(libro);
            System.out.println(libro);
        }
    }
    private void mostrarLibrosBuscadas() {
        List<Libro> libros = repositorio.MostrarLibros();

        libros.forEach(System.out::println);
    }

    private void buscarAutores() {
        System.out.println("Escribe el nombre del autor que deseas buscar");
        var autorLibro = teclado.nextLine();
        var json = consumoApi.obtenerDatos(URL_BASE + "?search=" + autorLibro.replace(" ", "+"));
        System.out.println(json);
        DatosResultados datos = conversor.obtenerDatos(json, DatosResultados.class);

        List<DatosLibros> datosLibros = datos.resultados();

        List<Libro> listaLibros = new ArrayList<>();
        datosLibros.forEach(l -> nuevoLibro(l,listaLibros));

        List<Autor>autoresMostrar =new ArrayList<>();
        listaLibros.forEach(l->{
            libroVerificacion(l);
            autoresMostrar.add(l.getAutor());
        });
        System.out.println(listaLibros);
        System.out.println(autoresMostrar);
    }
    private void buscarAutoresPorFecha() {
        System.out.println("Escribe el año de inicio");
        var anioInicio = teclado.nextInt();
        teclado.nextLine();
        System.out.println("Escribe el año final");
        var anioFinal = teclado.nextInt();
        var json = consumoApi.obtenerDatos(URL_BASE + "?author_year_start="+ anioInicio + "&author_year_end=" + anioFinal);
        System.out.println(json);
        DatosResultados datos = conversor.obtenerDatos(json, DatosResultados.class);
        List<DatosLibros> datosLibros = datos.resultados();
        List<Libro> listaLibros = new ArrayList<>();
        datosLibros.forEach(l -> nuevoLibro(l,listaLibros));
        List<Autor>autoresMostrar =new ArrayList<>();
        listaLibros.forEach(l->{
            libroVerificacion(l);
            autoresMostrar.add(l.getAutor());
        });
        System.out.println(autoresMostrar);
    }
    private void mostrarAutoresBuscados() {
        List<Autor> autores = repositorio.findAll();

        autores.forEach(System.out::println);
    }
    private void listarAutoresPorFecha() {
        System.out.println("Escribe el año de inicio");
        var anioInicio = teclado.nextInt();
        teclado.nextLine();
        System.out.println("Escribe el año final");
        var anioFinal = teclado.nextInt();
        List<Autor> autores = repositorio.BuscarAutorPorFecha(anioInicio,anioFinal);
        autores.forEach(a -> System.out.println(a));
    }
    private void mostrarLibrosPorIdiomas() {
        System.out.println("Escribe el idioma del libro");
        var idioma = teclado.nextLine();
        List<Libro> librosEnIdioma = repositorio.BuscarLibroPorIdioma(idioma);
        librosEnIdioma.forEach(l-> System.out.println(l));
    }

}
