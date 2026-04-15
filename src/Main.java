import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Iniciamos la interfaz gráfica en el hilo de despacho de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            MundialGUI ventana = new MundialGUI();
            ventana.setVisible(true);
        });
    }
}
