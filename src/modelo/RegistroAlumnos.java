package modelo;

import java.util.*;

public class RegistroAlumnos {
    private final String ruta = "alumnos.txt";
    private final List<Alumno> alumnos = new ArrayList<>();

    public RegistroAlumnos() {
        cargar();
    }

    private void cargar() {
        for (String linea : GestorArchivos.leerArchivo(ruta)) {
            String[] partes = linea.split(",");
            if (partes.length == 3) {
                alumnos.add(new Alumno(partes[0], partes[1], partes[2]));
            }
        }
    }

    private void guardar() {
        List<String> lineas = new ArrayList<>();
        for (Alumno a : alumnos) {
            lineas.add(a.getId() + "," + a.getNombre() + "," + a.getPrograma());
        }
        GestorArchivos.escribirArchivo(ruta, lineas);
    }

    public List<Alumno> obtenerTodos() {
        return new ArrayList<>(alumnos);
    }

    public void agregar(Alumno a) {
        alumnos.add(a);
        guardar();
    }

    public void actualizar(String id, Alumno actualizado) {
        for (int i = 0; i < alumnos.size(); i++) {
            if (alumnos.get(i).getId().equals(id)) {
                alumnos.set(i, actualizado);
                guardar();
                return;
            }
        }
    }

    public void eliminar(String id) {
        alumnos.removeIf(a -> a.getId().equals(id));
        guardar();
    }
}
