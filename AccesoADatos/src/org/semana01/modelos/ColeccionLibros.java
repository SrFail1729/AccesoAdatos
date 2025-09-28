package org.semana01.modelos;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;

public class ColeccionLibros {
    // ¿Qué tipo de colección es la más adecuada para almacenar los libros?
    public HashMap <String, Libro> libros = new HashMap<>();

    // Crea los métodos solicitados en el enunciado del ejercicio
    public int cantidadLibrosMas500Paginas(){
        int cantidad = 0;
        for (Libro libro : libros.values()){
            if (libro.paginas > 500){
                cantidad ++;
            }
        }
        return cantidad;
    }

    public int cantidadLibrosMenos300Paginas(){
        int cantidad = 0;
        for (Libro libro : libros.values()){
            if (libro.paginas < 300){
                cantidad ++;
            }
        }
        return cantidad;
    }

    public String listarLibrosMas500Paginas(){
        String librosMas500 = "\n";
        for(Libro libro : libros.values()){
            if (libro.paginas > 500){
                librosMas500 += libro.getTitulo() + "\n";
            }
        }
        return librosMas500;
    }

   public int sumaTotalPaginas(){
        int sumPag = 0;
        for (Libro libro: libros.values()){
            sumPag += libro.paginas;
        }
        return sumPag;
   }

   public String listarLibrosMasPaginasPromedio(){
        String librosMasPromedio = "\n";
        for (Libro libro : libros.values()){
            if(libro.paginas > sumaTotalPaginas()/libros.size()){
                librosMasPromedio += libro.titulo + "\n";
            }
        }
        return librosMasPromedio;
   }
   public String listarAutores(){
        String autoresSinRepetir = "\n";
        String autoresAgregados = "";

        for (Libro libro : libros.values()){
            if (!autoresAgregados.contains(libro.autor)){
                autoresSinRepetir += libro.autor+"\n";
                autoresAgregados += libro.autor;
            }
        }
        return autoresSinRepetir;
   }

   public String libroMasPaginas(){
        int maxPag = 0;
        String tituloLibro = "";

        for (Libro libro : libros.values()){
            if (libro.paginas > maxPag){
                maxPag = libro.paginas;
            }
        }
        for (Libro libro : libros.values()){
            if (libro.paginas == maxPag){
                tituloLibro = libro.titulo;
            }
        }
        return tituloLibro;
   }

   public String listarTitulos(){
        String listaLibros = "\n";
        for (Libro libro : libros.values()){
            listaLibros += libro.getTitulo() + "\n";
        }
        return listaLibros;
   }

   public String listarTresLibrosMasPaginas(){
        String tresLibros = "\n";
        ArrayList<Libro>listaLibros = new ArrayList<>(libros.values());

        listaLibros.sort(Comparator.comparing(libro -> libro.paginas));

        for (int i = listaLibros.size()- 3; i < listaLibros.size() ; i ++){
             tresLibros += listaLibros.get(i).titulo+"\n";
        }
       return tresLibros;
   }

    public String listarAutoresConMasDeUnLibro(){
        String autoresMasUnLibro= "\n";
        int cont;

        for (Libro libro : libros.values()){
            cont = 0;
            for (Libro libro1 : libros.values()){
                if (libro.autor.equals(libro1.autor)){
                    cont ++;
                }
            }
            if (cont > 1 && !autoresMasUnLibro.contains(libro.autor)){
                autoresMasUnLibro += libro.autor+"\n";
            }
        }
        return autoresMasUnLibro;
    }
}
