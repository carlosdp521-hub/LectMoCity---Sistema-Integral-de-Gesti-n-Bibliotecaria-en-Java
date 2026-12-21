package lectmocity.modelo;

import java.util.Objects;

public class Libro {
    private final int id;
    private final String titulo;
    private final String autor;
    private EstadoLibro estado;

    public Libro(int id, String titulo, String autor) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser mayor que cero.");
        }
        this.titulo = validarTexto(titulo, "El título");
        this.autor = validarTexto(autor, "El autor");
        this.id = id;
        this.estado = new EstadoDisponible();
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " es obligatorio.");
        }
        return valor.trim();
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public EstadoLibro getEstado() { return estado; }

    public void setEstado(EstadoLibro estado) {
        this.estado = Objects.requireNonNull(estado, "El estado no puede ser null.");
    }

    public boolean prestar() { return estado.prestar(this); }
    public boolean devolver() { return estado.devolver(this); }
    public boolean reservar() { return estado.reservar(this); }

    @Override
    public String toString() {
        return id + " - " + titulo + " | Autor: " + autor + " | Estado: " + estado.obtenerEstado();
    }
}
