package ar.edu.ungs.prog2.smartgrids;

import java.util.Arrays;

public abstract class PlantaRenovable extends Planta {
	protected String fuentePrimaria;
	protected double eficienciaPromedio;
	public static String[] fuentesRenovables = {"Sol","Agua","Viento"};
	
	public PlantaRenovable(String nombre, String direccion, double capacidadMaxima,
			String fechaHoraPuestaEnFuncionamiento, String fuentePrimaria,
			double eficienciaPromedio) {
		
		super(nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento);
		
		// Chequeo de validez de la entrada. Los campos de la superclase se validan en Planta.
		if (fuentePrimaria == null) {
			throw new IllegalArgumentException("Error. Ningún campo puede ser nulo.");
		}
		
		if (eficienciaPromedio < 0) {
			throw new IllegalArgumentException("Error. La eficiencia promedio no puede ser negativa.");
		}
		
		if (!Arrays.asList(fuentesRenovables).contains(fuentePrimaria)) {
			throw new IllegalArgumentException(
					"Error. Fuente primaria no permitida. Las fuentes primarias disponibles son: "
					 + Arrays.toString(fuentesRenovables));
		}  
		
		this.fuentePrimaria = fuentePrimaria;
		this.eficienciaPromedio = eficienciaPromedio;
		this.cuotaGeneracion = this.capacidadMaxima*this.eficienciaPromedio;
	}
	
	// Devuelve la fuente primaria de la planta renovable
	public String consultarFuentePrimaria() {
		return fuentePrimaria;
	}
	
	// Devuelve true si el registro cumplió la cuota de generación de la planta renovable.
	// Si el registro no es de una planta renovable, lanza IllegalArgumentException.
	public boolean cumplioCuotaBase(RegistroMonitoreo registro) {
		if (!(registro instanceof RegistroRenovable)) {
			throw new IllegalArgumentException("Error. El registro debe ser de Planta Renovable.");
		}
		return registro.consultarEnergiaGenerada() >= this.cuotaGeneracion;
	};
	
	@Override
	public boolean cumplioCuota(RegistroMonitoreo registro) {
		return cumplioCuotaBase(registro);
	};
	
	
	public String toStringBasePlantaRenovable() {
		String s = this.toStringBasePlanta();
		s = s.substring(0, s.length()-2);
		return String.format(Utilidades.LOCALE,
				s+"\n"
				+"  Fuente primaria: %s\n"
				+ "  Eficiencia promedio: %.1f ]"
				, this.fuentePrimaria, this.eficienciaPromedio);
		
	}
	
	
	@Override
	public String toString() {
		return this.toStringBasePlantaRenovable();
	}
	

}
