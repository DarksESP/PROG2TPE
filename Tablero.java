import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Tablero {

    private final List<Celda> celdas;
    private final int filas;
    private final int columnas;
    private final Random rng;

    public Tablero(int filas, int columnas, Random rng) {
        this.filas = filas;
        this.columnas = columnas;
        this.rng = rng == null ? new Random() : rng;
        celdas = new ArrayList<>();

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                celdas.add(new Celda(f, c, new Muerta()));
            }
        }
    }

    public Celda getCelda(int fila, int col) {
        for (Celda cel : celdas) {
            if (cel.getFila() == fila && cel.getColumna() == col) return cel;
        }
        return null;
    }

    public void setCelda(int fila, int col, Celda celda) {
        for (int i = 0; i < celdas.size(); i++) {
            Celda actual = celdas.get(i);
            if (actual.getFila() == fila && actual.getColumna() == col) {
                celdas.set(i, celda);
                return;
            }
        }
    }

    private void checkBounds(int f, int c) {
        if (f < 0 || f >= filas || c < 0 || c >= columnas)
            throw new IndexOutOfBoundsException(f + "," + c);
    }

    // Imprime tablero
    public void imprimir() {
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                System.out.print(getCelda(f, c).getSimbolo());
            }
            System.out.println();
        }
    }

    // Calcula la siguiente generación
    public boolean evolucionar() {
        List<Celda> siguiente = new ArrayList<>();
        boolean huboCambio = false;

        for (Celda cel : celdas) {
            int vecinos = contarVecinosVivos(cel.getFila(), cel.getColumna());
            EstadoCelda nuevoEstado = cel.getEstado().proximoEstado(vecinos, rng);
            siguiente.add(new Celda(cel.getFila(), cel.getColumna(), nuevoEstado));

            if (nuevoEstado.getSimbolo() != cel.getSimbolo()) huboCambio = true;
        }

        celdas.clear();
        celdas.addAll(siguiente);
        return huboCambio;
    }

    // Cuenta vecinos vivos
    private int contarVecinosVivos(int fila, int col) {
        int count = 0;
        for (Celda cel : celdas) {
            int f = cel.getFila();
            int c = cel.getColumna();
            if (Math.abs(f - fila) <= 1 && Math.abs(c - col) <= 1) {
                if (!(f == fila && c == col) && cel.estaViva()) count++;
            }
        }
        return count;
    }
}
