package controlador;

import javax.swing.JOptionPane;
import modelo.*;
import swing.*;
import enums.*;
import excepciones.*;

public class ControladorJuego {

    // ATRIBUTOS
    private Juego juego;
    private VentanaPrincipal ventana;

    // CONSTRUCTOR
    public ControladorJuego(VentanaPrincipal ventana) {
        this.ventana = ventana;
        configurarEventos();
    }

    private void configurarEventos() {
        ventana.getPanelMenu().getBtnNuevaPartida().addActionListener(e -> nuevaPartida());
        ventana.getPanelMenu().getBtnCargarPartida().addActionListener(e -> cargarPartida());
        ventana.getPanelEscribirPalabra().getBtnConfirmar().addActionListener(e -> confirmarPalabra());
        ventana.getPanelJuego().getBtnIntroducirLetra().addActionListener(e -> introducirLetra());
        ventana.getPanelJuego().getBtnGuardarSalir().addActionListener(e -> guardarYSalir());
        ventana.getPanelCambioTurno().getBtnContinuar().addActionListener(e -> iniciarTurnoJugador2());
        ventana.getPanelResultado().getBtnSiguienteRonda().addActionListener(e -> siguienteRonda());
        ventana.getPanelResultado().getBtnMenuPrincipal().addActionListener(e -> volverAlMenu());
    }

    private void nuevaPartida() {
        String nombreJ1 = JOptionPane.showInputDialog(ventana, "Nombre del Jugador 1:");
        String nombreJ2 = JOptionPane.showInputDialog(ventana, "Nombre del Jugador 2:");
        if (nombreJ1 != null && nombreJ2 != null) {
            juego = new Juego(nombreJ1, nombreJ2);
            juego.iniciar();
            ventana.getPanelEscribirPalabra().setTitulo("Jugador 2 escribe la palabra");
            ventana.mostrarPanel("ESCRIBIR_PALABRA");
        }
    }

    private void cargarPartida() {
        JOptionPane.showMessageDialog(ventana, "Próximamente: cargar partida.");
    }

    private void confirmarPalabra() {
        String palabra = ventana.getPanelEscribirPalabra().getPalabra();
        if (palabra == null || palabra.isEmpty()) {
            JOptionPane.showMessageDialog(ventana, "Por favor escribe una palabra.");
            return;
        }
        try {
            if (juego.getTurnoActual() == TurnoJugador.JUGADOR_1) {
                juego.getValidador().validarPalabraJugador2(palabra);
                juego.getDiccionario().agregarPalabraJugador2(palabra);
            } else {
                juego.getValidador().validarPalabraJugador1(palabra);
                juego.getDiccionario().agregarPalabraJugador1(palabra);
            }
            juego.setPalabra(palabra);
            ventana.getPanelEscribirPalabra().limpiar();
            actualizarPanelJuego();
            ventana.mostrarPanel("JUEGO");
        } catch (PalabraInvalidaExcepcion e) {
            JOptionPane.showMessageDialog(ventana, e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(ventana, "Error: " + e.getClass().getName() + " - " + e.getMessage());
        }
    }

    private void introducirLetra() {
        String texto = ventana.getPanelJuego().getLetra().trim().toLowerCase();
        if (texto.isEmpty() || texto.length() > 1) {
            JOptionPane.showMessageDialog(ventana, "Introduce solo una letra.");
            return;
        }
        if (!texto.matches("[a-záéíóúüñ]")) {
            JOptionPane.showMessageDialog(ventana, "Solo se permiten letras.");
            return;
        }
        char letra = texto.charAt(0);
        try {
            boolean acierto = juego.introducirLetra(letra);
            if (acierto) {
                JOptionPane.showMessageDialog(ventana, "¡Letra correcta!");
            } else {
                JOptionPane.showMessageDialog(ventana, "Letra incorrecta.");
            }
            actualizarPanelJuego();
            ventana.getPanelJuego().limpiarCampo();
            comprobarFinPartida();
        } catch (LetraRepetidaExcepcion e) {
            JOptionPane.showMessageDialog(ventana, e.getMessage());
        }
    }

    private void comprobarFinPartida() {
        if (juego.hayGanador()) {
            juego.getJugador1().ganarPartida(10);
            mostrarCambioTurno("¡Has ganado!");
        } else if (juego.hayPerdedor()) {
            juego.getJugador1().perderPartida();
            mostrarCambioTurno("Has perdido. La palabra era: " + juego.getPalabra().getPalabraSecreta());
        }
    }

    private void mostrarCambioTurno(String resultado) {
        ventana.getPanelCambioTurno().setResultado(resultado);
        ventana.getPanelCambioTurno().setMensaje("Pasa el dispositivo al Jugador 2");
        ventana.mostrarPanel("CAMBIO_TURNO");
    }

    private void iniciarTurnoJugador2() {
        juego.cambiarTurno();
        ventana.getPanelEscribirPalabra().setTitulo("Jugador 1 escribe la palabra");
        ventana.mostrarPanel("ESCRIBIR_PALABRA");
    }

    private void actualizarPanelJuego() {
        ventana.getPanelJuego().actualizarAhorcado(juego.getAhorcado().dibujar());
        ventana.getPanelJuego().actualizarPalabra(juego.getPalabra().getPalabraOculta());
        ventana.getPanelJuego().actualizarFallos(juego.getAhorcado().getFallos());
        ventana.getPanelJuego().actualizarLetrasUsadas(juego.getJugador1().getLetrasUsadas().toString());
    }

    private void guardarYSalir() {
        JOptionPane.showMessageDialog(ventana, "Próximamente: guardar partida.");
        ventana.mostrarPanel("MENU");
    }

    private void siguienteRonda() {
        juego.iniciar();
        ventana.getPanelEscribirPalabra().setTitulo("Jugador 2 escribe la palabra");
        ventana.mostrarPanel("ESCRIBIR_PALABRA");
    }

    private void volverAlMenu() {
        ventana.mostrarPanel("MENU");
    }

}