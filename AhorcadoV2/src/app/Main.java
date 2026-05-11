package app;

import controlador.ControladorJuego;
import swing.VentanaPrincipal;

public class Main {
	public static void main(String[] args) {
		// 1. Creamos la ventana
        VentanaPrincipal ventana = new VentanaPrincipal();
        
        // 2. La hacemos visible primero
        ventana.setVisible(true);
        
        // 3. Ahora creamos el controlador (que lanzará el mensaje de carga)
        ControladorJuego controlador = new ControladorJuego(ventana);
    }
}