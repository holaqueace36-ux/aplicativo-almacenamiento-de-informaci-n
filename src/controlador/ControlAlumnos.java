package controlador;

import modelo.Alumno;
import modelo.RegistroAlumnos;
import modelo.RegistroProgramas;
import vista.VentanaAlumnos;

public class ControlAlumnos {
    private final RegistroAlumnos registro;
    private final RegistroProgramas registroProgramas;
    private final VentanaAlumnos vista;

    public ControlAlumnos() {
        registro = new RegistroAlumnos();
        registroProgramas = new RegistroProgramas();
        vista = new VentanaAlumnos(this, registroProgramas);
    }

    public void mostrar() {
        vista.mostrar();
    }

    public java.util.List<Alumno> obtenerTodos() {
        return registro.obtenerTodos();
    }

    public void agregar(Alumno a) {
        registro.agregar(a);
        vista.refrescarTabla(registro.obtenerTodos());
    }

    public void actualizar(String id, Alumno actualizado) {
        registro.actualizar(id, actualizado);
        vista.refrescarTabla(registro.obtenerTodos());
    }

    public void eliminar(String id) {
        registro.eliminar(id);
        vista.refrescarTabla(registro.obtenerTodos());
    }
}
