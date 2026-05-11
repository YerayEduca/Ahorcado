package swing;

// con * importamos todo lo que hay en el paquete
import javax.swing.*;
import java.awt.*;

public class PanelMenu extends JPanel {
	
	//atributos
	private JLabel titulo;
	private JButton btnNuevaPartida;
	private JButton btnCargarPartida;
	
	//constructor
	public PanelMenu() {
		configurarPanel();
	}
	
	private void configurarPanel() {
	    // 1. IMPORTANTE: Desactivamos el gestor de diseño
	    setLayout(null);
	    
	    // 2. Configurar el Título
	    titulo = new JLabel("El Ahorcado V2", SwingConstants.CENTER);
	    // setBounds(x, y, ancho, alto)
	    // x=0, y=20, ancho=400 (todo el ancho), alto=50
	    titulo.setBounds(10, 0, 400, 50);
	    titulo.setFont(new Font("Arial", Font.BOLD, 30));
	    add(titulo);
	    
	    // 3. Configurar Botón Nueva Partida
	    btnNuevaPartida = new JButton("Nueva Partida");
	    // x=100 (centrado), y=120, ancho=200, alto=40
	    btnNuevaPartida.setBounds(100, 120, 200, 40);
	    add(btnNuevaPartida);
	    
	    // 4. Configurar Botón Cargar Partida
	    btnCargarPartida = new JButton("Cargar Partida");
	    // x=100, y=180 (60px debajo del anterior), ancho=200, alto=40
	    btnCargarPartida.setBounds(100, 180, 200, 40);
	    add(btnCargarPartida);
	}
	
	//getters
	public JButton getBtnNuevaPartida() {
		return btnNuevaPartida;
	}
	
	public JButton getBtnCargarPartida() {
		return btnCargarPartida;
	}
}
