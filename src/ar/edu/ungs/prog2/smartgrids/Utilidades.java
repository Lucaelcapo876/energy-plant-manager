package ar.edu.ungs.prog2.smartgrids;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Locale;


public abstract class Utilidades {
	
	// Locale fijo para formatear numeros: punto decimal, igual en cualquier máquina
	// donde se ejecute el programa.
	public static final Locale LOCALE = Locale.ROOT;
	
	// Devuelve true si el string recibido tiene formato de fecha y hora válido
	public static boolean formatoCorrectoFechaHora(String fechaHora) {
		if (fechaHora == null) {
			return false;
		}
		
		try {
			LocalDateTime.parse(fechaHora);
			return true;
		} catch (DateTimeParseException e) {
			return false;
		}
		
	}
	
	// Devuelve true si el string recibido tiene formato de fecha válido
	public static boolean formatoCorrectoFecha(String fecha) {
		if (fecha == null) {
			return false;
		}
		
		try {
			LocalDate.parse(fecha);
			return true;
		} catch (DateTimeParseException e) {
			return false;
		}
	}
	
	// Devuelve la fecha (sin la hora) de un string con formato fecha y hora.
	// Si el formato es incorrecto, lanza IllegalArgumentException.
	public static String extraerFecha(String fechaHora) {
		
		try {
			LocalDateTime dateTime = LocalDateTime.parse(fechaHora);
			LocalDate date = dateTime.toLocalDate();
			return date.toString();
			
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Formato incorrecto");
		}	
	}
	
	// Devuelve la hora (sin la fecha) de un string con formato fecha y hora.
	// Si el formato es incorrecto, lanza IllegalArgumentException.
	public static String extraerHora(String fechaHora) {
		
		try {
			LocalDateTime dateTime = LocalDateTime.parse(fechaHora);
			return String.valueOf(dateTime.getHour());
			
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Formato incorrecto");
		}
		
	}
	
	
	
	
	
	
}