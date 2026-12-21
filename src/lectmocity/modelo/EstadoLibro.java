package lectmocity.modelo;

public interface EstadoLibro {
    boolean prestar(Libro libro);
    boolean devolver(Libro libro);
    boolean reservar(Libro libro);
    String obtenerEstado();
}
