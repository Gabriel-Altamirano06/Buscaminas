package ec.edu.ups;

import ec.edu.ups.controlador.ControladorJuego;
import ec.edu.ups.persistencia.GestorArchivos;
import ec.edu.ups.vista.VistaConsola;

/**
 * Clase principal: solo crea las piezas del MVC y arranca el juego.
 */
public class Juego {
    public static void main(String[] args) {
        VistaConsola vista = new VistaConsola();
        GestorArchivos gestorArchivos = new GestorArchivos();
        ControladorJuego controlador = new ControladorJuego(vista, gestorArchivos);
        controlador.iniciar();
    }
}
