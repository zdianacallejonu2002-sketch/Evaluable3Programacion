package biblioteca;

import libros.Libro;
import excepciones.*;
import java.io.*;
import java.util.ArrayList;

public class Biblioteca {

    private String nombre;
    private String director;
    private Catalogo catalogo;

    public Biblioteca(String nombre, String director) {
        this.nombre = nombre;
        this.director = director;
    }

    public void crearCatalogo(int capacidad) {
        catalogo = new Catalogo(capacidad);
    }

    public Catalogo getCatalogo() {
        if (catalogo == null) {
            throw new RuntimeException("El catálogo no existe.");
        }
        return catalogo;
    }

    // 🔹 CLASE ANIDADA
    public class Catalogo {
        private ArrayList<Libro> libros;
        private int capacidad;

        public Catalogo(int capacidad) {
            this.capacidad = capacidad;
            libros = new ArrayList<>();
        }

        public void agregarLibro(Libro libro) throws CatalogoLlenoException {
            if (libros.size() >= capacidad) {
                throw new CatalogoLlenoException("No hay espacio en el catálogo");
            }

            for (Libro l : libros) {
                if (l.getISBN().equals(libro.getISBN())) {
                    System.out.println("Libro ya existe");
                    return;
                }
            }

            libros.add(libro);
        }

        public void eliminarLibro(String isbn) throws LibroNoEncontradoException {
            Libro encontrado = null;

            for (Libro l : libros) {
                if (l.getISBN().equals(isbn)) {
                    encontrado = l;
                }
            }

            if (encontrado == null) {
                throw new LibroNoEncontradoException("Libro no encontrado");
            }

            libros.remove(encontrado);
        }

        public Libro buscarLibro(String isbn) throws LibroNoEncontradoException {
            for (Libro l : libros) {
                if (l.getISBN().equals(isbn)) {
                    return l;
                }
            }
            throw new LibroNoEncontradoException("Libro no encontrado");
        }

        public void mostrarLibros() {
            for (Libro l : libros) {
                System.out.println(l.mostrarInfo());
            }
        }

        public void exportar(String fichero) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fichero))) {
                oos.writeObject(libros);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}