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
		//1. desactivamos el gestor de diseño
		setLayout(null);
		
		//parte del dibujo
		labelAhorcado = new JLabel();
		//lo situamos a la izquierda, centrado verticalmente 
		// posicionX(horizontal)=20, posicionY(vertical)=50, ancho=200, alto=250
		labelAhorcado.setBounds(300, -15, 200, 200);
		add(labelAhorcado);
		
		// --- PARTE DERECHA: LÓGICA Y BOTONES ---
	    // Usaremos una X común para alinear todo a la derecha (p.ej. x=250)
		/*int columnaX = 250;
		int anchoComponente = 300;*/
		
		// 2. Palabra Secreta (Grande)
		labelPalabra = new JLabel("", SwingConstants.LEFT);
		// posicionX(horizontal)=20, posicionY(vertical)=50, ancho=200, alto=250
		labelPalabra.setBounds(10, 10, 200, 40);
		add(labelPalabra);
		
		// 3. Letras Usadas
		labelLetrasUsadas = new JLabel("Letras Usadas: ", SwingConstants.LEFT);
		// posicionX(horizontal)=20, posicionY(vertical)=50, ancho=200, alto=250
		labelLetrasUsadas.setBounds(10, 40, 200, 40);
		add(labelLetrasUsadas);
		
		// 4. Fallos
		labelFallos = new JLabel("Fallos: 0/6", SwingConstants.LEFT);
		// posicionX(horizontal)=20, posicionY(vertical)=50, ancho=200, alto=250
		labelFallos.setBounds(10, 60, 80, 40);
		add(labelFallos);
		
		
		// 5. Campo para escribir letra (Más pequeño y centrado)
		campoLetra = new JTextField();
		campoLetra.setHorizontalAlignment(JTextField.CENTER);
		//Lo centramos respecto a la columna derecha
		// posicionX(horizontal)=20, posicionY(vertical)=50, ancho=200, alto=250
		campoLetra.setBounds(100, 160, 200, 40);
		add(campoLetra);
		
		// 6. Botón Introducir
		btnIntroducirLetra = new JButton("Introducir Letra");
		// posicionX(horizontal)=20, posicionY(vertical)=50, ancho=200, alto=250
		btnIntroducirLetra.setBounds(100, 200, 200, 40);
		add(btnIntroducirLetra);
		
		// 7. Botón Guardar
		btnGuardarSalir = new JButton("Guardar y salir");
		// posicionX(horizontal)=20, posicionY(vertical)=50, ancho=200, alto=250
		btnGuardarSalir.setBounds(100, 240, 200, 40);
		add(btnGuardarSalir);
		
	}
	/* codigo antiguo vamos a probar el constructor de arriba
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
	*/
	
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