package persistencia;

import modelo.*;
import enums.*;
import java.io.*;
import javax.swing.JOptionPane;

public class GestorFichero {

    private static final String RUTA_FICHERO = "partida_guardada.txt";

    public void guardarPartida(Juego juego) {
        // Usamos el try-with-resources (es más limpio y moderno)
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RUTA_FICHERO))) {
            // 1. Datos de los jugadores
            writer.write(juego.getJugador1().getNombre() + "," + juego.getJugador1().getPuntuacion());
            writer.newLine();
            writer.write(juego.getJugador2().getNombre() + "," + juego.getJugador2().getPuntuacion());
            writer.newLine();

            // 2. Estado del juego
            writer.write(juego.getTurnoActual().name());
            writer.newLine();
            writer.write(juego.getPalabra().getPalabraSecreta());
            writer.newLine();
            writer.write(String.valueOf(juego.getAhorcado().getFallos()));
            writer.newLine();

            // 3. Letras adivinadas (las guardamos todas juntas en una línea)
            StringBuilder letras = new StringBuilder();
            for (Character c : juego.getPalabra().getLetrasAdivinadas()) {
                letras.append(c);
            }
            writer.write(letras.toString());
            writer.newLine();

            JOptionPane.showMessageDialog(null, "Partida guardada con éxito.");

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar: " + e.getMessage());
        }
    }

    public Juego cargarPartida() {
        if (!new File(RUTA_FICHERO).exists()) {
            JOptionPane.showMessageDialog(null, "No hay ninguna partida guardada.");
            return null;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(RUTA_FICHERO))) {
            // Leer Jugador 1
            String[] datosJ1 = reader.readLine().split(",");
            // Leer Jugador 2
            String[] datosJ2 = reader.readLine().split(",");
            
            // Crear el juego con los nombres cargados
            Juego juego = new Juego(datosJ1[0], datosJ2[0]);
            juego.getJugador1().setPuntuacion(Integer.parseInt(datosJ1[1]));
            juego.getJugador2().setPuntuacion(Integer.parseInt(datosJ2[1]));

            // Leer Turno, Palabra y Fallos
            juego.setTurnoActual(TurnoJugador.valueOf(reader.readLine()));
            String palabraSecreta = reader.readLine();
            juego.setPalabra(palabraSecreta); // Esto debería resetear la palabra en el modelo
            
            int fallos = Integer.parseInt(reader.readLine());
            // Restaurar fallos en el objeto Ahorcado
            for (int i = 0; i < fallos; i++) {
                juego.getAhorcado().agregarFallo();
            }

            // Leer letras adivinadas
            String letrasAdivinadas = reader.readLine();
            if (letrasAdivinadas != null) {
                for (char c : letrasAdivinadas.toCharArray()) {
                    juego.getPalabra().agregarLetraAdivinada(c);
                }
            }

            return juego;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar la partida.");
            return null;
        }
    }

	public boolean existePartidaGuardada() {
		// TODO Auto-generated method stub
		File fichero = new File(RUTA_FICHERO); // RUTA_FICHERO debe ser "partida_guardada.txt"
	    return fichero.exists();
	}
}