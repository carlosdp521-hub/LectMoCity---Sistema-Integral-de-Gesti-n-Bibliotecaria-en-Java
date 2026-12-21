package lectmocity.patrones;

/**
 * Fachada provisional: esta clase no abre una conexión JDBC.
 * La persistencia real requiere definir motor, credenciales y esquema.
 */
public final class ConexionBD {
    private static final ConexionBD INSTANCIA = new ConexionBD();

    private ConexionBD() { }

    public static ConexionBD getInstancia() {
        return INSTANCIA;
    }

    public void conectar() {
        System.out.println("Aviso: la persistencia JDBC aún no está implementada; los datos se mantienen en memoria.");
    }
}
