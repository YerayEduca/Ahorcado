package app;

import controlador.ControladorJuego;
import swing.VentanaPrincipal;

public class Main {
	public static void main(String[] args) {
        VentanaPrincipal ventana = new VentanaPrincipal();
        ControladorJuego controlador = new ControladorJuego(ventana);
    }
}
