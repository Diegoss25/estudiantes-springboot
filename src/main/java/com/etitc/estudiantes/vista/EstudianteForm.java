package com.etitc.estudiantes.vista;

import com.etitc.estudiantes.modelo.Estudiante;
import com.etitc.estudiantes.servicio.IEstudianteServicio;

import javax.swing.*;

public class EstudianteForm {
    private JPanel panelPrincipal;
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtTelefono;
    private JTextField txtEmail;
    private JButton btnGuardar;
    private JButton btnLimpiar;

    private final IEstudianteServicio estudianteServicio;

    public EstudianteForm(IEstudianteServicio estudianteServicio) {
        this.estudianteServicio = estudianteServicio;
        configurarEventos();
    }

    public JPanel getPanelPrincipal() {
        return panelPrincipal;
    }

    private void configurarEventos() {
        btnGuardar.addActionListener(e -> guardarEstudiante());
        btnLimpiar.addActionListener(e -> limpiarCampos());
    }

    private void guardarEstudiante() {
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String email = txtEmail.getText().trim();

        if (nombre.isEmpty() || apellido.isEmpty()) {
            JOptionPane.showMessageDialog(panelPrincipal,
                    "Nombre y apellido son obligatorios.",
                    "Validación",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Estudiante estudiante = new Estudiante();
        if (!txtId.getText().trim().isEmpty()) {
            estudiante.setIdEstudiante(Integer.parseInt(txtId.getText().trim()));
        }
        estudiante.setNombre(nombre);
        estudiante.setApellido(apellido);
        estudiante.setTelefono(telefono);
        estudiante.setEmail(email);

        estudianteServicio.guardarEstudiante(estudiante);

        JOptionPane.showMessageDialog(panelPrincipal,
                "Estudiante guardado correctamente en MySQL.",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
        limpiarCampos();
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
        txtNombre.requestFocusInWindow();
    }
}