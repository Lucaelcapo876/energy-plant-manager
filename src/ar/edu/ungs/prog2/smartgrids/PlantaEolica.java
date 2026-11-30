package ar.edu.ungs.prog2.smartgrids;

public class PlantaEolica extends PlantaRenovable {
	
	private int cantidadAerogeneradores;
	private double alturaTorres;
	private double velocidadMinimaViento;
	
	public PlantaEolica(String nombre, String direccion, double capacidadMaxima, String fechaHoraPuestaEnFuncionamiento, 
						String fuentePrimaria, double eficienciaPromedio, int cantidadAerogeneradores,
						double alturaTorres, double velocidadMinimaViento) {
		super(nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento,
			  fuentePrimaria, eficienciaPromedio);
		
		// Chequeo de validez de la entrada específica. Los campos comunes se validan en Planta y PlantaRenovable.
		// fix: velocidadVientoPromedio puede ser 0
		if (cantidadAerogeneradores <= 0 || alturaTorres <= 0 || velocidadMinimaViento < 0) {
			throw new IllegalArgumentException("Error. Cantidad de aerogeneradores, altura de torres y velocidad mínima del viento deben ser mayores a 0.");
		}
		
		this.cantidadAerogeneradores=cantidadAerogeneradores; 
		this.alturaTorres=alturaTorres; 
		this.velocidadMinimaViento = velocidadMinimaViento;
	}

	// Devuelve la velocidad mínima del viento necesaria para generar
	public double consultarVelocidadMinimaViento() {
		return this.velocidadMinimaViento;
	}
	
	// Devuelve true si la velocidad promedio del viento del registro alcanzó la velocidad mínima de la planta.
	// Si el registro es nulo, lanza IllegalArgumentException.
	public boolean cumplioVelocidadMinimaViento(RegistroEolica registro) {
		
		if (registro==null) {
			throw new IllegalArgumentException("Error. La entrada no puede ser nula.");
		}
		
		return registro.consultarVelocidadVientoPromedio() >= this.velocidadMinimaViento;
	}
	

	
	@Override
	// Cuota de generación: capacidadMaxima * eficienciaPromedio
	public boolean cumplioCuota(RegistroMonitoreo registro) {
		
		if (!(registro instanceof RegistroEolica)) {
			throw new IllegalArgumentException("Error. El registro debe ser de Planta Eolica.");
		}
		
		return this.cumplioCuotaBase(registro);
	};
	
	@Override
	public String toString() {
		String s = this.toStringBasePlantaRenovable();
		s = s.substring(0, s.length()-2);
		return String.format(Utilidades.LOCALE,
				s+"\n"
				+"  Cantidad de aerogeneradores: %d\n"
				+ "  Altura de torres: %.1f\n"
				+ "  Velocidad mínima del viento necesaria: %.1f ]"
				,this.cantidadAerogeneradores, this.alturaTorres, this.velocidadMinimaViento);
		
	}
}
