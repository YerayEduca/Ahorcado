package modelo;

import enums.EstadoJuego;
import enums.TurnoJugador;
import excepciones.LetraRepetidaExcepcion;
import interfaces.IJugable;

public class Juego implements IJugable{
	
	//atributos > caracteristicas que definen a un objeto
	private Jugador jugador1;
	private Jugador jugador2;
	private Palabra palabra;
	private Ahorcado ahorcado;
	private Diccionario<String> diccionario;
	private ValidadorPalabra validador;
	private EstadoJuego estadoJuego;
	private TurnoJugador turnoActual;
	
	//constructor > metodo que se ejecuta cuando se crea un objeto
	public Juego(String nombreJugador1, String nombreJugador2) {
		this.jugador1 = new Jugador(nombreJugador1);
		this.jugador2 = new Jugador(nombreJugador2);
		this.ahorcado = new Ahorcado();
		this.diccionario = new Diccionario<>();
		this.validador = new ValidadorPalabra(diccionario);
		this.estadoJuego = EstadoJuego.JUGANDO;
		this.turnoActual = TurnoJugador.JUGADOR_1;
	}
	
	//metodos de IJugable
	@Override
	public void iniciar() {
		this.estadoJuego = EstadoJuego.JUGANDO;
		this.ahorcado = new Ahorcado();
	}
	
	@Override
	public void pausar() {
		this.estadoJuego = EstadoJuego.PAUSADA;
	}
	
	@Override
	public void finalizar() {
		this.estadoJuego = EstadoJuego.PERDIDA;
	}
	
	//metodos propios
	public void setPalabra(String palabraSecreta) {
		this.palabra = new Palabra(palabraSecreta);
	}
	
	public boolean introducirLetra(char letra) throws LetraRepetidaExcepcion {
	    Jugador jugadorActual = (turnoActual == TurnoJugador.JUGADOR_1) ? jugador1 : jugador2;
	    
	    if (jugadorActual.getLetrasUsadas().contains(String.valueOf(letra))) {
	        throw new LetraRepetidaExcepcion("La letra " + letra + " ya fue usada.");
	    }
	    jugadorActual.getLetrasUsadas().add(String.valueOf(letra));
	    if (palabra.contieneLetra(letra)) {
	        palabra.agregarLetraAdivinada(letra);
	        return true;
	    } else {
	        ahorcado.agregarFallo();
	        return false;
	    }
	}
	
	public boolean hayGanador() {
		return palabra.estaCompleta();
	}
	
	public boolean hayPerdedor() {
		return ahorcado.estaCompleto();
	}
	
	public void cambiarTurno() {
		if(turnoActual == TurnoJugador.JUGADOR_1) {
			turnoActual = TurnoJugador.JUGADOR_2;
		} else {
			turnoActual = TurnoJugador.JUGADOR_1;
		}
		ahorcado = new Ahorcado();
		jugador1.reiniciarLetras();
	    jugador2.reiniciarLetras();
	}
	
	//getters
	public Jugador getJugador1() {
		return jugador1;
	}
	
	public Jugador getJugador2() {
		return jugador2;
	}
	
	public Palabra getPalabra() {
		return palabra;
	}
	
	public Ahorcado getAhorcado() {
		return ahorcado;
	}
	
	public Diccionario<String> getDiccionario(){
		return diccionario;
	}
	
	public ValidadorPalabra getValidador() {
		return validador;
	}
	public EstadoJuego getEstadoJuego() {
		return estadoJuego;
	}
	
	public TurnoJugador getTurnoActual() {
		return turnoActual;
	}

	public void setTurnoActual(TurnoJugador turno) {
		// TODO Auto-generated method stub
		this.turnoActual = turno;
	}
	
	
}