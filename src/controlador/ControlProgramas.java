package controlador;

import modelo.ProgramaAcademico;
import modelo.RegistroProgramas;
import vista.VentanaProgramas;

public class ControlProgramas {
    private final RegistroProgramas registro;
    private final VentanaProgramas vista;

    public ControlProgramas() {
        registro = new RegistroProgramas();
        vista = new VentanaProgramas(this);
    }

    public void mostrar() {
        vista.mostrar();
    }

    public java.util.List<ProgramaAcademico> obtenerTodos() {
        return registro.obtenerTodos();
    }

    public void agregar(ProgramaAcademico p) {
        registro.agregar(p);
        vista.refrescarTabla(registro.obtenerTodos());
    }

    public void eliminar(String codigo) {
        registro.eliminar(codigo);
        vista.refrescarTabla(registro.obtenerTodos());
    }
}
