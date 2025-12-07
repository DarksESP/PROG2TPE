

import java.util.Locale;

/**
 * Fábrica simple para crear EstadoCelda a partir de un símbolo.
 * Agregar nuevos estados aquí si se incorporan nuevos símbolos.
 */
public class EstadoFactory {

    public static EstadoCelda fromChar(char ch) {
        ch = Character.toUpperCase(ch);
        switch (ch) {
            case 'V': return new Viva();
            case '.': return new Muerta();
            case 'E': return new Enferma();
            case 'L': return new Latente();
            default: return new Muerta(); // por defecto
        }
    }
}
