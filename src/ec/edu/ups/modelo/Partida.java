package ec.edu.ups.modelo;

import java.io.Serializable;

/**
 * Agrupa el tablero y el jugador para guardarlos juntos en un solo archivo.
 * Es Serializable porque Tablero y Jugador tambien lo son.
 */
public class Partida implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Tablero tablero;
    private final Jugador jugador;

    public Partida(Tablero tablero, Jugador jugador) {
        this.tablero = tablero;
        this.jugador = jugador;
    }

    public Tablero getTablero() {
        return tablero;
    }

    public Jugador getJugador() {
        return jugador;
    }
}
