
package ec.edu.ups.controlador;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ec.edu.ups.modelo.Casilla;
import ec.edu.ups.modelo.CasillaYaDescubiertaExcepcion;
import ec.edu.ups.modelo.Jugador;
import ec.edu.ups.modelo.Tablero;

public class AccionJuegoTest {

    private Tablero tablero;
    private Jugador jugador;

    @BeforeEach
    void setUp() {
        tablero = new Tablero();
        jugador = new Jugador("Jugador de prueba");
    }

    private int[] buscarCasillaSegura() {
        for (int f = 0; f < Tablero.FILAS; f++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                if (!tablero.getCasilla(f, c).isTieneMina()) {
                    return new int[] {f, c};
                }
            }
        }
        throw new AssertionError("No se encontró una casilla segura");
    }

    @Test
    void testAccionMarcarYDesmarcar()
            throws CasillaYaDescubiertaExcepcion {

        int[] posicion = buscarCasillaSegura();

        AccionJuego accion = new AccionMarcar();

        accion.ejecutar(tablero, jugador, posicion[0], posicion[1]);

        assertTrue(tablero.getCasilla(posicion[0], posicion[1]).isMarcada());
        assertEquals(1, jugador.getCasillasMarcadas());
        assertEquals(1, jugador.getMovimientos());

        accion.ejecutar(tablero, jugador, posicion[0], posicion[1]);

        assertFalse(tablero.getCasilla(posicion[0], posicion[1]).isMarcada());
        assertEquals(0, jugador.getCasillasMarcadas());
        assertEquals(2, jugador.getMovimientos());
    }

    @Test
    void testAccionDescubrirActualizaMovimiento()
            throws CasillaYaDescubiertaExcepcion {

        int[] posicion = buscarCasillaSegura();

        AccionJuego accion = new AccionDescubrir();

        accion.ejecutar(tablero, jugador, posicion[0], posicion[1]);

        assertTrue(tablero.getCasilla(posicion[0], posicion[1]).isDescubierta());
        assertEquals(1, jugador.getMovimientos());
    }

    @Test
    void testDescubrirCasillaMarcadaActualizaContador()
            throws CasillaYaDescubiertaExcepcion {

        int[] posicion = buscarCasillaSegura();

        AccionJuego accionMarcar = new AccionMarcar();
        AccionJuego accionDescubrir = new AccionDescubrir();

        accionMarcar.ejecutar(tablero, jugador, posicion[0], posicion[1]);

        assertEquals(1, jugador.getCasillasMarcadas());

        accionDescubrir.ejecutar(tablero, jugador, posicion[0], posicion[1]);

        Casilla casilla = tablero.getCasilla(posicion[0], posicion[1]);

        assertTrue(casilla.isDescubierta());
        assertFalse(casilla.isMarcada());
        assertEquals(0, jugador.getCasillasMarcadas());
        assertEquals(2, jugador.getMovimientos());
    }
}
