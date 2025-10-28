package modelo;

import java.util.*;

public class RegistroProgramas {
    private final String ruta = "programas.txt";
    private final List<ProgramaAcademico> programas = new ArrayList<>();

    public RegistroProgramas() {
        cargar();
    }

    private void cargar() {
        for (String linea : GestorArchivos.leerArchivo(ruta)) {
            String[] partes = linea.split(",");
            if (partes.length == 2) {
                programas.add(new ProgramaAcademico(partes[0], partes[1]));
            }
        }
    }

    private void guardar() {
        List<String> lineas = new ArrayList<>();
        for (ProgramaAcademico p : programas) {
            lineas.add(p.getCodigo() + "," + p.getNombre());
        }
        GestorArchivos.escribirArchivo(ruta, lineas);
    }

    public List<ProgramaAcademico> obtenerTodos() {
        return new ArrayList<>(programas);
    }

    public void agregar(ProgramaAcademico p) {
        programas.add(p);
        guardar();
    }

    public void eliminar(String codigo) {
        programas.removeIf(p -> p.getCodigo().equals(codigo));
        guardar();
    }
}
