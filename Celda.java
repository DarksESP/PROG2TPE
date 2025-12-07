

public class Celda {

    private final int fila;
    private final int columna;
    private EstadoCelda estado;

    public Celda(int fila, int columna, EstadoCelda estado) {
        this.fila = fila;
        this.columna = columna;
        this.estado = estado;
    }

    public int getFila() { return fila; }
    public int getColumna() { return columna; }
    public EstadoCelda getEstado() { return estado; }
    public void setEstado(EstadoCelda e) { this.estado = e; }

    public boolean estaViva() { return estado.estaViva(); }
    public char getSimbolo() { return estado.getSimbolo(); }
}
