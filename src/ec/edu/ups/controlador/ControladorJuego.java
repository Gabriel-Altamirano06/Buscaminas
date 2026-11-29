
package ec.edu.ups.controlador;

import ec.edu.ups.modelo.CasillaYaDescubiertaExcepcion;
import ec.edu.ups.modelo.CoordenadaInvalidaExcepcion;
import ec.edu.ups.modelo.Jugador;
import ec.edu.ups.modelo.Partida;
import ec.edu.ups.modelo.Tablero;
import ec.edu.ups.persistencia.GestorArchivos;
import ec.edu.ups.vista.VistaConsola;

import java.io.IOException;

/**
 * CONTROLADOR del patron MVC.
 * Recibe las acciones del usuario, coordina el modelo
 * y solicita a la vista que muestre los resultados.
 */
public class ControladorJuego {

    private final VistaConsola vista;
    private final GestorArchivos gestorArchivos;

    private Tablero tablero;
    private Jugador jugador;

    public ControladorJuego(
            VistaConsola vista,
            GestorArchivos gestorArchivos) {

        this.vista = vista;
        this.gestorArchivos = gestorArchivos;
    }

    // ---------------------- MENU PRINCIPAL ----------------------

    public void iniciar() {

        boolean salir = false;

        while (!salir) {

            vista.mostrarMenuPrincipal();

            int opcion = vista.leerOpcionMenu();

            switch (opcion) {

                case 1:
                    nuevaPartida();
                    break;

                case 2:
                    cargarPartida();
                    break;

                case 3:
                    vista.mostrarMensaje(
                            "Gracias por jugar. Hasta pronto!");
                    salir = true;
                    break;

                default:
                    vista.mostrarError(
                            "Opcion invalida, escribe 1, 2 o 3.");
            }
        }
    }

    private void nuevaPartida() {

        String nombre = vista.pedirNombre();

        if (nombre.isEmpty()) {
            nombre = "Jugador";
        }

        tablero = new Tablero();
        jugador = new Jugador(nombre);

        jugar();
    }

    private void cargarPartida() {

        if (!gestorArchivos.existePartidaGuardada()) {

            vista.mostrarError(
                    "No hay ninguna partida guardada.");
            return;
        }

        try {

            Partida partida = gestorArchivos.cargarPartida();

            tablero = partida.getTablero();
            jugador = partida.getJugador();

            vista.mostrarMensaje(
                    "Partida cargada correctamente.");

            jugar();

        } catch (IOException | ClassNotFoundException e) {

            vista.mostrarError(
                    "No se pudo cargar la partida: "
                    + e.getMessage());
        }
    }

    // ---------------------- CICLO DE JUEGO ----------------------

    private void jugar() {

        vista.mostrarInstrucciones();

        boolean continuar = true;

        while (continuar
                && !tablero.esDerrota()
                && !tablero.esVictoria()) {

            vista.mostrarTablero(tablero, jugador, false);

            String entrada = vista.pedirComando();

            try {

                continuar = procesarComando(entrada);

            } catch (CoordenadaInvalidaExcepcion e) {

                vista.mostrarError(e.getMessage());

            } catch (CasillaYaDescubiertaExcepcion e) {

                vista.mostrarError(e.getMessage());

            } catch (ArrayIndexOutOfBoundsException e) {

                vista.mostrarError(
                        "Coordenadas fuera del tablero.");
            }
        }

        mostrarResultadoFinal();
    }

    private void mostrarResultadoFinal() {

        if (tablero.esDerrota()) {

            vista.mostrarTablero(tablero, jugador, true);

            vista.mostrarMensaje(
                    "\nBOOM! Pisaste una mina, "
                    + jugador.getNombre() + ". Perdiste.");

        } else if (tablero.esVictoria()) {

            jugador.setGanador(true);

            vista.mostrarTablero(tablero, jugador, true);

            vista.mostrarMensaje(
                    "\nFelicidades " + jugador.getNombre()
                    + "! Ganaste en "
                    + jugador.getMovimientos()
                    + " movimientos.");
        }
    }

    // ---------------------- PROCESAMIENTO DE COMANDOS ----------------------

 
    // Interpreta los comandos escritos por el jugador.
    // Utiliza AccionJuego como clase padre para ejecutar diferentes acciones mediante polimorfismo.
     
    private boolean procesarComando(String entrada)
            throws CoordenadaInvalidaExcepcion,
            CasillaYaDescubiertaExcepcion {

        if (entrada == null || entrada.isEmpty()) {

            throw new CoordenadaInvalidaExcepcion(
                    "No escribiste nada. Ejemplo: D A5");
        }

        String[] partes = entrada.split("\\s+");

        String comando = partes[0].toUpperCase();

        if (comando.equals("S")) {
            return false;
        }

        if (comando.equals("G")) {
            guardarPartida();
            return true;
        }

        if (comando.equals("D") || comando.equals("M")) {

            if (partes.length != 2) {

                throw new CoordenadaInvalidaExcepcion(
                        "Formato correcto: D A5 o M B7.");
            }

            int[] posicion = convertirCoordenada(partes[1]);

            AccionJuego accion;

            if (comando.equals("D")) {

                accion = new AccionDescubrir();

            } else {

                accion = new AccionMarcar();
            }

            // Polimorfismo: se ejecuta la implementacion
            // correspondiente al tipo de accion seleccionado.
            accion.ejecutar(
                    tablero,
                    jugador,
                    posicion[0],
                    posicion[1]);

            return true;
        }

        // Tambien permite escribir directamente una coordenada.
        if (partes.length == 1) {

            int[] posicion = convertirCoordenada(partes[0]);

            AccionJuego accion = new AccionDescubrir();

            accion.ejecutar(
                    tablero,
                    jugador,
                    posicion[0],
                    posicion[1]);

            return true;
        }

        throw new CoordenadaInvalidaExcepcion(
                "Comando desconocido: " + partes[0]);
    }

    // ---------------------- PERSISTENCIA ----------------------

    private void guardarPartida() {

        try {

            gestorArchivos.guardarPartida(
                    new Partida(tablero, jugador));

            vista.mostrarMensaje(
                    "Partida guardada correctamente.");

        } catch (IOException e) {

            vista.mostrarError(
                    "No se pudo guardar la partida: "
                    + e.getMessage());
        }
    }

    // ---------------------- COORDENADAS ----------------------

// Convierte una coordenada como A5 en indices de matriz. Filas: A-J. Columnas: 1-10.
    private int[] convertirCoordenada(String texto)
            throws CoordenadaInvalidaExcepcion {

        String t = texto.toUpperCase();

        if (!t.matches("[A-Z][0-9]{1,2}")) {

            throw new CoordenadaInvalidaExcepcion(
                    "Coordenada invalida: \"" + texto
                    + "\". Usa letra y numero, por ejemplo A5.");
        }

        int fila = t.charAt(0) - 'A';

        int columna =
                Integer.parseInt(t.substring(1)) - 1;

        if (fila < 0 || fila >= Tablero.FILAS
                || columna < 0
                || columna >= Tablero.COLUMNAS) {

            throw new CoordenadaInvalidaExcepcion(
                    "La coordenada " + t
                    + " esta fuera del tablero "
                    + "(filas A-J, columnas 1-10).");
        }

        return new int[] { fila, columna };
    }
}
