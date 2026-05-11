package controlador;

import javax.swing.JOptionPane;
import modelo.*;
import swing.*;
import enums.*;
import excepciones.*;
import persistencia.GestorFichero;

public class ControladorJuego {

    // ATRIBUTOS
    private Juego juego;
    private VentanaPrincipal ventana;
    private GestorFichero gestorFichero;

    // CONSTRUCTOR
    public ControladorJuego(VentanaPrincipal ventana) {
        this.ventana = ventana;
        this.gestorFichero = new GestorFichero();
        configurarEventos();
        
        // Verificamos si existe el archivo
        if (gestorFichero.existePartidaGuardada()) {
            // Usamos la ventana como padre para que "salte" a la vista
            int respuesta = JOptionPane.showConfirmDialog(ventana, 
                "Se ha encontrado una partida guardada. ¿Deseas cargarla?", 
                "Continuar Partida", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            
            if (respuesta == JOptionPane.YES_OPTION) {
                cargarPartida();
            }
        }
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
    	Juego partidaCargada = gestorFichero.cargarPartida();
        
        if (partidaCargada != null) {
            this.juego = partidaCargada; // Sustituimos el juego actual por el cargado
            
            // Actualizamos la interfaz para que se vea el progreso
            actualizarPanelJuego();
            
            // Decidimos a qué pantalla ir
            // Si ya hay una palabra puesta, vamos directo al panel de juego
            if (juego.getPalabra() != null && !juego.getPalabra().getPalabraSecreta().isEmpty()) {
                ventana.mostrarPanel("JUEGO");
            } else {
                // Si se guardó justo antes de poner la palabra, vamos a escribir palabra
                ventana.mostrarPanel("ESCRIBIR_PALABRA");
            }
            
            JOptionPane.showMessageDialog(ventana, "Partida cargada correctamente.");
        }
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
    	if (juego != null) {
            gestorFichero.guardarPartida(juego);
            ventana.mostrarPanel("MENU");
        } else {
            JOptionPane.showMessageDialog(ventana, "No hay ninguna partida activa para guardar.");
            ventana.mostrarPanel("MENU");
        }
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
