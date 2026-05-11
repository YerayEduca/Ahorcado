package modelo;

import excepciones.PalabraInvalidaExcepcion;

//clase > es el molde para crear objetos
public class ValidadorPalabra {
	
	//atributo > caracteristicas que deinen a un objeto
	private Diccionario<String> diccionario;
	
	//constructor > metodo que se ejecuta en el momento que se crea un objeto
	public ValidadorPalabra(Diccionario<String> diccionario) {
		this.diccionario = diccionario; 
	}
	
	//metodos > son acciones que puede realizar el jugador durante el juego
	public void validarPalabraJugador1(String palabra) throws PalabraInvalidaExcepcion {
	    if (palabra == null || palabra.isEmpty()) {
	        throw new PalabraInvalidaExcepcion("La palabra no puede estar vacía.");
	    }
	    if (!palabra.matches("[a-záéíóúüñA-ZÁÉÍÓÚÜÑ]+")) {
	        throw new PalabraInvalidaExcepcion("La palabra solo puede contener letras.");
	    }
	}

	public void validarPalabraJugador2(String palabra) throws PalabraInvalidaExcepcion {
	    if (palabra == null || palabra.isEmpty()) {
	        throw new PalabraInvalidaExcepcion("La palabra no puede estar vacía.");
	    }
	    if (!palabra.matches("[a-záéíóúüñA-ZÁÉÍÓÚÜÑ]+")) {
	        throw new PalabraInvalidaExcepcion("La palabra solo puede contener letras.");
	    }
	}
}
