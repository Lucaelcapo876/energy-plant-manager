package ar.edu.ungs.prog2.smartgrids;


public abstract class RegistroMonitoreo {
	
	protected String nombre;
	protected String fechaHora;
	protected double energiaGenerada;
	protected int incidencias;
	
	// Chequeo de validez de la entrada del constructor.
	// Los campos específicos de cada tipo de registro se validan en las subclases.
	private void argumentosValidos(String nombre, String fechaHora, double energiaGenerada, int incidencias) {
		
		if (nombre == null || nombre.trim().isEmpty() || fechaHora == null) {
			throw new IllegalArgumentException("Error. Ningún campo puede ser nulo o vacío.");
		}
		
		if (!Utilidades.formatoCorrectoFechaHora(fechaHora)) {
			throw new IllegalArgumentException("Error. Formato de fecha incorrecto.");
		}
		
		if (energiaGenerada < 0 || incidencias < 0) {
			throw new IllegalArgumentException("Error. La energía generada y las incidencias no pueden ser negativas.");
		}
	}
	
	// Constructor
	public RegistroMonitoreo(String nombre, String fechaHora, double energiaGenerada, int incidencias) {
		
		argumentosValidos(nombre, fechaHora, energiaGenerada, incidencias);
		this.nombre = nombre;
		this.fechaHora = fechaHora;
		this.energiaGenerada = energiaGenerada;
		this.incidencias = incidencias;
	}
	
	// Devuelve el nombre de la planta monitoreada
	public String consultarNombre() {
		return this.nombre;
	}
	
	// Devuelve la energía generada en el monitoreo
	public double consultarEnergiaGenerada() {
		return this.energiaGenerada;
	}
	
	// Devuelve la cantidad de incidencias registradas en el monitoreo
	public int consultarIncidencias() {
		return this.incidencias;
	}
	
	
	public String toStringBaseRegistroMonitoreo() {
		return String.format(
				" Planta: %s\n"
				+ "Fecha y Hora: %s\n\n"
				+ "[ Energía generada: %s\n"
				+ "  Cantidad de Incidencias: %s ]"
				,this.nombre, this.fechaHora, this.energiaGenerada, this.incidencias);
	}
	
	@Override
	public String toString() {
		return this.toStringBaseRegistroMonitoreo();
	}
}

