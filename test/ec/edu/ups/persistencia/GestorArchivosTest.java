
package ec.edu.ups.persistencia;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import ec.edu.ups.modelo.Jugador;
import ec.edu.ups.modelo.Partida;
import ec.edu.ups.modelo.Tablero;

public class GestorArchivosTest {

    @TempDir
    Path carpetaTemporal;

    @Test
    void guardarYCargarPartidaConservaElEstado()
            throws IOException, ClassNotFoundException {

        Path archivo = carpetaTemporal.resolve("partida_prueba.dat");

        GestorArchivos gestor =
                new GestorArchivos(archivo.toString());

        Tablero tablero = new Tablero();
        Jugador jugador = new Jugador("Prueba");

        jugador.incrementarMovimientos();
        jugador.registrarMarca(true);
        jugador.setGanador(true);

        tablero.getCasilla(0, 0).setMarcada(true);

        Partida partida = new Partida(tablero, jugador);

        gestor.guardarPartida(partida);

        assertTrue(Files.exists(archivo));

        Partida recuperada = gestor.cargarPartida();

        assertNotNull(recuperada);
        assertEquals("Prueba", recuperada.getJugador().getNombre());
        assertEquals(1, recuperada.getJugador().getMovimientos());
        assertEquals(1, recuperada.getJugador().getCasillasMarcadas());
        assertTrue(recuperada.getJugador().isGanador());
        assertTrue(recuperada.getTablero().getCasilla(0, 0).isMarcada());
    }

    @Test
    void comprobarExistenciaDePartidaGuardada()
            throws IOException {

        Path archivo = carpetaTemporal.resolve("existencia.dat");

        GestorArchivos gestor =
                new GestorArchivos(archivo.toString());

        assertFalse(gestor.existePartidaGuardada());

        gestor.guardarPartida(
                new Partida(new Tablero(), new Jugador("Prueba"))
        );

        assertTrue(gestor.existePartidaGuardada());
    }

    @Test
    void cargarPartidaInexistenteLanzaIOException() {

        Path archivo = carpetaTemporal.resolve("inexistente.dat");

        GestorArchivos gestor =
                new GestorArchivos(archivo.toString());

        assertThrows(
                IOException.class,
                () -> gestor.cargarPartida()
        );
    }

    @Test
    void cargarArchivoConContenidoInvalidoLanzaIOException()
            throws IOException {

        Path archivo = carpetaTemporal.resolve("invalido.dat");

        // Guardamos un String en lugar de una Partida.
        try (ObjectOutputStream salida =
                new ObjectOutputStream(Files.newOutputStream(archivo))) {

            salida.writeObject("Esto no es una partida");
        }

        GestorArchivos gestor =
                new GestorArchivos(archivo.toString());

        assertThrows(
                IOException.class,
                () -> gestor.cargarPartida()
        );
    }
}
