package swing;

import javax.swing.*;
import java.awt.*;

public class PanelJuego extends JPanel{
	
	//atributos
	private JLabel labelAhorcado;
	private JLabel labelPalabra;
	private JLabel labelFallos;
	private JLabel labelLetrasUsadas;
	private JTextField campoLetra;
	private JButton btnIntroducirLetra;
	private JButton btnGuardarSalir;
	
	//constructor
	public PanelJuego() {
		configurarPanel();
	}
	
	private void configurarPanel() {
		setLayout(new BorderLayout());
		
		//ahorcado (izquierda)
		labelAhorcado = new JLabel();
		labelAhorcado.setVerticalAlignment(SwingConstants.TOP);
		add(labelAhorcado, BorderLayout.WEST);
		
		//centro
		JPanel panelCentro = new JPanel(new GridLayout(6, 1, 5, 5));
		
		labelPalabra = new JLabel("", SwingConstants.CENTER);
		labelFallos = new JLabel("Fallos: 0/6", SwingConstants.CENTER);
		labelLetrasUsadas = new JLabel("Letras Usadas: ", SwingConstants.CENTER);
		campoLetra = new JTextField();
		campoLetra.setHorizontalAlignment(JTextField.CENTER);
		btnIntroducirLetra = new JButton("Introducir letra");
		btnGuardarSalir = new JButton("Guardar y salir");
		
		panelCentro.add(labelPalabra);
		panelCentro.add(labelFallos);
		panelCentro.add(labelLetrasUsadas);
		panelCentro.add(campoLetra);
		panelCentro.add(btnIntroducirLetra);
		panelCentro.add(btnGuardarSalir);
		
		add(panelCentro, BorderLayout.CENTER);
	}
	
	//metodos para actualizar la pantalla
	public void actualizarAhorcado(String dibujo) {
		labelAhorcado.setText("<html><pre>" + dibujo + "</pre></html>");
	}
	
	public void actualizarPalabra(String palabraOculta) {
		labelPalabra.setText(palabraOculta);
	}
	
	public void actualizarFallos(int fallos) {
		labelFallos.setText("Fallos: " + fallos + "/6");
	}
	
	public void actualizarLetrasUsadas(String letras) {
		labelLetrasUsadas.setText("Letras usadas: " + letras);
	}
	
	public void limpiarCampo() {
		campoLetra.setText("");
	}
	
	//getters
	public JButton getBtnIntroducirLetra() {
		return btnIntroducirLetra;
	}
	
	public JButton getBtnGuardarSalir() {
		return btnGuardarSalir;
	}
	
	public String getLetra() {
		return campoLetra.getText();
	}
}