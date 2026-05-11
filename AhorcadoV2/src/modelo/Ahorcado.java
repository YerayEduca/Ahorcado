package modelo;

public class Ahorcado {

	//atributos > caracteristicas que definen a un objeto
	private int fallos;
	private final int MAX_FALLOS = 6;
	
	//constructor > metodo que se ejecuta en el momento que se crea un objeto
	public Ahorcado() {
		this.fallos= 0;	
	}
	
	//getters > permite leer el valor de un atributo
	public int getFallos() {
		return fallos;
	}
	
	public int getMaxFallos() {
		return MAX_FALLOS;
	}
	
	//metodos > son acciones que puede realizar el jugador durante el juego
	public void agregarFallo() {
		this.fallos++;
	}
	
	public boolean estaCompleto() {
		return fallos >= MAX_FALLOS;
	}
	
	public void reiniciar() {
		this.fallos = 0;
	}
	
	public String dibujar() {
		switch (fallos) {
        case 0:
            return
                "  +----+\n" +
                "  |    |\n" +
                "       |\n" +
                "       |\n" +
                "       |\n" +
                "       |\n" +
                "=========";
        case 1:
            return
                "  +----+\n" +
                "  |    |\n" +
                "  O    |\n" +
                "       |\n" +
                "       |\n" +
                "       |\n" +
                "=========";
        case 2:
            return
                "  +----+\n" +
                "  |    |\n" +
                "  O    |\n" +
                "  |    |\n" +
                "       |\n" +
                "       |\n" +
                "=========";
        case 3:
            return
                "  +----+\n" +
                "  |    |\n" +
                "  O    |\n" +
                " /|    |\n" +
                "       |\n" +
                "       |\n" +
                "=========";
        case 4:
            return
                "  +----+\n" +
                "  |    |\n" +
                "  O    |\n" +
                " /|\\  |\n" +
                "       |\n" +
                "       |\n" +
                "=========";
        case 5:
            return
                "  +----+\n" +
                "  |    |\n" +
                "  O    |\n" +
                " /|\\  |\n" +
                " /     |\n" +
                "       |\n" +
                "=========";
        case 6:
            return
                "  +----+\n" +
                "  |    |\n" +
                "  O    |\n" +
                " /|\\  |\n" +
                " / \\  |\n" +
                "       |\n" +
                "=========";
        default:
            return "";
    }
	}
}
