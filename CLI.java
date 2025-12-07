import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class CLI {

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        Random rng = new Random();
System.out.println(
    "Ingrese líneas del tablero (Enter vacío para finalizar): \n" +
    "EN LA PRIMER FILA DEBE INGRESAR NÚMERO DE FILAS Y NÚMERO DE COLUMNAS\n" +
    "POR EJEMPLO: \n " +
    " 4 (FILAS)  4 (COLUMNAS) \n" +
    " 4 4 \n" +         
    " 3 3 \n" + 
    "EL USUARIO LE DA A ENTER \n \n" + 

    "TIPOS DE CELDAS: \n" + 
    "CELDA VIVA = V\n" +
    "CELDA MUERTA = .\n" +
    "CELDA LATENTE = L\n" +
    "CELDA ENFERMA = E\n \n" +

   "Supongamos que el usuario ingreso 4 filas y 4 columnas, entonces va a solicitar que a asigne las celdas de la siguiente manera: " +
   "  V.V. \n" +
   "  E.V. \n" +
   "  .... \n" +
   "  L.VV \n \n" + 
              
  
   "OTRO EJEMPLO: " +
    "4 4\n" +
    "....\n" +
    "VVVV\n" +
    "LLLL\n" +
    "EEEE\n  \n" 

  
);

       
        ArrayList<String> lineas = new ArrayList<>();
        String input;
        while (!(input = sc.nextLine()).isEmpty())
            lineas.add(input);

        Tablero tablero = CargadorTexto.cargar(lineas, rng);

        System.out.println("Ingrese cantidad de generaciones (0 = infinito):");
        int N = sc.nextInt();
        System.out.println(
                "Ingrese intervalo entre generaciones (ms):Si ponés 500 → el programa va a esperar medio segundo entre cada generación.\n"
                        + //
                        "\n" + //
                        "Si ponés 1000 → espera un segundo entre cada generación.\n" + //
                        "\n" + //
                        "Si ponés 0 → no hay pausa, las generaciones se muestran de golpe. ");
        int delay = sc.nextInt();

        int gen = 0;
        while (N == 0 || gen < N) {
            System.out.println("Generación " + gen + ":");
            tablero.imprimir();

            boolean cambios = tablero.evolucionar();
            if (!cambios) {
                System.out.println("No hubo cambios, terminando...");
                break;
            }

            gen++;
            Thread.sleep(delay);
        }

        sc.close();
    }
}
