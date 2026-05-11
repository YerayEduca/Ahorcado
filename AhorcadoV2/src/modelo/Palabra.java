package modelo;

//importamos la clase arraylist
import java.util.ArrayList;
//clase > es el molde para crear objetos
public class Palabra {
	
	//atributos > caracteristicas que definen a un objeto
	private String palabraSecreta;
	private ArrayList<Character> letrasAdivinadas;
	
	//constructor > metodo que se ejecuta en el momento que se crea un objeto
	public Palabra(String palabraSecreta) {
		this.palabraSecreta = palabraSecreta.toLowerCase();
		this.letrasAdivinadas = new ArrayList<>();
	}
	
	//getter > permite leer el valor de un atributo
	public String getPalabraSecreta() {
		return palabraSecreta;
	}
	
	public ArrayList<Character> getLetrasAdivinadas(){
		return letrasAdivinadas;
	}
	
	//metodos > son acciones que puede realizar el jugador durante el juego
	public boolean contieneLetra(char letra) {
		return palabraSecreta.contains(String.valueOf(letra));
	}
	
	public void agregarLetraAdivinada(char letra) {
		if (!letrasAdivinadas.contains(letra)) {
			letrasAdivinadas.add(letra);
		}
	}
	
	public boolean estaCompleta() {
		for(char letra : palabraSecreta.toCharArray()) {
			if(!letrasAdivinadas.contains(letra)) {
				return false;
			}
		}
		return true;
	}
	
	public String getPalabraOculta() {
		StringBuilder resultado = new StringBuilder();
		for (char letra : palabraSecreta.toCharArray()) {
			if(letrasAdivinadas.contains(letra)) {
				resultado.append(letra);
			} else {
				resultado.append(" _ ");
			}
		}
		return resultado.toString();
	}
}








































