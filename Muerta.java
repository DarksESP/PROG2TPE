

import java.util.Random;

public class Muerta implements EstadoCelda {

    @Override
    public boolean estaViva() {
        return false;
    }

    @Override
    public char getSimbolo() {
        return '.';
    }

    @Override
    public EstadoCelda proximoEstado(int vecinosVivos, Random rng) {
        if (vecinosVivos == 3) return new Viva();
        return this;
    }
}
