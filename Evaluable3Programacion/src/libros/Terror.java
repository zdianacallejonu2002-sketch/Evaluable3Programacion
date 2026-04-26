package libros;

public class Terror extends Libro {
    private double calificacion;

    public Terror(String autor, int numeroPaginas, String ISBN, double calificacion) {
        super(autor, numeroPaginas, ISBN);
        this.calificacion = calificacion;
    }

    @Override
    public String mostrarInfo() {
        return "Terror: " + autor + ", ISBN: " + ISBN + ", Calificación: " + calificacion;
    }
}