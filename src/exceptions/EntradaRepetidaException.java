package exceptions;

public class EntradaRepetidaException extends RuntimeException{
	public EntradaRepetidaException() {
		super();
	}
	
	public EntradaRepetidaException(String mensaje) {
		super(mensaje);
	}
}
