package ec.edu.ups.modelo;

import java.io.Serializable;

/**
 * Representa al jugador de la partida, almacenando su nombre,
 * movimientos realizados y estado de la partida.
 */
public class Jugador implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private int movimientos;
    private int casillasMarcadas;
    private boolean ganador;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.movimientos = 0;
        this.casillasMarcadas = 0;
        this.ganador = false;
    }

    public void incrementarMovimientos() {
        this.movimientos++;
    }

    public void registrarMarca(boolean marcada) {
        if (marcada) {
            this.casillasMarcadas++;
        } else if (this.casillasMarcadas > 0) {
            this.casillasMarcadas--;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getMovimientos() {
        return movimientos;
    }

    public void setMovimientos(int movimientos) {
        this.movimientos = movimientos;
    }

    public int getCasillasMarcadas() {
        return casillasMarcadas;
    }

    public void setCasillasMarcadas(int casillasMarcadas) {
        this.casillasMarcadas = casillasMarcadas;
    }

    public boolean isGanador() {
        return ganador;
    }

    public void setGanador(boolean ganador) {
        this.ganador = ganador;
    }

    @Override
    public String toString() {
        return "Jugador{" +
                "nombre='" + nombre + '\'' +
                ", movimientos=" + movimientos +
                ", casillasMarcadas=" + casillasMarcadas +
                ", ganador=" + ganador +
                '}';
    }
}
