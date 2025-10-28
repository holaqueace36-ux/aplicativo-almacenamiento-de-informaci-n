package vista;

import controlador.ControlProgramas;
import modelo.ProgramaAcademico;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaProgramas {
    private final ControlProgramas controlador;
    private JFrame frame;
    private JTable table;
    private DefaultTableModel tableModel;

    public VentanaProgramas(ControlProgramas controlador) {
        this.controlador = controlador;
        initComponents();
    }

    private void initComponents() {
        frame = new JFrame("Gestión de Programas");
        frame.setSize(500, 350);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new Object[]{"Código","Nombre"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        frame.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel panel = new JPanel();
        JButton btnAdd = new JButton("Agregar");
        JButton btnDel = new JButton("Eliminar");
        JButton btnClose = new JButton("Cerrar");

        btnAdd.addActionListener(e -> mostrarDialogoAgregar());
        btnDel.addActionListener(e -> eliminarSeleccion());
        btnClose.addActionListener(e -> frame.dispose());

        panel.add(btnAdd);
        panel.add(btnDel);
        panel.add(btnClose);

        frame.add(panel, BorderLayout.SOUTH);
    }

    public void mostrar() {
        refrescarTabla(controlador.obtenerTodos());
        frame.setVisible(true);
    }

    public void refrescarTabla(List<ProgramaAcademico> lista) {
        tableModel.setRowCount(0);
        for (ProgramaAcademico p : lista) {
            tableModel.addRow(new Object[]{p.getCodigo(), p.getNombre()});
        }
    }

    private void mostrarDialogoAgregar() {
        JTextField txtCodigo = new JTextField();
        JTextField txtNombre = new JTextField();

        Object[] fields = {"Código:", txtCodigo, "Nombre:", txtNombre};
        int option = JOptionPane.showConfirmDialog(frame, fields, "Agregar Programa", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            if (!codigo.isEmpty() && !nombre.isEmpty()) {
                controlador.agregar(new ProgramaAcademico(codigo, nombre));
            } else {
                JOptionPane.showMessageDialog(frame, "Complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void eliminarSeleccion() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(frame, "Seleccione un programa", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String codigo = (String) tableModel.getValueAt(row, 0);
        int option = JOptionPane.showConfirmDialog(frame, "Eliminar programa " + codigo + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            controlador.eliminar(codigo);
        }
    }
}
