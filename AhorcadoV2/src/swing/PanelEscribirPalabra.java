package swing;

// con * importamos todo lo de ese paquete
import javax.swing.*;
import java.awt.*;

public class PanelEscribirPalabra extends JPanel{
	
	//atributos
	private JLabel titulo;
	private JLabel instruccion;
	private JPasswordField campoPalabra;
	private JButton btnConfirmar;
	
	//constructor
	public PanelEscribirPalabra() {
		configurarPanel();
	}
	
	//nuevisimo
	private void configurarPanel() {
	    // 1. Desactivamos el gestor de diseño
	    setLayout(null);
	    
	    // Título
	    titulo = new JLabel("TURNO DEL JUGADOR", SwingConstants.CENTER);
	    titulo.setBounds(0, 50, 400, 30);  // Ancho 400 para que ocupe toda la ventana
	    add(titulo);
	    
	    // Texto instrucción
	    instruccion = new JLabel("Escribe la palabra secreta:", SwingConstants.CENTER);
	    instruccion.setBounds(0, 100, 400, 30);  // Ancho 400, centrado automático
	    add(instruccion);
	    
	    // Campo para escribir palabra
	    campoPalabra = new JPasswordField();
	    campoPalabra.setHorizontalAlignment(JTextField.CENTER);  // Centrar texto dentro del campo
	    campoPalabra.setBounds(75, 150, 250, 40);  // (400-250)/2 = 75 para centrar
	    add(campoPalabra);
	    
	    // Botón confirmar
	    btnConfirmar = new JButton("Confirmar");
	    btnConfirmar.setBounds(125, 220, 150, 40);  // (400-150)/2 = 125 para centrar
	    add(btnConfirmar);
	}
	//NUEVO
	/*private void configurarPanel() {
		//1. desactivamos el gestor de diseño
		setLayout(null);
		//titulo 
		titulo = new JLabel("TURNO DEL JUGADOR", SwingConstants.CENTER);
		// posicionX(horizontal), posicionY(vertical), ancho, alto
		titulo.setBounds(0, 110, 300, 10);
		add(titulo, BorderLayout.NORTH);
		//texto introducir palabra
		instruccion = new JLabel("Escribe la palabra secreta:", SwingConstants.CENTER);
		// posicionX(horizontal), posicionY(vertical), ancho, alto
		instruccion.setBounds(0, 130, 300, 10);
		add(instruccion);
		//campo palabra
		campoPalabra = new JPasswordField(SwingConstants.CENTER);
		// posicionX(horizontal), posicionY(vertical), ancho, alto
		campoPalabra.setBounds(50, 150, 290, 30);
		add(campoPalabra);
		//boton confirmar
		btnConfirmar = new JButton("Confirmar");
		// posicionX(horizontal), posicionY(vertical), ancho, alto
		btnConfirmar.setBounds(115, 200, 150, 30);
		add(btnConfirmar);
	}*/
	
	//VIEJO
	/*private void configurarPanel() {
		setLayout(new BorderLayout());
		//titulo
		titulo = new JLabel("TURNO DEL JUGADOR", SwingConstants.CENTER);
		add(titulo, BorderLayout.NORTH);
		//centro
		JPanel panelCentro = new JPanel(new GridLayout(3, 1, 10, 10));
		instruccion = new JLabel("Escribe la palabra secreta:", SwingConstants.CENTER);
		campoPalabra = new JPasswordField();
		campoPalabra.setHorizontalAlignment(JTextField.CENTER);
		btnConfirmar = new JButton("Confirmar");
		panelCentro.add(instruccion);
		panelCentro.add(campoPalabra);
		panelCentro.add(btnConfirmar);
		add(panelCentro, BorderLayout.CENTER);
	}*/
	
	//getters
	public JButton getBtnConfirmar() {
		return btnConfirmar;
	}
	
	public String getPalabra() {
	    char[] password = campoPalabra.getPassword();
	    if (password == null || password.length == 0) {
	        return "";
	    }
	    return new String(password).trim();
	}
	
	public void setTitulo(String texto) {
		titulo.setText(texto);
	}
	
	public void limpiar() {
		campoPalabra.setText("");
	}
}





























