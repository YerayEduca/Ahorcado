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
		setLayout(new BorderLayout());
		
		//titulo
		titulo = new JLabel("EL AHORCADO V1", SwingConstants.CENTER);
		add(titulo, BorderLayout.NORTH);
		
		//botones
		JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
		btnNuevaPartida = new JButton("Nueva Partida");
		btnCargarPartida = new JButton("Cargar Partida");
		panelBotones.add(btnNuevaPartida);
		panelBotones.add(btnCargarPartida);
		add(panelBotones, BorderLayout.CENTER);
	}
	
	//getters
	public JButton getBtnNuevaPartida() {
		return btnNuevaPartida;
	}
	
	public JButton getBtnCargarPartida() {
		return btnCargarPartida;
	}
}
