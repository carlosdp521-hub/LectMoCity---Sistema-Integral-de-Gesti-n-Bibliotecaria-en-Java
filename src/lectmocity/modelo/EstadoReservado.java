package lectmocity.modelo;

public class EstadoReservado implements EstadoLibro {
    @Override
    public boolean prestar(Libro libro) {
        libro.setEstado(new EstadoPrestado());
        return true;
    }

    @Override
    public boolean devolver(Libro libro) {
        libro.setEstado(new EstadoDisponible());
        return true;
    }

    @Override
    public boolean reservar(Libro libro) {
        return false;
    }

    @Override
    public String obtenerEstado() {
        return "Reservado";
    }
}
