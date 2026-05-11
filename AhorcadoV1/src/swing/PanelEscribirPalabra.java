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
	
	private void configurarPanel() {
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
	}
	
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





























