import java.util.*;

public class CargadorTexto {
 private static final Set<Character> VALIDOS =
            Set.of('V', 'L', 'E', '.'); 
    // Incluí '.' y 'X' por compatibilidad con otros formatos.
public static Tablero cargar(List<String> lineas, Random rng) {

    try {

        if (lineas.size() < 2)
            throw new IllegalArgumentException("El archivo está incompleto.");

        // ---- Leer dims ----
        String[] dims = lineas.get(0).trim().split("\\s+");
        if (dims.length != 2)
            throw new IllegalArgumentException("La primera línea debe ser: <filas> <columnas>");

        int filas, columnas;
        try {
            filas = Integer.parseInt(dims[0]);
            columnas = Integer.parseInt(dims[1]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Las dimensiones deben ser números enteros.");
        }

        if (filas <= 0 || columnas <= 0)
            throw new IllegalArgumentException("Las dimensiones deben ser enteros positivos.");

        if (lineas.size() - 1 < filas)
            throw new IllegalArgumentException("Cantidad de filas insuficiente.");

        Tablero t = new Tablero(filas, columnas, null);

        // ---- Procesar celdas ----
        for (int f = 0; f < filas; f++) {

            String linea = lineas.get(f + 1).trim();

            if (linea.length() != columnas)
                throw new IllegalArgumentException(
                    "Fila " + f + " tiene longitud " + linea.length() +
                    " pero se esperaban " + columnas + "."
                );

            for (int c = 0; c < columnas; c++) {

                char ch = Character.toUpperCase(linea.charAt(c));

                if (!VALIDOS.contains(ch))
                    throw new IllegalArgumentException(
                        "Símbolo inválido '" + ch + "' en (" + f + "," + c + ")."
                    );

                switch (ch) {
                    case 'V': t.setCelda(f, c, new Celda(f, c, new Viva())); break;
                    case '.': t.setCelda(f, c, new Celda(f, c, new Muerta())); break;
                    case 'L': t.setCelda(f, c, new Celda(f, c, new Latente())); break;
                    case 'E': t.setCelda(f, c, new Celda(f, c, new Enferma())); break;
                }
            }
        }

        return t;

    } catch (Exception e) {
        System.err.println("ERROR: " + e.getMessage());
        System.exit(1);   // <-- CORTA EL PROGRAMA
        return null;      // unreachable pero necesario para compilar
    }
}
}