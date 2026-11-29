
package ec.edu.ups.persistencia;

import ec.edu.ups.modelo.Partida;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;


// Gestiona el guardado y recuperacion de partidas.
// Utiliza serializacion de objetos Java.

public class GestorArchivos {

    private static final String RUTA_ARCHIVO =
            "partida_buscaminas.dat";

    private final String rutaArchivo;


// Constructor utilizado por el juego.
// Mantiene la ruta original de almacenamiento.

    public GestorArchivos() {
        this(RUTA_ARCHIVO);
    }

  
// Constructor que permite especificar una ruta.
// Facilita las pruebas unitarias con archivos temporales.
    public GestorArchivos(String rutaArchivo) {

        if (rutaArchivo == null || rutaArchivo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La ruta del archivo no puede estar vacia.");
        }

        this.rutaArchivo = rutaArchivo;
    }

    
    // Guarda una partida en un archivo mediante serializacion.
     
    public void guardarPartida(Partida partida) throws IOException {

        if (partida == null) {
            throw new IllegalArgumentException(
                    "No se puede guardar una partida nula.");
        }

        File archivo = new File(rutaArchivo);

        // Crear directorios si la ruta los necesita.
        File directorio = archivo.getAbsoluteFile().getParentFile();

        if (directorio != null && !directorio.exists()) {

            if (!directorio.mkdirs()) {
                throw new IOException(
                        "No se pudo crear el directorio de almacenamiento.");
            }
        }

        try (ObjectOutputStream salida =
                new ObjectOutputStream(
                        new FileOutputStream(archivo))) {

            salida.writeObject(partida);
            salida.flush();
        }
    }

    
    // Recupera una partida previamente guardada.
     
    public Partida cargarPartida()
            throws IOException, ClassNotFoundException {

        File archivo = new File(rutaArchivo);

        if (!archivo.isFile()) {
            throw new IOException(
                    "No existe una partida guardada en la ruta indicada.");
        }

        try (ObjectInputStream entrada =
                new ObjectInputStream(
                        new FileInputStream(archivo))) {

            Object objeto = entrada.readObject();

            if (!(objeto instanceof Partida)) {
                throw new IOException(
                        "El archivo no contiene una partida valida.");
            }

            return (Partida) objeto;
        }
    }

    
     // Comprueba si existe un archivo de partida guardada.
    
    public boolean existePartidaGuardada() {

        File archivo = new File(rutaArchivo);

        return archivo.isFile();
    }

    
    // Devuelve la ruta del archivo utilizado.
     
    public String getRutaArchivo() {
        return rutaArchivo;
    }
}
