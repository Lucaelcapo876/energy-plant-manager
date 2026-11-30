package ar.edu.ungs.prog2.smartgrids;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import exceptions.*;

public abstract class Planta {
	
	
	protected String nombre;
	protected String direccion;
	protected double capacidadMaxima;
	protected boolean estaActiva;
	protected String fechaHoraPuestaEnFuncionamiento;
	protected String ultimoCambioDeEstado;
	protected ArrayList<String[]> periodosDeInactividad;
	protected  double cuotaGeneracion;
	
	
	
	// Constructor
	public Planta(String nombre, String direccion, double capacidadMaxima,
			String fechaHoraPuestaEnFuncionamiento) {
		
		
		argumentosValidos(nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento);
		
		this.nombre = nombre;
		this.direccion = direccion;
		this.capacidadMaxima = capacidadMaxima;
		this.fechaHoraPuestaEnFuncionamiento = fechaHoraPuestaEnFuncionamiento;
		this.estaActiva = true;
		this.ultimoCambioDeEstado = this.fechaHoraPuestaEnFuncionamiento;
		this.periodosDeInactividad = new ArrayList<String[]>();
	}

	// Chequeo de validez de la entrada del constructor.
	private void argumentosValidos(String nombre, String direccion, double capacidadMaxima,
			String fechaHoraPuestaEnFuncionamiento) {
		
		if (!Utilidades.formatoCorrectoFechaHora(fechaHoraPuestaEnFuncionamiento)) {
			throw new IllegalArgumentException("Error. Formato de fecha incorrecto.");
		}
		
		if (nombre == null || nombre.trim().isEmpty() || direccion == null) {
			throw new IllegalArgumentException("Error. Ningún campo puede ser nulo o vacío.");
		}
		
		if (capacidadMaxima<=0.0) {
			throw new IllegalArgumentException("Error. Capacidad Maxima debe ser mayor a 0.");
		}
		
	}
	
	// Devuelve el nombre de la planta
	public String consultarNombre() {
		return nombre;
	}
	
	// Devuelve true si la planta está activa
	public boolean estaActiva() {
		return estaActiva;
	}
	
	// Devuelve la cuota de generación de la planta. En la superclase no está definida.
	public double consultarCuotaGeneracion() {
		return this.cuotaGeneracion;
	}
	
	// Devuelve la fecha y hora en la que la planta fue puesta en funcionamiento. Este dato no se modifica nunca.
	public String consultarFechaHoraPuestaEnFuncionamiento() {
		return this.fechaHoraPuestaEnFuncionamiento;
	}
	
	// Agrega una entrada a periodosDeInactividad, cuya primera fecha es el valor actual de ultimoCambioDeEstado
	// y su segunda fecha es la fecha recibida.
	private void actualizarPeriodoDeInactividad(String fechaHora) {
		String[] periodoDeInactividad = {this.ultimoCambioDeEstado,fechaHora};
		this.periodosDeInactividad.add(periodoDeInactividad);
	}
	
	// Devuelve la lista de periodos de inactividad. Cada entrada es un arreglo de String con dos entradas,
	// la fecha de inicio del período y la fecha del final.
	public List<String[]> periodosDeInactividad() {
		List<String[]> copiaArr = new ArrayList<>(this.periodosDeInactividad.size());
	    for (String[] a : this.periodosDeInactividad) {
	        copiaArr.add(a.clone()); // Nueva instancia añadida a la nueva lista
	    }
	    return copiaArr;
	}
	
	// Actualiza el estado de la planta (activa o inactiva) en la fecha indicada.
	// Si el nuevo estado es igual al anterior, lanza EstadoRepetidoException.
	// Si la fecha es anterior a la del ultimo cambio de estado, lanza IllegalArgumentException.
	// Al pasar de inactiva a activa, registra el periodo de inactividad que se cierra en esa fecha.
	public void actualizarEstado(boolean activa, String fechaHora) {
		
		if (!Utilidades.formatoCorrectoFechaHora(fechaHora)) {
			throw new IllegalArgumentException("Error. Formato de fecha incorrecto.");
		}
		
		if (LocalDateTime.parse(fechaHora).isBefore(LocalDateTime.parse(this.ultimoCambioDeEstado))) {
			throw new IllegalArgumentException("Error. La fecha del cambio de estado no puede ser anterior a la del ultimo cambio de estado.");
		}
		
		if (!this.estaActiva && activa) { // Si estaba inactiva y la activamos
			this.estaActiva = activa;
			this.periodosDeInactividad.removeLast(); // fix: elimina el periodo abierto para en la próxima linea reemplazarlo por el que corresponde.
			actualizarPeriodoDeInactividad(fechaHora);
			this.ultimoCambioDeEstado = fechaHora;
			return;
			
		} else if (this.estaActiva && !activa) { // Si estaba activa y la desactivamos
			this.estaActiva = activa;
			this.ultimoCambioDeEstado = fechaHora;
			actualizarPeriodoDeInactividad("0000-01-01T00:00:00"); // fix: agrega el periodo abierto (planta inactiva ahora) cuando se desactiva la planta.
			// 0000-01-01T00:00:00 representa una fechahora no definida (representa la actualidad, el período no cerrado)
			return;
		} else {
			throw new EstadoRepetidoException("Error. Nuevo estado igual que el anterior."); 
		}
	}
	
	// Devuelve el último cambio de estado de la planta.
	public String consultarUltimoCambioDeEstado() {
		return this.ultimoCambioDeEstado;
	}
	
	// Devuelve true si la planta cumplió con la cuota de generación.
	public abstract boolean cumplioCuota(RegistroMonitoreo registro);
	
	public String toStringBasePlanta() {
		return String.format(Utilidades.LOCALE,
				" Planta: %s\n\n"
				+ "[ Puesta en funcionamiento: %s\n"
				+ "  Direccion: %s\n"
				+ "  Estado: %s\n"
				+ "  Capacidad máxima: %.1f\n ]"
				, this.nombre, this.fechaHoraPuestaEnFuncionamiento, 
				this.direccion, (estaActiva?"Activa":"Inactiva"),
				this.capacidadMaxima);
	}
	
	@Override
	public String toString() {
		return this.toStringBasePlanta();
	}
	
	public String toStringResumido() {
		return String.format(
				"%s (%s): %s"
				,this.nombre,(estaActiva?"ACTIVA":"INACTIVA"), this.fechaHoraPuestaEnFuncionamiento);
	}
	
	
}
