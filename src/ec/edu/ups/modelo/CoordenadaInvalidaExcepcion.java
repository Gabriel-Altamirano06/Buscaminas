package ec.edu.ups.modelo;


// Excepcion personalizada que se lanza cuando el jugador escribe una coordenada o un comando con formato incorrecto.

public class CoordenadaInvalidaExcepcion extends Exception {
    private static final long serialVersionUID = 1L;

    public CoordenadaInvalidaExcepcion(String mensaje) {
        super(mensaje); // el mensaje se manda a la clase padre Exception
    }
}
