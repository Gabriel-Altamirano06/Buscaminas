package ec.edu.ups.modelo;

import java.io.Serializable;
import java.util.Random;

/**
 * Clase encargada de distribuir aleatoriamente las minas en la matriz
 * y calcular la cantidad de minas adyacentes para cada casilla.
 */
public class GeneradoMinas implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Random random;

    public GeneradoMinas() {
        this.random = new Random();
    }

    /**
     * Coloca de forma aleatoria la cantidad indicada de minas sin repetir posiciones.
     *
     * @param casillas Matriz de casillas del tablero
     * @param cantidadMinas Total de minas a colocar (por defecto 10)
     */
    public void colocarMinasAleatorias(Casilla[][] casillas, int cantidadMinas) {
        int filas = casillas.length;
        int columnas = casillas[0].length;
        int minasColocadas = 0;

        while (minasColocadas < cantidadMinas) {
            int filaAleatoria = random.nextInt(filas);
            int colAleatoria = random.nextInt(columnas);

            if (!casillas[filaAleatoria][colAleatoria].isTieneMina()) {
                casillas[filaAleatoria][colAleatoria].setTieneMina(true);
                minasColocadas++;
            }
        }
    }

    /**
     * Calcula y asigna el número de minas adyacentes (incluyendo diagonales)
     * para cada casilla del tablero.
     *
     * @param casillas Matriz de casillas del tablero
     */
    public void calcularMinasAdyacentes(Casilla[][] casillas) {
        int filas = casillas.length;
        int columnas = casillas[0].length;

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (!casillas[f][c].isTieneMina()) {
                    int conteo = contarMinasAlrededor(casillas, f, c);
                    casillas[f][c].setMinasAdyacentes(conteo);
                }
            }
        }
    }

    /**
     * Cuenta las minas en las 8 posiciones vecinas (ortogonales y diagonales).
     */
    private int contarMinasAlrededor(Casilla[][] casillas, int fila, int columna) {
        int contador = 0;
        int filas = casillas.length;
        int columnas = casillas[0].length;

        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) {
                    continue;
                }
                int nf = fila + df;
                int nc = columna + dc;

                if (nf >= 0 && nf < filas && nc >= 0 && nc < columnas) {
                    if (casillas[nf][nc].isTieneMina()) {
                        contador++;
                    }
                }
            }
        }
        return contador;
    }
}
