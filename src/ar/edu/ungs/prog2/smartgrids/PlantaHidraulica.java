package ar.edu.ungs.prog2.smartgrids;

public class PlantaHidraulica extends PlantaRenovable{
	
	private int cantidadTurbinas;
	private double capacidadEmbalse;
	
	// Constructor
	public PlantaHidraulica(String nombre, String direccion, double capacidadMaxima,
							String fechaHoraPuestaEnFuncionamiento,
							String fuentePrimaria, double eficienciaPromedio, int cantidadTurbinas,
							double capacidadEmbalse) {
		super(nombre, direccion, capacidadMaxima,
			  fechaHoraPuestaEnFuncionamiento,
			  fuentePrimaria, eficienciaPromedio);
		
		// Chequeo de validez de la entrada específica. Los campos comunes se validan en Planta y PlantaRenovable.
		if (cantidadTurbinas <= 0 || capacidadEmbalse <= 0) {
			throw new IllegalArgumentException("Error. Cantidad de turbinas y capacidad de embalse deben ser mayores a 0.");
		}
	
		this.cantidadTurbinas=cantidadTurbinas;
		this.capacidadEmbalse=capacidadEmbalse;
	}
	
	
	

	
	@Override
	// Cuota de generación: capacidadMaxima * eficienciaPromedio
	public boolean cumplioCuota(RegistroMonitoreo registro) {
		
		if (!(registro instanceof RegistroRenovable)) {
			throw new IllegalArgumentException("Error. El registro debe ser de Planta Hidraulica.");
		}
		return this.cumplioCuotaBase(registro);
	};
	
	
	@Override
	public String toString() {
		String s = this.toStringBasePlantaRenovable();
		s = s.substring(0, s.length()-2);
		return String.format(Utilidades.LOCALE,
				s+"\n"
				+"  Cantidad de turbinas: %d\n"
				+ "  Capacidad de embalse: %.1f ]"
				,this.cantidadTurbinas, this.capacidadEmbalse);
		
	}
	
	
}