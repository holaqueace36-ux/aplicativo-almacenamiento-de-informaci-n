package vista;

import javax.swing.*;
import java.awt.*;
import controlador.ControlAlumnos;
import controlador.ControlProgramas;

public class MenuPrincipal {
    private JFrame frame;

    public MenuPrincipal() {
        frame = new JFrame("GestrAcademic");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new GridLayout(3, 1, 10, 10));

        JButton btnAlumnos = new JButton("Gestionar Alumnos");
        JButton btnProgramas = new JButton("Gestionar Programas");
        JButton btnSalir = new JButton("Salir");

        btnAlumnos.addActionListener(e -> {
            ControlAlumnos c = new ControlAlumnos();
            c.mostrar();
        });

        btnProgramas.addActionListener(e -> {
            ControlProgramas cp = new ControlProgramas();
            cp.mostrar();
        });

        btnSalir.addActionListener(e -> System.exit(0));

        frame.add(btnAlumnos);
        frame.add(btnProgramas);
        frame.add(btnSalir);
    }

    public void mostrar() {
        frame.setVisible(true);
    }
}
