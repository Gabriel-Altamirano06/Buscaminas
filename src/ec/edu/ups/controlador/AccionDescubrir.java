
package ec.edu.ups.controlador;

import ec.edu.ups.modelo.Casilla;
import ec.edu.ups.modelo.CasillaYaDescubiertaExcepcion;
import ec.edu.ups.modelo.Jugador;
import ec.edu.ups.modelo.Tablero;


// Accion encargada de descubrir una casilla del tablero.

public class AccionDescubrir extends AccionJuego {

    @Override
    public void ejecutar(
            Tablero tablero,
            Jugador jugador,
            int fila,
            int columna
    ) throws CasillaYaDescubiertaExcepcion {

        Casilla casilla = tablero.getCasilla(fila, columna);

        boolean estabaMarcada = casilla.isMarcada();

        tablero.descubrirCasilla(fila, columna);

        // Si estaba marcada, se actualiza el contador del jugador.
        if (estabaMarcada) {
            jugador.registrarMarca(false);
        }

        jugador.incrementarMovimientos();
    }
}
