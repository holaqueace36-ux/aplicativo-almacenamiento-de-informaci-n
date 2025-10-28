package modelo;

public class ComprobadorDatos {
    public static boolean validarTexto(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }
}
