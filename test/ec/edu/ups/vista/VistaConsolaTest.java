
package ec.edu.ups.vista;

import static org.junit.jupiter.api.Assertions.*;

import java.io.StringReader;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

public class VistaConsolaTest {

    @Test
    void leerOpcionMenuAceptaNumeroValido() {

        VistaConsola vista = new VistaConsola(
                new Scanner(new StringReader("2\n"))
        );

        assertEquals(2, vista.leerOpcionMenu());
    }

    @Test
    void leerOpcionMenuRechazaTextoNoNumerico() {

        VistaConsola vista = new VistaConsola(
                new Scanner(new StringReader("hola\n"))
        );

        assertEquals(-1, vista.leerOpcionMenu());
    }

    @Test
    void leerOpcionMenuRechazaEntradaVacia() {

        VistaConsola vista = new VistaConsola(
                new Scanner(new StringReader("\n"))
        );

        assertEquals(-1, vista.leerOpcionMenu());
    }
}
