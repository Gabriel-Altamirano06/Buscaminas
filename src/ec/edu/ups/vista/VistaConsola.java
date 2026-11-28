package ec.edu.ups.vista;

import ec.edu.ups.modelo.Casilla;
import ec.edu.ups.modelo.Jugador;
import ec.edu.ups.modelo.Tablero;

import java.util.Scanner;

/**
 * VISTA del patron MVC: solo muestra informacion y lee lo que escribe el usuario.
 * No tiene logica del juego, eso lo hace el controlador y el modelo.
 */
public class VistaConsola {

    private final Scanner scanner = new Scanner(System.in);

    public void mostrarMenuPrincipal() {
        System.out.println("\n=====================");
        System.out.println("     BUSCAMINAS");
        System.out.println("=====================");
        System.out.println("1. Nueva partida");
        System.out.println("2. Cargar partida");
        System.out.println("3. Salir");
        System.out.print("Elige una opcion: ");
    }

    /**
     * Lee la opcion del menu. Devuelve -1 si el usuario no escribio un numero.
     */
    public int leerOpcionMenu() {
        String linea = scanner.nextLine().trim();
        try {
            return Integer.parseInt(linea);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String pedirNombre() {
        System.out.print("Escribe tu nombre: ");
        return scanner.nextLine().trim();
    }

    public void mostrarInstrucciones() {
        System.out.println("\nComandos disponibles:");
        System.out.println("  D A5  -> descubrir la casilla A5 (tambien puedes escribir solo A5)");
        System.out.println("  M B7  -> marcar o desmarcar la casilla B7 con P");
        System.out.println("  G     -> guardar la partida");
        System.out.println("  S     -> salir al menu principal");
        System.out.println("La letra es la fila (A-J) y el numero la columna (1-10).");
    }

    public String pedirComando() {
        System.out.print("\nComando > ");
        return scanner.nextLine().trim();
    }

    /**
     * Dibuja el tablero. Si revelarTodo es true muestra tambien las minas.
     */
    public void mostrarTablero(Tablero tablero, Jugador jugador, boolean revelarTodo) {
        System.out.println("\nJugador: " + jugador.getNombre()
                + " | Movimientos: " + jugador.getMovimientos()
                + " | Marcadas: " + jugador.getCasillasMarcadas()
                + "/" + Tablero.TOTAL_MINAS);
        System.out.println();

        // encabezado con los numeros de columna
        System.out.print("     ");
        for (int c = 1; c <= Tablero.COLUMNAS; c++) {
            System.out.printf("%-3d", c);
        }
        System.out.println();

        // cada fila lleva su letra (A, B, C...)
        for (int f = 0; f < Tablero.FILAS; f++) {
            System.out.print("  " + (char) ('A' + f) + "  ");
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                Casilla casilla = tablero.getCasilla(f, c);
                System.out.printf("%-3s", casilla.obtenerRepresentacionConsola(revelarTodo));
            }
            System.out.println();
        }
        System.out.println("\n(- cubierta, P marcada, V vacia, 1-8 minas cerca, X mina)");
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarError(String mensaje) {
        System.out.println("[ERROR] " + mensaje);
    }
}
