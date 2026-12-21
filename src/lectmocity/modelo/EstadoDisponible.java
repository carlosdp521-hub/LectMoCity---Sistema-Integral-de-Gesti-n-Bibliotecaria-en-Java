package lectmocity.modelo;

public class EstadoDisponible implements EstadoLibro {
    @Override
    public boolean prestar(Libro libro) {
        libro.setEstado(new EstadoPrestado());
        return true;
    }

    @Override
    public boolean devolver(Libro libro) {
        return false;
    }

    @Override
    public boolean reservar(Libro libro) {
        libro.setEstado(new EstadoReservado());
        return true;
    }

    @Override
    public String obtenerEstado() {
        return "Disponible";
    }
}
