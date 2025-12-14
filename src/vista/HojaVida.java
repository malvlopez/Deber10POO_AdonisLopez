package vista;

import controlador.HojaVidaController;
import util.ValidacionException;
import javax.swing.*;
import java.io.IOException;

public class HojaVida extends JFrame {

    private JPanel panel1;
    private JTextField txtNombre;
    private JTextField txtEmail;
    private JTextField txtTelefono;
    private JTextArea txtAreaDescripcion;
    private JButton btnGuardar;
    private JButton btnBorrar;

    private HojaVidaController controller;

    public HojaVida() {
        controller = new HojaVidaController();
        setContentPane(panel1);
        setTitle("Hoja de Vida");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        eventos();
    }

    private void eventos() {
        btnGuardar.addActionListener(e -> guardar());
        btnBorrar.addActionListener(e -> limpiar());
    }

    private void guardar() {
        try {
            controller.guardarDatos(
                    txtNombre.getText(),
                    txtEmail.getText(),
                    txtTelefono.getText(),
                    txtAreaDescripcion.getText()
            );
            JOptionPane.showMessageDialog(this, "Datos guardados correctamente");
            limpiar();

        } catch (ValidacionException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de validación",
                    JOptionPane.WARNING_MESSAGE);

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar el archivo",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiar() {
        txtNombre.setText("");
        txtEmail.setText("");
        txtTelefono.setText("");
        txtAreaDescripcion.setText("");
    }
}
