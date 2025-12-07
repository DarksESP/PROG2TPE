
NOMBRE Y APELLIDO: HERNÁN LUIS VALEA

🧩 README – Juego de la Vida 
📌 Descripción general

Este proyecto implementa una versión extendida del Juego de la Vida, donde cada celda del tablero puede encontrarse en diferentes estados:

Viva (V)

Muerta (.)

Latente (L)

Enferma (E)

El sistema lee un archivo de texto con las dimensiones del tablero y su estado inicial, procesa la evolución del sistema generación tras generación según las reglas definidas, y muestra el resultado por consola.


▶️ Cómo ejecutar

Ejecutá el programa indicando la clase principal (CLI)

<filas> <columnas>
VMV..
..V..
.....
5      ← cantidad de generaciones
300    ← tiempo entre generaciones (ms)


📝 Formato del archivo El archivo debe tener el siguiente formato:

 Primera línea: dos enteros separados por espacio <filas> <columnas> Ejemplo: 4 4 
 
 EL USUARIO LE DA A ENTER

 A partir de la segunda línea: una matriz de celdas, donde cada posición contiene un código válido.

  Por ejemplo:
  VVVV
  LLLL
  ....
  EEEE
   
  EL USUARIO APRETA ENTER

  Cada celda se representa por una cadena predefinida (por ejemplo V para viva, . para muerta, E para enferma, L para Latente). El modelo puede ampliarse según lo que permita tu implementación



⏱️ Parámetros adicionales: generaciones y tiempo de actualización

Además del tablero inicial, el usuario debe indicar:

Cuántas generaciones desea simular (1, 2, 3, 4, o incluso pueden ser infinitas y no se detiene hasta que no haya cambios)
EL USUARIO APRETA ENTER

Cada cuántos milisegundos debe actualizarse la visualización (0, 500, 1000)
EL USUARIO APRETA ENTER

🧱 Diseño del sistema

El diseño está basado en objetos simples, con responsabilidades bien divididas. Las clases principales son:

📌 Celda

Representa una celda individual del tablero.

Guarda su fila y columna.

Contiene un Estado (Strategy Pattern).

Métodos:

estaViva()

siguienteEstado(int vecinos) → delega en el estado

getters de posición


📌 Estados (Estado, Viva, Muerta, Latente, Enferma)

Patrón utilizado: State / Polimorfismo

Cada estado define cómo evoluciona una celda según sus vecinos vivos:

Ejemplo:

Viva puede morir por soledad o sobrepoblación.

Muerta puede revivir si tiene vecinos específicos.

Latente / Enferma pueden tener reglas propias (según tu implementación).

📌 Tablero

Contiene la matriz de celdas y maneja la evolución del sistema.

Responsabilidades:

Guardar el estado actual.

Generar un nuevo tablero para la siguiente generación.

Contar vecinos vivos alrededor de una celda.

Mostrar/serializar el tablero.

Métodos principales:

contarVecinosVivos(f, c)

generacionSiguiente()

mostrar()



📌 CargadorTexto

Se encarga de leer y validar el archivo de entrada.

Responsabilidades:

Validar dimensiones.

Validar caracteres.

Crear el tablero inicial.

Informar cualquier error de formato.

Implementa manejo de errores robusto:

Si se encuentra un dato inválido → mensaje y fin del programa.


📌 CLI (Command Line Interface)

Es la clase principal del sistema.
Responsabilidades:

Leer el archivo ingresado por el usuario.

Invocar al CargadorTexto.

Controlar la simulación.

Mostrar las generaciones por consola.


🔁 Flujo de ejecución

El usuario ejecuta:


CLI pasa el archivo a CargadorTexto.

CargadorTexto valida y crea un Tablero.

Se muestra la Generación 0.

Tablero calcula la siguiente generación.

Se repite mientras haya cambios o según lo que defina tu programa.

Se muestran las generaciones resultantes.


Extensión del juego mediante nuevas reglas

Para permitir agregar nuevas reglas al juego sin modificar el código existente, podriamos definir una arquitectura basada en polimorfismo.
El objetivo es que el motor del juego no necesite saber qué tipo de regla se está usando, y que agregar reglas nuevas implique solo crear una nueva clase, sin tocar el código ya escrito.

✔️ Interfaz Regla

Se define una interfaz:

public interface Regla {
    boolean aplica(Celda celda, int vecinosVivos);
}


Cada implementación representa una regla del juego.
El método aplica(...) devuelve:

true → la regla se cumple y la celda debe tomar cierta acción (por ejemplo revivir, morir, etc.)

false → la regla no se cumple.

✔️ Ejemplo de reglas concretas

Por ejemplo, una regla que dice “una célula revive si tiene exactamente 3 vecinos vivos”:

public class ReglaRevivirTres implements Regla {
    @Override
    public boolean aplica(Celda celda, int vecinosVivos) {
        return !celda.estaViva() && vecinosVivos == 3;
    }
}


Otra regla distinta, “una célula viva muere si tiene menos de 2 vecinos vivos”:

public class ReglaMuerteSoledad implements Regla {
    @Override
    public boolean aplica(Celda celda, int vecinosVivos) {
        return celda.estaViva() && vecinosVivos < 2;
    }
}

✔️ Cómo las usa el motor del juego

El motor del juego recibe una lista de reglas:

ArrayList<Regla> reglas;


Y simplemente las evalúa:

for (Regla r : reglas) {
    if (r.aplica(celda, vecinos)) {
        // La regla se cumple → aplicar el efecto
        celda.aplicarRegla(r);
    }
}
