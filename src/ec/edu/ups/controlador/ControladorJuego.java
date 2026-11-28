package ec.edu.ups.controlador;

import ec.edu.ups.modelo.Casilla;
import ec.edu.ups.modelo.CasillaYaDescubiertaExcepcion;
import ec.edu.ups.modelo.CoordenadaInvalidaExcepcion;
import ec.edu.ups.modelo.Jugador;
import ec.edu.ups.modelo.Partida;
import ec.edu.ups.modelo.Tablero;
import ec.edu.ups.persistencia.GestorArchivos;
import ec.edu.ups.vista.VistaConsola;

import java.io.IOException;

/**
 * CONTROLADOR del patron MVC: recibe lo que escribe el usuario en la vista,
 * se lo pasa al modelo (Tablero y Jugador) y le dice a la vista que mostrar.
 * Tambien se encarga de atrapar las excepciones.
 */
public class ControladorJuego {

    private final VistaConsola vista;
    private final GestorArchivos gestorArchivos;

    private Tablero tablero;
    private Jugador jugador;

    public ControladorJuego(VistaConsola vista, GestorArchivos gestorArchivos) {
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
                    vista.mostrarMensaje("Gracias por jugar. Hasta pronto!");
                    salir = true;
                    break;
                default:
                    vista.mostrarError("Opcion invalida, escribe 1, 2 o 3.");
            }
        }
    }

    private void nuevaPartida() {
        String nombre = vista.pedirNombre();
        if (nombre.isEmpty()) {
            nombre = "Jugador"; // nombre por defecto si no escribe nada
        }
        tablero = new Tablero();
        jugador = new Jugador(nombre);
        jugar();
    }

    private void cargarPartida() {
        if (!gestorArchivos.existePartidaGuardada()) {
            vista.mostrarError("No hay ninguna partida guardada.");
            return;
        }
        try {
            Partida partida = gestorArchivos.cargarPartida();
            tablero = partida.getTablero();
            jugador = partida.getJugador();
            vista.mostrarMensaje("Partida cargada correctamente.");
            jugar();
        } catch (IOException | ClassNotFoundException e) {
            vista.mostrarError("No se pudo cargar la partida: " + e.getMessage());
        }
    }

    // ---------------------- CICLO DE JUEGO ----------------------

    private void jugar() {
        vista.mostrarInstrucciones();
        boolean continuar = true;

        while (continuar && !tablero.esDerrota() && !tablero.esVictoria()) {
            vista.mostrarTablero(tablero, jugador, false);
            String entrada = vista.pedirComando();

            try {
                continuar = procesarComando(entrada);
            } catch (CoordenadaInvalidaExcepcion e) {
                vista.mostrarError(e.getMessage());
            } catch (CasillaYaDescubiertaExcepcion e) {
                vista.mostrarError(e.getMessage());
            } catch (ArrayIndexOutOfBoundsException e) {
                // por si el modelo detecta coordenadas fuera de rango
                vista.mostrarError("Coordenadas fuera del tablero.");
            }
        }

        mostrarResultadoFinal();
    }

    private void mostrarResultadoFinal() {
        if (tablero.esDerrota()) {
            vista.mostrarTablero(tablero, jugador, true);
            vista.mostrarMensaje("\nBOOM! Pisaste una mina, " + jugador.getNombre() + ". Perdiste.");
        } else if (tablero.esVictoria()) {
            jugador.setGanador(true);
            vista.mostrarTablero(tablero, jugador, true);
            vista.mostrarMensaje("\nFelicidades " + jugador.getNombre() + "! Ganaste en "
                    + jugador.getMovimientos() + " movimientos.");
        }
    }

    /**
     * Interpreta el texto que escribio el usuario.
     * Devuelve false si el usuario quiere salir de la partida.
     */
    private boolean procesarComando(String entrada)
            throws CoordenadaInvalidaExcepcion, CasillaYaDescubiertaExcepcion {

        if (entrada.isEmpty()) {
            throw new CoordenadaInvalidaExcepcion("No escribiste nada. Ejemplo: D A5");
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
                throw new CoordenadaInvalidaExcepcion("Formato correcto: D A5 o M B7.");
            }
            int[] pos = convertirCoordenada(partes[1]);
            if (comando.equals("D")) {
                descubrir(pos[0], pos[1]);
            } else {
                marcar(pos[0], pos[1]);
            }
            return true;
        }

        // si solo escribio una coordenada (ej. A5) se toma como descubrir
        if (partes.length == 1) {
            int[] pos = convertirCoordenada(partes[0]);
            descubrir(pos[0], pos[1]);
            return true;
        }

        throw new CoordenadaInvalidaExcepcion("Comando desconocido: " + partes[0]);
    }

    private void descubrir(int fila, int columna) throws CasillaYaDescubiertaExcepcion {
        Casilla casilla = tablero.getCasilla(fila, columna);
        boolean estabaMarcada = casilla.isMarcada();

        tablero.descubrirCasilla(fila, columna);

        // el tablero quita la marca al descubrir, entonces actualizamos el contador del jugador
        if (estabaMarcada) {
            jugador.registrarMarca(false);
        }
        jugador.incrementarMovimientos();
    }

    private void marcar(int fila, int columna) throws CasillaYaDescubiertaExcepcion {
        Casilla casilla = tablero.getCasilla(fila, columna);
        boolean estabaMarcada = casilla.isMarcada();

        tablero.marcarPosibleMina(fila, columna);

        jugador.registrarMarca(!estabaMarcada); // si estaba marcada ahora se desmarca y viceversa
        jugador.incrementarMovimientos();
    }

    private void guardarPartida() {
        try {
            gestorArchivos.guardarPartida(new Partida(tablero, jugador));
            vista.mostrarMensaje("Partida guardada correctamente.");
        } catch (IOException e) {
            vista.mostrarError("No se pudo guardar la partida: " + e.getMessage());
        }
    }

    /**
     * Convierte un texto como "A5" en {fila, columna} con indices desde 0.
     * La letra es la fila (A-J) y el numero la columna (1-10).
     */
    private int[] convertirCoordenada(String texto) throws CoordenadaInvalidaExcepcion {
        String t = texto.toUpperCase();

        // una letra seguida de 1 o 2 digitos
        if (!t.matches("[A-Z][0-9]{1,2}")) {
            throw new CoordenadaInvalidaExcepcion(
                    "Coordenada invalida: \"" + texto + "\". Usa letra y numero, por ejemplo A5.");
        }

        int fila = t.charAt(0) - 'A';
        int columna = Integer.parseInt(t.substring(1)) - 1;

        if (fila < 0 || fila >= Tablero.FILAS || columna < 0 || columna >= Tablero.COLUMNAS) {
            throw new CoordenadaInvalidaExcepcion(
                    "La coordenada " + t + " esta fuera del tablero (filas A-J, columnas 1-10).");
        }
        return new int[] { fila, columna };
    }
}
