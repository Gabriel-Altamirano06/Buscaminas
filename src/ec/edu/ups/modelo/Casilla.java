package ec.edu.ups.modelo;

import java.io.Serializable;

/**
 * Representa una celda individual dentro del tablero de Buscaminas.
 * Implementa Serializable para permitir el guardado y carga del estado del juego.
 */
public class Casilla implements Serializable {
    private static final long serialVersionUID = 1L;

    private int fila;
    private int columna;
    private boolean tieneMina;
    private boolean descubierta;
    private boolean marcada;
    private int minasAdyacentes;

    public Casilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        this.tieneMina = false;
        this.descubierta = false;
        this.marcada = false;
        this.minasAdyacentes = 0;
    }

    public int getFila() {
        return fila;
    }

    public void setFila(int fila) {
        this.fila = fila;
    }

    public int getColumna() {
        return columna;
    }

    public void setColumna(int columna) {
        this.columna = columna;
    }

    public boolean isTieneMina() {
        return tieneMina;
    }

    public void setTieneMina(boolean tieneMina) {
        this.tieneMina = tieneMina;
    }

    public boolean isDescubierta() {
        return descubierta;
    }

    public void setDescubierta(boolean descubierta) {
        this.descubierta = descubierta;
    }

    public boolean isMarcada() {
        return marcada;
    }

    public void setMarcada(boolean marcada) {
        this.marcada = marcada;
    }

    public int getMinasAdyacentes() {
        return minasAdyacentes;
    }

    public void setMinasAdyacentes(int minasAdyacentes) {
        this.minasAdyacentes = minasAdyacentes;
    }

    /**
     * Alterna la marca (bandera) de sospecha de mina si la casilla no está descubierta.
     */
    public void alternarMarca() {
        if (!this.descubierta) {
            this.marcada = !this.marcada;
        }
    }

    /**
     * Devuelve el símbolo visual de la casilla para la vista en consola:
     * - Cubierta: "#" (o "?" si no está marcada)
     * - Marcada: "P" (Bandera / Posible mina)
     * - Mina descubierta: "X"
     * - Vacía sin minas alrededor: "V"
     * - Vacía con minas alrededor: número de minas ("1"-"8")
     */
    public String obtenerRepresentacionConsola(boolean revelarTodo) {
        if (!descubierta && !revelarTodo) {
            return marcada ? "P" : "-";
        }
        if (tieneMina) {
            return "X";
        }
        if (minasAdyacentes == 0) {
            return "V";
        }
        return String.valueOf(minasAdyacentes);
    }

    @Override
    public String toString() {
        return obtenerRepresentacionConsola(false);
    }
}
