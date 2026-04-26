package libros;

public class Comedia extends Libro {
    private String tipoHumor;

    public Comedia(String autor, int numeroPaginas, String ISBN, String tipoHumor) {
        super(autor, numeroPaginas, ISBN);
        this.tipoHumor = tipoHumor;
    }

    @Override
    public String mostrarInfo() {
        return "Comedia: " + autor + ", ISBN: " + ISBN + ", Humor: " + tipoHumor;
    }
}