import java.util.Random;

public interface EstadoCelda {
    boolean estaViva();
    char getSimbolo();
    EstadoCelda proximoEstado(int vecinosVivos, Random rng);
}
