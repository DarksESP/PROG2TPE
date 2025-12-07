
import java.util.Random;

public class Viva implements EstadoCelda {

    @Override
    public boolean estaViva() {
        return true;
    }

    @Override
    public char getSimbolo() {
        return 'V';
    }

    @Override
    public EstadoCelda proximoEstado(int vecinosVivos, Random rng) {
        if (vecinosVivos < 2 || vecinosVivos > 3) {
            return new Muerta();
        }
        // posibilidad de enfermarse
        if (rng != null && rng.nextInt(100) < 25) {
            return new Enferma();
        }
        return this;
    }
}
