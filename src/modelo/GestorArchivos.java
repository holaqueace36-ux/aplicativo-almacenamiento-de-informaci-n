package modelo;

import java.io.*;
import java.util.*;

public class GestorArchivos {

    public static List<String> leerArchivo(String ruta) {
        List<String> lineas = new ArrayList<>();
        File f = new File(ruta);
        if (!f.exists()) return lineas;
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    lineas.add(linea);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + ruta);
        }
        return lineas;
    }

    public static void escribirArchivo(String ruta, List<String> lineas) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            for (String l : lineas) {
                bw.write(l);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al escribir archivo: " + ruta);
        }
    }
}
