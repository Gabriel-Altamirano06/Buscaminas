# Buscaminas en Java

## Descripción del proyecto

Buscaminas es una aplicación desarrollada en Java que permite jugar al clásico juego de búsqueda de minas desde la consola. El objetivo es descubrir todas las casillas que no contienen minas.

El proyecto utiliza Programación Orientada a Objetos y el patrón Modelo-Vista-Controlador (MVC).

## Características principales

- Tablero de 10 filas X 10 columnas.
- Distribución aleatoria de 10 minas.
- Cálculo de minas adyacentes, incluyendo diagonales.
- Descubrimiento de casillas y expansión automática de espacios vacíos.
- Marcado y desmarcado de posibles minas.
- Control de movimientos del jugador.
- Detección de victoria y derrota.
- Guardado y recuperación de partidas.
- Manejo de excepciones para controlar entradas y acciones inválidas.

## Estructura del proyecto

El proyecto utiliza una organización por paquetes basada en el patrón Modelo-Vista-Controlador (MVC).

- **ec.edu.ups:** contiene la clase principal Juego.java.
- **controlador:** contiene ControladorJuego.java y las clases AccionJuego, AccionDescubrir y AccionMarcar, que implementan la herencia y el polimorfismo.
- **modelo:** contiene Casilla, Tablero, GeneradoMinas, Jugador y Partida, además de las excepciones personalizadas.
- **vista:** contiene VistaConsola.java, encargada de la interacción con el usuario.
- **persistencia:** contiene GestorArchivos.java, encargado de guardar y recuperar las partidas.

Las pruebas unitarias están organizadas en los siguientes archivos:

- test/ec/edu/ups/modelo/TableroTest.java
- test/ec/edu/ups/modelo/JugadorTest.java
- test/ec/edu/ups/controlador/AccionJuegoTest.java
- test/ec/edu/ups/persistencia/GestorArchivosTest.java
- test/ec/edu/ups/vista/VistaConsolaTest.java

## Requisitos

- Java JDK compatible con la configuración JavaSE-25 del proyecto.
- Eclipse.
- JUnit 5 para ejecutar las pruebas unitarias.

## Ejecución del programa

1. Abrir el proyecto en Eclipse.
2. Ubicar la clase `Juego.java` dentro del paquete `ec.edu.ups`.
3. Hacer clic derecho sobre el archivo.
4. Seleccionar **Run As y despues Java Application**.
5. Utilizar el menú principal para iniciar una partida.
## Comandos del juego

| Comando | Función |
|---|---|
| `D A5` | Descubrir la casilla A5. |
| `A5` | Descubrir directamente la casilla A5. |
| `M B7` | Marcar o desmarcar la casilla B7. |
| `G` | Guardar la partida actual. |
| `S` | Regresar al menú principal. |

Las filas se identifican con letras de la A a la J y las columnas con números del 1 al 10.

## Guardado de partidas

El programa utiliza serialización de objetos Java para conservar el estado del tablero y la información del jugador. Los datos se almacenan en el archivo `partida_buscaminas.dat`.

## Pruebas unitarias

El proyecto utiliza JUnit 5 para verificar el funcionamiento de sus componentes.

Se incorporaron pruebas para:

- **TableroTest:** comprueba la creación del tablero, las minas, el descubrimiento de casillas, las marcas y las condiciones de victoria y derrota.
- **JugadorTest:** verifica la inicialización del jugador, sus movimientos, el registro de marcas, sus getters y setters y su estado de ganador.
- **AccionJuegoTest:** comprueba las acciones de descubrir y marcar mediante herencia y polimorfismo.
- **GestorArchivosTest:** verifica el guardado, la recuperación y el manejo de archivos inválidos.
- **VistaConsolaTest:** comprueba la validación de las entradas del menú.

El conjunto de pruebas contiene 27 casos ejecutados satisfactoriamente en Eclipse.