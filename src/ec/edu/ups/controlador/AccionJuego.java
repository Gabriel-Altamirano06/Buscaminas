
package ec.edu.ups.controlador;

import ec.edu.ups.modelo.Tablero;
import ec.edu.ups.modelo.Jugador;
import ec.edu.ups.modelo.CasillaYaDescubiertaExcepcion;


// Clase abstracta que representa una accion general del juego.
// Las clases hijas implementan las acciones especificas.

public abstract class AccionJuego {


 // Ejecuta una accion sobre el tablero y actualiza al jugador.

    public abstract void ejecutar(
            Tablero tablero,
            Jugador jugador,
            int fila,
            int columna
    ) throws CasillaYaDescubiertaExcepcion;
}
