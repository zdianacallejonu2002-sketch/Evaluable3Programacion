import biblioteca.Biblioteca;
import libros.*;
import excepciones.*;

public class Main {
    public static void main(String[] args) {

        Biblioteca b = new Biblioteca("Mi Biblioteca", "Juan");
        b.crearCatalogo(4);

        Biblioteca.Catalogo c = b.getCatalogo();

        try {
            c.agregarLibro(new Terror("King", 300, "1", 9.5));
            c.agregarLibro(new Comedia("Perez", 200, "2", "irónico"));
            c.agregarLibro(new Policiaca("Gomez", 250, "3", "misterio", "detective"));
            c.agregarLibro(new Terror("Ana", 150, "4", 8.0));

            // ESTE PROVOCARÁ LA EXCEPCIÓN
            c.agregarLibro(new Comedia("Luis", 100, "5", "absurdo"));

        } catch (CatalogoLlenoException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // Mostrar libros
        c.mostrarLibros();

        // Exportar fichero
        c.exportar("libros.obj");
    }
}