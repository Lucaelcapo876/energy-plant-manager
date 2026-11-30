package ar.edu.ungs.prog2.smartgrids;

public abstract class RegistroRenovable extends RegistroMonitoreo{
	
	
	public RegistroRenovable(String nombre, String fechaHora, double energiaGenerada, int incidencias) {
		super(nombre, fechaHora, energiaGenerada, incidencias);
	}

}
