import java.util.Random;

public class Enferma implements EstadoCelda {

    @Override
    public boolean estaViva() {
        return true;
    }

    @Override
    public char getSimbolo() {
        return 'E';
    }

    @Override
    public EstadoCelda proximoEstado(int vecinosVivos, Random rng) {
        // siempre muere en la siguiente generación
        return new Muerta();
    }
}
