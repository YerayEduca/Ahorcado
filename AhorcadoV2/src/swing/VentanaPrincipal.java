package swing;

//con * importamos todo lo que hay en el paquete en lugar de importar cosa por cosa
import javax.swing.*;
import java.awt.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame{
	
	//atributos
	private CardLayout cardLayout;
	private JPanel panelContenedor;
	private PanelMenu panelMenu;
	private PanelEscribirPalabra panelEscribirPalabra;
	private PanelJuego panelJuego;
	private PanelCambioTurno panelCambioTurno;
	private PanelResultado panelResultado;
	
	//constantes para identificar cada panel
	public static final String PANEL_MENU = "MENU";
	public static final String PANEL_ESCRIBIR_PALABRA = "ESCRIBIR_PALABRA";
	public static final String PANEL_juego = "JUEGO";
	public static final String PANEL_CAMBIO_TURNO = "CAMBIO_TURNO";
	public static final String PANEL_RESULTADO = "RESULTADO";
	
	//constructor
	public VentanaPrincipal() {
		this.cardLayout = new CardLayout();
		this.panelContenedor = new JPanel(cardLayout);
		this.panelMenu = new PanelMenu();
        this.panelEscribirPalabra = new PanelEscribirPalabra();
        this.panelJuego = new PanelJuego();
        this.panelCambioTurno = new PanelCambioTurno();
        this.panelResultado = new PanelResultado();
        
        panelContenedor.add("MENU", panelMenu);
        panelContenedor.add("ESCRIBIR_PALABRA", panelEscribirPalabra);
        panelContenedor.add("JUEGO", panelJuego);
        panelContenedor.add("CAMBIO_TURNO", panelCambioTurno);
        panelContenedor.add("RESULTADO", panelResultado);
        
        cardLayout.show(panelContenedor, "MENU");
		configurarVentana();
	}
	
	private void configurarVentana() {
		setTitle("El Ahorcado V2");
		setSize(400, 400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false);
		add(panelContenedor);
		setVisible(true);
	}
	
	public void mostrarPanel(String nombrePanel) {
	    cardLayout.show(panelContenedor, nombrePanel);
	}
	
	public JPanel getPanelContenedor() {
		return panelContenedor;
	}
	
	//getters
	public PanelMenu getPanelMenu() {
        return panelMenu;
    }

    public PanelEscribirPalabra getPanelEscribirPalabra() {
        return panelEscribirPalabra;
    }

    public PanelJuego getPanelJuego() {
        return panelJuego;
    }

    public PanelCambioTurno getPanelCambioTurno() {
        return panelCambioTurno;
    }

    public PanelResultado getPanelResultado() {
        return panelResultado;
    }
}
