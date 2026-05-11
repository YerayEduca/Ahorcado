package swing;

import javax.swing.*;
import java.awt.*;

public class PanelCambioTurno extends JPanel{
	
	//atributos
	private JLabel labelMensaje;
	private JLabel labelResultado;
	private JButton btnContinuar;
	
	//constructor
	public PanelCambioTurno() {
		configurarPanel();
	}
	
	 private void configurarPanel() {
	        // 1. Desactivamos el gestor de diseño
	        setLayout(null);
	        
	        // Título o resultado (donde va el mensaje de "¡Has ganado!" o "Has perdido")
	        labelResultado = new JLabel("", SwingConstants.CENTER);
	        labelResultado.setBounds(0, 100, 400, 30);
	        add(labelResultado);
	        
	        // Mensaje de instrucción ("Pasa el dispositivo al Jugador 2")
	        labelMensaje = new JLabel("", SwingConstants.CENTER);
	        labelMensaje.setBounds(0, 150, 400, 30);
	        add(labelMensaje);
	        
	        // Botón continuar
	        btnContinuar = new JButton("Continuar");
	        btnContinuar.setBounds(125, 220, 150, 40);
	        add(btnContinuar);
	    }
													
	//metodos 
	public void setMensaje(String mensaje) {
		labelMensaje.setText(mensaje);
	}
	
	public void setResultado(String resultado) {
		labelResultado.setText(resultado);
	}
	
	//getters
	public JButton getBtnContinuar() {
		return btnContinuar;
	}
}

