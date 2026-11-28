package ec.edu.ups.modelo;

/**
 * Excepción personalizada que se lanza cuando el jugador intenta descubrir
 * una casilla que ya fue revelada previamente.
 */
public class CasillaYaDescubiertaExcepcion extends Exception {
    private static final long serialVersionUID = 1L;

    public CasillaYaDescubiertaExcepcion(String mensaje) {
        super(mensaje);
    }
}
