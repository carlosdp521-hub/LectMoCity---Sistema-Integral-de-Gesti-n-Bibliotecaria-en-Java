package lectmocity;

import lectmocity.vista.VentanaPrincipal2;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal2 ventana = new VentanaPrincipal2();
            ventana.iniciar();
        });
    }
}
