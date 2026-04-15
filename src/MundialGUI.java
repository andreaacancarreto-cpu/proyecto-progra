import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class MundialGUI extends JFrame {
    private JTable tablaEquipos;
    private DefaultTableModel modelo;
    private JButton btnCargar;

    public MundialGUI() {
        setTitle("Mundial UMG - Sistema de Gestión");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Configuración de la tabla
        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Grupo");
        modelo.addColumn("Puntos");
        modelo.addColumn("Victorias");
        modelo.addColumn("Empates");
        modelo.addColumn("Derrotas");

        tablaEquipos = new JTable(modelo);
        add(new JScrollPane(tablaEquipos), BorderLayout.CENTER);

        // Botón para cargar datos
        btnCargar = new JButton("Actualizar Tabla desde Base de Datos");
        btnCargar.addActionListener(e -> cargarDatosDesdeDB());
        add(btnCargar, BorderLayout.SOUTH);
    }

    private void cargarDatosDesdeDB() {
        String url = "jdbc:postgresql://localhost:5432/MundialUMG";
        String user = "postgres";
        String pass = "Andreafutbol356";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM equipos")) {

            modelo.setRowCount(0); // Limpiar tabla antes de cargar

            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("id_equipo"),
                    rs.getString("nombre"),
                    rs.getString("grupo"),
                    rs.getInt("puntos"),
                    rs.getInt("victorias"),
                    rs.getInt("empates"),
                    rs.getInt("derrotas")
                };
                modelo.addRow(fila);
            }
            JOptionPane.showMessageDialog(this, "¡Datos cargados con éxito!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al conectar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}