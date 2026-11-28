package ec.edu.ups.persistencia;

import ec.edu.ups.modelo.Partida;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Se encarga de guardar y recuperar la partida en un archivo.
 * Usa serializacion (ObjectOutputStream / ObjectInputStream).
 */
public class GestorArchivos {

    // el archivo se crea en la carpeta raiz del proyecto de Eclipse
    private static final String RUTA_ARCHIVO = "partida_buscaminas.dat";

    /**
     * Guarda la partida (tablero + jugador) en el archivo.
     */
    public void guardarPartida(Partida partida) throws IOException {
        // try-with-resources para que el archivo se cierre solo
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(RUTA_ARCHIVO))) {
            salida.writeObject(partida);
        }
    }

    /**
     * Recupera la partida guardada anteriormente.
     */
    public Partida cargarPartida() throws IOException, ClassNotFoundException {
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(RUTA_ARCHIVO))) {
            return (Partida) entrada.readObject();
        }
    }

    /**
     * Revisa si ya existe un archivo de partida guardada.
     */
    public boolean existePartidaGuardada() {
        return new File(RUTA_ARCHIVO).exists();
    }
}
