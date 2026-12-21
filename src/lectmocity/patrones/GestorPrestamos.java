package lectmocity.patrones;

public final class GestorPrestamos {
    private static final GestorPrestamos INSTANCIA = new GestorPrestamos();

    private GestorPrestamos() { }

    public static GestorPrestamos getInstancia() {
        return INSTANCIA;
    }

    public void registrarOperacion(String mensaje) {
        System.out.println("[Gestor de préstamos]: " + mensaje);
    }
}
