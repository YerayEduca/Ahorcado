package modelo;
//T > sirve para decirle a java que esta clase puede trabajar con cualquier tipo de dato

//importamos la clase ArrayList
import java.util.ArrayList;

//clase > es el molde para despues crear objetos
public class Diccionario<T> {
	
	//atributos > caracteristicas que definen a un objeto
	private ArrayList <T> palabrasJugador1;
	private ArrayList <T> palabrasJugador2;
	
	//constructor > metodo que se ejecuta en el momento que se crea un objeto
	public Diccionario() {
		this.palabrasJugador1 = new ArrayList<>();
		this.palabrasJugador2 = new ArrayList<>();
	}
	
	//getters > permite leer el valor de un atributo
	public ArrayList<T> getPalabrasJugador1(){
		return palabrasJugador1;
	}
	
	public ArrayList<T> getPalabrasJugador2(){
		return palabrasJugador2;
	}
	
	//metodos > acciones que puede realizar el jugador durante el juego 
	public void agregarPalabraJugador1(T palabra) {
		palabrasJugador1.add(palabra);
	}
	
	public void agregarPalabraJugador2(T palabra) {
		palabrasJugador2.add(palabra);
	}
	
	public boolean yaUsadaJugador1(T palabra) {
		return palabrasJugador1.contains(palabra);
	}
	
	public boolean yaUsadaJugador2(T palabra) {
		return palabrasJugador2.contains(palabra);
	}
	
	public void reiniciar() {
		this.palabrasJugador1 = new ArrayList<>();
		this.palabrasJugador2 = new ArrayList<>();
	}
}
