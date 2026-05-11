package modelo;

//importamos la clase ArrayList
import java.util.ArrayList;

//clase > es el molde para despues crear objetos
public class Jugador {
	
	system.out.println("Hola MUndo");
	//atributos > caracteristicas que definen a un objeto
	private String nombre;
	private int puntuacion;
	private int victorias; 
	private int derrotas; 
	private ArrayList<String> letrasUsadas;
	//constructor > es un metodo que se ejecuta automaticamente en el momento en que creamos un objeto
	public Jugador(String nombre) {
		this.nombre = nombre;
		this.puntuacion = 0;
		this.victorias = 0;
		this.derrotas = 0;
		this.letrasUsadas = new ArrayList<>();
	}
	
	//getters > permite leer el valor de un atributo
	public String getNombre() {
		return nombre;
	}
	
	public int getPuntuacion() {
		return puntuacion;
	}
	
	public int getVictorias() {
		return victorias;
	}
	
	public int getDerrotas() {
		return derrotas;
	}
	
	public ArrayList<String> getLetrasUsadas(){
		return letrasUsadas;
	}
	//setters > permite modificar el valor de un atributo
	public void setPuntuacion(int puntuacion) {
		this.puntuacion = puntuacion;
	}
	
	public void setVictorias(int victorias) {
		this.victorias = victorias;
	}
	
	public void setDerrotas(int derrotas) {
		this.derrotas = derrotas;
	}
	
	//metodos > son acciones que puede realizar el jugador durante el juego
	public void ganarPartida(int puntos) {
		this.victorias++;
		this.puntuacion += puntos;
	}
	
	public void perderPartida() {
		this.derrotas++;
	}
	
	public void reiniciarLetras() {
		this.letrasUsadas = new ArrayList<>();
	}
	
}
