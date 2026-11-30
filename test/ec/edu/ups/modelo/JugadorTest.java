package ec.edu.ups.modelo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class JugadorTest {

    private Jugador jugador;

    @BeforeEach
    void setUp() {
        jugador = new Jugador("Gabo");
    }

    // Prueba 1: Verificar los valores iniciales del jugador.
    @Test
    void testConstructor() {
        assertEquals("Gabo", jugador.getNombre());
        assertEquals(0, jugador.getMovimientos());
        assertEquals(0, jugador.getCasillasMarcadas());
        assertFalse(jugador.isGanador());
    }

    // Prueba 2: Incrementar el contador de movimientos.
    @Test
    void testIncrementarMovimientos() {
        jugador.incrementarMovimientos();
        jugador.incrementarMovimientos();

        assertEquals(2, jugador.getMovimientos());
    }

    // Prueba 3: Registrar una marca.
    @Test
    void testRegistrarMarca() {
        jugador.registrarMarca(true);

        assertEquals(1, jugador.getCasillasMarcadas());
    }

    // Prueba 4: Retirar una marca registrada.
    @Test
    void testRetirarMarca() {
        jugador.registrarMarca(true);
        jugador.registrarMarca(false);

        assertEquals(0, jugador.getCasillasMarcadas());
    }

    // Prueba 5: Evitar que el contador de marcas sea negativo.
    @Test
    void testRetirarMarcaSinMarcasRegistradas() {
        jugador.registrarMarca(false);

        assertEquals(0, jugador.getCasillasMarcadas());
    }

    // Prueba 6: Verificar los métodos getters y setters.
    @Test
    void testGettersYSetters() {
        jugador.setNombre("Mateo");
        jugador.setMovimientos(5);
        jugador.setCasillasMarcadas(3);

        assertEquals("Mateo", jugador.getNombre());
        assertEquals(5, jugador.getMovimientos());
        assertEquals(3, jugador.getCasillasMarcadas());
    }

    // Prueba 7: Cambiar el estado de victoria.
    @Test
    void testEstadoGanador() {
        jugador.setGanador(true);

        assertTrue(jugador.isGanador());

        jugador.setGanador(false);

        assertFalse(jugador.isGanador());
    }

    // Prueba 8: Verificar la representación textual del jugador.
    @Test
    void testToString() {
        String resultado = jugador.toString();

        assertTrue(resultado.contains("Gabo"));
        assertTrue(resultado.contains("movimientos=0"));
        assertTrue(resultado.contains("casillasMarcadas=0"));
        assertTrue(resultado.contains("ganador=false"));
    }
}