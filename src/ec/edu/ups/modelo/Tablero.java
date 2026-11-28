package ec.edu.ups.modelo;

import java.io.Serializable;

/**
 * Gestiona la matriz 10x10 de casillas, el descubrimiento, la expansión recursiva
 * de áreas vacías, el marcado de minas y la verificación de victoria/derrota.
 */
public class Tablero implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final int FILAS = 10;
    public static final int COLUMNAS = 10;
    public static final int TOTAL_MINAS = 10;

    private Casilla[][] casillas;
    private GeneradoMinas generadoMinas;
    private boolean minaDetonada;
    private int casillasSegurasDescubiertas;

    public Tablero() {
        this.casillas = new Casilla[FILAS][COLUMNAS];
        this.generadoMinas = new GeneradoMinas();
        this.minaDetonada = false;
        this.casillasSegurasDescubiertas = 0;
        inicializarTablero();
    }

    /**
     * Inicializa la matriz 10x10, coloca las 10 minas y calcula las adyacencias.
     */
    public void inicializarTablero() {
        this.minaDetonada = false;
        this.casillasSegurasDescubiertas = 0;

        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                casillas[f][c] = new Casilla(f, c);
            }
        }

        generadoMinas.colocarMinasAleatorias(casillas, TOTAL_MINAS);
        generadoMinas.calcularMinasAdyacentes(casillas);
    }

    /**
     * Descubre la casilla en (fila, columna). Si está vacía (0 minas adyacentes),
     * expande automáticamente todas las casillas vecinas vacías.
     *
     * @param fila Índice de fila (0 a 9)
     * @param columna Índice de columna (0 a 9)
     * @return true si el juego continúa; false si se descubrió una mina
     * @throws ArrayIndexOutOfBoundsException Si las coordenadas están fuera de 0..9
     * @throws CasillaYaDescubiertaExcepcion Si la casilla ya había sido descubierta
     */
    public boolean descubrirCasilla(int fila, int columna)
            throws ArrayIndexOutOfBoundsException, CasillaYaDescubiertaExcepcion {
        validarCoordenadas(fila, columna);
        Casilla actual = casillas[fila][columna];

        if (actual.isDescubierta()) {
            throw new CasillaYaDescubiertaExcepcion(
                "La casilla en (" + (char) ('A' + fila) + (columna + 1) + ") ya está descubierta."
            );
        }

        if (actual.isMarcada()) {
            actual.setMarcada(false);
        }

        if (actual.isTieneMina()) {
            actual.setDescubierta(true);
            this.minaDetonada = true;
            return false;
        }

        expandirCasillasVacias(fila, columna);
        return true;
    }

    /**
     * Expansión recursiva (Flood Fill) para revelar casillas vacías conectadas
     * hasta encontrar bordes con números.
     */
    private void expandirCasillasVacias(int fila, int columna) {
        if (!esCoordenadaValida(fila, columna)) {
            return;
        }

        Casilla actual = casillas[fila][columna];
        if (actual.isDescubierta() || actual.isTieneMina() || actual.isMarcada()) {
            return;
        }

        actual.setDescubierta(true);
        casillasSegurasDescubiertas++;

        // Si no tiene minas alrededor, expande a sus 8 vecinas
        if (actual.getMinasAdyacentes() == 0) {
            for (int df = -1; df <= 1; df++) {
                for (int dc = -1; dc <= 1; dc++) {
                    if (df != 0 || dc != 0) {
                        expandirCasillasVacias(fila + df, columna + dc);
                    }
                }
            }
        }
    }

    /**
     * Marca o desmarca una casilla como sospechosa de contener mina.
     */
    public void marcarPosibleMina(int fila, int columna)
            throws ArrayIndexOutOfBoundsException, CasillaYaDescubiertaExcepcion {
        validarCoordenadas(fila, columna);
        Casilla actual = casillas[fila][columna];

        if (actual.isDescubierta()) {
            throw new CasillaYaDescubiertaExcepcion(
                "No se puede marcar una casilla que ya fue descubierta."
            );
        }
        actual.alternarMarca();
    }

    /**
     * Verifica si el jugador ha perdido (detonó una mina).
     */
    public boolean esDerrota() {
        return minaDetonada;
    }

    /**
     * Verifica si el jugador ha ganado (descubrió las 90 casillas sin mina).
     */
    public boolean esVictoria() {
        int totalSeguras = (FILAS * COLUMNAS) - TOTAL_MINAS;
        return !minaDetonada && casillasSegurasDescubiertas == totalSeguras;
    }

    private void validarCoordenadas(int fila, int columna) {
        if (!esCoordenadaValida(fila, columna)) {
            throw new ArrayIndexOutOfBoundsException(
                "Coordenadas fuera de rango: fila=" + fila + ", columna=" + columna
            );
        }
    }

    private boolean esCoordenadaValida(int fila, int columna) {
        return fila >= 0 && fila < FILAS && columna >= 0 && columna < COLUMNAS;
    }

    public Casilla getCasilla(int fila, int columna) {
        validarCoordenadas(fila, columna);
        return casillas[fila][columna];
    }

    public Casilla[][] getCasillas() {
        return casillas;
    }

    public int getCasillasSegurasDescubiertas() {
        return casillasSegurasDescubiertas;
    }
}
