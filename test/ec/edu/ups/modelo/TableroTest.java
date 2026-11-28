
package ec.edu.ups.modelo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TableroTest {

    private Tablero tablero;

    @BeforeEach
    void setUp() {
        tablero = new Tablero();
    }

    // Busca una casilla segura.
    private int[] buscarCasillaSegura() {

        for (int f = 0; f < Tablero.FILAS; f++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {

                if (!tablero.getCasilla(f, c).isTieneMina()) {
                    return new int[] {f, c};
                }
            }
        }

        return new int[] {-1, -1};
    }

    // Busca una casilla que contenga una mina.
    private int[] buscarCasillaConMina() {

        for (int f = 0; f < Tablero.FILAS; f++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {

                if (tablero.getCasilla(f, c).isTieneMina()) {
                    return new int[] {f, c};
                }
            }
        }

        return new int[] {-1, -1};
    }

    // PRUEBA 1: Tablero de 10x10 y 10 minas.
    @Test
    void testMatriz10x10Y10Minas() {

        Casilla[][] casillas = tablero.getCasillas();

        assertEquals(10, casillas.length);
        assertEquals(10, casillas[0].length);

        int conteoMinas = 0;

        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {

                assertNotNull(casillas[f][c]);

                if (casillas[f][c].isTieneMina()) {
                    conteoMinas++;
                }
            }
        }

        assertEquals(10, conteoMinas);
    }

    // PRUEBA 2: Calculo de minas adyacentes y diagonales.
    @Test
    void testCalculoMinasAdyacentes() {

        Casilla[][] matrizPrueba = new Casilla[3][3];

        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                matrizPrueba[f][c] = new Casilla(f, c);
            }
        }

        matrizPrueba[0][0].setTieneMina(true);
        matrizPrueba[0][2].setTieneMina(true);
        matrizPrueba[2][0].setTieneMina(true);
        matrizPrueba[2][2].setTieneMina(true);

        GeneradoMinas generador = new GeneradoMinas();
        generador.calcularMinasAdyacentes(matrizPrueba);

        assertEquals(4, matrizPrueba[1][1].getMinasAdyacentes());
    }

    // PRUEBA 3: Descubrimiento de una casilla segura.
    @Test
    void testDescubrimientoCasillaSegura()
            throws CasillaYaDescubiertaExcepcion {

        int[] coordenadas = buscarCasillaSegura();

        assertTrue(coordenadas[0] >= 0);

        int fila = coordenadas[0];
        int columna = coordenadas[1];

        boolean resultado = tablero.descubrirCasilla(fila, columna);

        assertTrue(resultado);
        assertTrue(tablero.getCasilla(fila, columna).isDescubierta());
    }

    // PRUEBA 4: Marcar y desmarcar una casilla.
    @Test
    void testMarcarYDesmarcarPosibleMina()
            throws CasillaYaDescubiertaExcepcion {

        assertFalse(tablero.getCasilla(0, 0).isMarcada());

        tablero.marcarPosibleMina(0, 0);

        assertTrue(tablero.getCasilla(0, 0).isMarcada());

        assertEquals("P",
                tablero.getCasilla(0, 0).obtenerRepresentacionConsola(false));

        tablero.marcarPosibleMina(0, 0);

        assertFalse(tablero.getCasilla(0, 0).isMarcada());
    }

    // PRUEBA 5: Coordenadas fuera del rango permitido.
    @Test
    void testCoordenadasFueraDeRango() {

        assertThrows(ArrayIndexOutOfBoundsException.class,
                () -> tablero.descubrirCasilla(-1, 5));

        assertThrows(ArrayIndexOutOfBoundsException.class,
                () -> tablero.descubrirCasilla(10, 0));

        assertThrows(ArrayIndexOutOfBoundsException.class,
                () -> tablero.marcarPosibleMina(0, 10));
    }

    // PRUEBA 6: Casilla descubierta dos veces.
    @Test
    void testCasillaYaDescubierta()
            throws CasillaYaDescubiertaExcepcion {

        int[] coordenadas = buscarCasillaSegura();

        assertTrue(coordenadas[0] >= 0);

        int fila = coordenadas[0];
        int columna = coordenadas[1];

        tablero.descubrirCasilla(fila, columna);

        assertThrows(CasillaYaDescubiertaExcepcion.class,
                () -> tablero.descubrirCasilla(fila, columna));

        assertThrows(CasillaYaDescubiertaExcepcion.class,
                () -> tablero.marcarPosibleMina(fila, columna));
    }

    // PRUEBA 7: Derrota al descubrir una mina.
    @Test
    void testCondicionDerrota()
            throws CasillaYaDescubiertaExcepcion {

        int[] coordenadas = buscarCasillaConMina();

        assertTrue(coordenadas[0] >= 0);

        boolean resultado = tablero.descubrirCasilla(
                coordenadas[0], coordenadas[1]);

        assertFalse(resultado);
        assertTrue(tablero.esDerrota());
        assertFalse(tablero.esVictoria());
    }

    // PRUEBA 8: Victoria al descubrir las 90 casillas seguras.
    @Test
    void testCondicionVictoria()
            throws CasillaYaDescubiertaExcepcion {

        for (int f = 0; f < Tablero.FILAS; f++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {

                Casilla casilla = tablero.getCasilla(f, c);

                if (!casilla.isTieneMina() && !casilla.isDescubierta()) {
                    tablero.descubrirCasilla(f, c);
                }
            }
        }

        assertEquals(90, tablero.getCasillasSegurasDescubiertas());
        assertTrue(tablero.esVictoria());
        assertFalse(tablero.esDerrota());
    }

    // PRUEBA 9: Expansion automatica de casillas vacias.
    @Test
    void testExpansionAutomatica()
            throws CasillaYaDescubiertaExcepcion {

        Casilla[][] casillas = tablero.getCasillas();

        // Preparar una distribucion controlada.
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {

                casillas[f][c].setTieneMina(false);
                casillas[f][c].setDescubierta(false);
                casillas[f][c].setMarcada(false);
                casillas[f][c].setMinasAdyacentes(0);
            }
        }

        // Colocar 10 minas en la esquina inferior derecha.
        for (int f = 8; f < 10; f++) {
            for (int c = 5; c < 10; c++) {
                casillas[f][c].setTieneMina(true);
            }
        }

        // Calcular nuevamente las minas adyacentes.
        GeneradoMinas generador = new GeneradoMinas();
        generador.calcularMinasAdyacentes(casillas);

        // Descubrir una casilla vacia.
        boolean resultado = tablero.descubrirCasilla(0, 0);

        assertTrue(resultado);

        // Comprobar que se descubrio la casilla seleccionada.
        assertTrue(tablero.getCasilla(0, 0).isDescubierta());

        // Comprobar la expansion de las casillas vecinas.
        assertTrue(tablero.getCasilla(0, 1).isDescubierta());
        assertTrue(tablero.getCasilla(1, 0).isDescubierta());
        assertTrue(tablero.getCasilla(1, 1).isDescubierta());

        // Comprobar que se descubre una casilla numerada.
        assertTrue(tablero.getCasilla(7, 4).isDescubierta());

        // Comprobar que la expansion no descubre las minas.
        assertFalse(tablero.getCasilla(8, 5).isDescubierta());

        assertTrue(tablero.getCasillasSegurasDescubiertas() > 1);
    }
}
