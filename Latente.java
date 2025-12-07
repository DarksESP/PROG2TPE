import java.util.Random;

public class Latente implements EstadoCelda {

    @Override
    public boolean estaViva() {
        return false;
    }

    @Override
    public char getSimbolo() {
        return 'L';
    }

    @Override
    public EstadoCelda proximoEstado(int vecinosVivos, Random rng) {
        if (vecinosVivos == 1) return new Viva();
        return this;
    }
}
