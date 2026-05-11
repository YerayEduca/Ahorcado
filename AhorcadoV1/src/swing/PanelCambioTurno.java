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
		setLayout(new BorderLayout());
		
		//centro
		JPanel panelCentro = new JPanel(new GridLayout(3, 1, 10, 10));
		
		labelResultado = new JLabel("", SwingConstants.CENTER);
		labelMensaje = new JLabel("", SwingConstants.CENTER);
		btnContinuar = new JButton("Continuar");
		
		panelCentro.add(labelResultado);
		panelCentro.add(labelMensaje);
		panelCentro.add(btnContinuar);
		
		add(panelCentro, BorderLayout.CENTER);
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
