package vista;

import controlador.ControlAlumnos;
import modelo.Alumno;
import modelo.ProgramaAcademico;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaAlumnos {
    private final ControlAlumnos controlador;
    private final modelo.RegistroProgramas registroProgramas;
    private JFrame frame;
    private JTable table;
    private DefaultTableModel tableModel;

    public VentanaAlumnos(ControlAlumnos controlador, modelo.RegistroProgramas registroProgramas) {
        this.controlador = controlador;
        this.registroProgramas = registroProgramas;
        initComponents();
    }

    private void initComponents() {
        frame = new JFrame("Gestión de Alumnos");
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new Object[]{"ID","Nombre","Programa"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        frame.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel panel = new JPanel();
        JButton btnAdd = new JButton("Agregar");
        JButton btnEdit = new JButton("Editar");
        JButton btnDel = new JButton("Eliminar");
        JButton btnClose = new JButton("Cerrar");

        btnAdd.addActionListener(e -> mostrarDialogoAgregar());
        btnEdit.addActionListener(e -> mostrarDialogoEditar());
        btnDel.addActionListener(e -> eliminarSeleccion());
        btnClose.addActionListener(e -> frame.dispose());

        panel.add(btnAdd);
        panel.add(btnEdit);
        panel.add(btnDel);
        panel.add(btnClose);

        frame.add(panel, BorderLayout.SOUTH);
    }

    public void mostrar() {
        refrescarTabla(controlador.obtenerTodos());
        frame.setVisible(true);
    }

    public void refrescarTabla(List<Alumno> lista) {
        tableModel.setRowCount(0);
        for (Alumno a : lista) {
            tableModel.addRow(new Object[]{a.getId(), a.getNombre(), a.getPrograma()});
        }
    }

    private void mostrarDialogoAgregar() {
        JTextField txtId = new JTextField();
        JTextField txtNombre = new JTextField();
        JComboBox<String> combo = new JComboBox<>();
        for (ProgramaAcademico p : registroProgramas.obtenerTodos()) combo.addItem(p.getCodigo());

        Object[] fields = {"ID:", txtId, "Nombre:", txtNombre, "Programa (código):", combo};
        int option = JOptionPane.showConfirmDialog(frame, fields, "Agregar Alumno", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String id = txtId.getText().trim();
            String nombre = txtNombre.getText().trim();
            String prog = (String) combo.getSelectedItem();
            if (!id.isEmpty() && !nombre.isEmpty() && prog != null) {
                controlador.agregar(new Alumno(id, nombre, prog));
            } else {
                JOptionPane.showMessageDialog(frame, "Complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void mostrarDialogoEditar() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(frame, "Seleccione un alumno", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String idActual = (String) tableModel.getValueAt(row, 0);
        String nombreActual = (String) tableModel.getValueAt(row, 1);
        String programaActual = (String) tableModel.getValueAt(row, 2);

        JTextField txtNombre = new JTextField(nombreActual);
        JComboBox<String> combo = new JComboBox<>();
        for (ProgramaAcademico p : registroProgramas.obtenerTodos()) combo.addItem(p.getCodigo());
        combo.setSelectedItem(programaActual);

        Object[] fields = {"Nombre:", txtNombre, "Programa (código):", combo};
        int option = JOptionPane.showConfirmDialog(frame, fields, "Editar Alumno", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String nombre = txtNombre.getText().trim();
            String prog = (String) combo.getSelectedItem();
            if (!nombre.isEmpty() && prog != null) {
                controlador.actualizar(idActual, new Alumno(idActual, nombre, prog));
            } else {
                JOptionPane.showMessageDialog(frame, "Complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void eliminarSeleccion() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(frame, "Seleccione un alumno", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String id = (String) tableModel.getValueAt(row, 0);
        int option = JOptionPane.showConfirmDialog(frame, "Eliminar alumno " + id + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            controlador.eliminar(id);
        }
    }
}
