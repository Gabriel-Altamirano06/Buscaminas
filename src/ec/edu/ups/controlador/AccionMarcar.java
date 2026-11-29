
package ec.edu.ups.controlador;

import ec.edu.ups.modelo.Casilla;
import ec.edu.ups.modelo.CasillaYaDescubiertaExcepcion;
import ec.edu.ups.modelo.Jugador;
import ec.edu.ups.modelo.Tablero;


 // Accion encargada de marcar y desmarcar casillas.

public class AccionMarcar extends AccionJuego {

    @Override
    public void ejecutar(
            Tablero tablero,
            Jugador jugador,
            int fila,
            int columna
    ) throws CasillaYaDescubiertaExcepcion {

        Casilla casilla = tablero.getCasilla(fila, columna);

        boolean estabaMarcada = casilla.isMarcada();

        tablero.marcarPosibleMina(fila, columna);

        // Actualiza el contador según el nuevo estado de la casilla.
        jugador.registrarMarca(!estabaMarcada);

        jugador.incrementarMovimientos();
    }
}
