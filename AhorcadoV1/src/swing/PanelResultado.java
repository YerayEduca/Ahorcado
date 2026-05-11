package swing;

import javax.swing.*;
import java.awt.*;

public class PanelResultado extends JPanel{
	
	//atributos 
	private JLabel labelTitulo;
	private JLabel labelPalabraCorrecta;
    private JLabel labelPuntuacionJugador1;
    private JLabel labelPuntuacionJugador2;
    private JLabel labelGanador;
    private JButton btnSiguienteRonda;
    private JButton btnMenuPrincipal;
    
    //constructor
    public PanelResultado() {
    	configurarPanel();
    }
    
    private void configurarPanel() {
    	setLayout(new BorderLayout());
    	
    	//titulo
    	labelTitulo = new JLabel("FIN DE LA RONDA", SwingConstants.CENTER);
    	add(labelTitulo, BorderLayout.NORTH);
    	
    	//centro
    	JPanel panelCentro = new JPanel(new GridLayout(4, 1, 10, 10));
    	
    	labelPalabraCorrecta = new JLabel("", SwingConstants.CENTER);
        labelPuntuacionJugador1 = new JLabel("", SwingConstants.CENTER);
        labelPuntuacionJugador2 = new JLabel("", SwingConstants.CENTER);
        labelGanador = new JLabel("", SwingConstants.CENTER);

        panelCentro.add(labelPalabraCorrecta);
        panelCentro.add(labelPuntuacionJugador1);
        panelCentro.add(labelPuntuacionJugador2);
        panelCentro.add(labelGanador);

        add(panelCentro, BorderLayout.CENTER);

        //botones
        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 10, 10));
        btnSiguienteRonda = new JButton("Siguiente Ronda");
        btnMenuPrincipal = new JButton("Menú Principal");

        panelBotones.add(btnSiguienteRonda);
        panelBotones.add(btnMenuPrincipal);

        add(panelBotones, BorderLayout.SOUTH);
    }

    //metodos para actualizar la pantalla
    public void setPalabraCorrecta(String palabra) {
        labelPalabraCorrecta.setText("La palabra era: " + palabra);
    }

    public void setPuntuacionJugador1(String nombre, int puntuacion) {
        labelPuntuacionJugador1.setText(nombre + ": " + puntuacion + " puntos");
    }

    public void setPuntuacionJugador2(String nombre, int puntuacion) {
        labelPuntuacionJugador2.setText(nombre + ": " + puntuacion + " puntos");
    }

    public void setGanador(String nombre) {
        labelGanador.setText("¡" + nombre + " gana la ronda!");
    }

    //getters
    public JButton getBtnSiguienteRonda() {
        return btnSiguienteRonda;
    }

    public JButton getBtnMenuPrincipal() {
        return btnMenuPrincipal;
    }
    
}
