package lectmocity.modelo;

public class Usuario {
    private final int id;
    private final String nombre;
    private final String tipoUsuario;

    public Usuario(int id, String nombre, String tipoUsuario) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser mayor que cero.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        if (tipoUsuario == null ||
                !(tipoUsuario.equalsIgnoreCase("Estudiante") || tipoUsuario.equalsIgnoreCase("Docente"))) {
            throw new IllegalArgumentException("El tipo debe ser Estudiante o Docente.");
        }
        this.id = id;
        this.nombre = nombre.trim();
        this.tipoUsuario = tipoUsuario.trim();
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipoUsuario() { return tipoUsuario; }

    @Override
    public String toString() {
        return id + " - " + nombre + " | Tipo: " + tipoUsuario;
    }
}
