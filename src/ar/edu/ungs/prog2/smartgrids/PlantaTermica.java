package ar.edu.ungs.prog2.smartgrids;

public class PlantaTermica extends Planta{
	
	private String tipoCombustible;
	private double objetivoEmisionesCo2PorHora;
	private double capacidadAlmacenamientoCombustible;
	
	public PlantaTermica(String nombre, String direccion, double capacidadMaxima,
						 String fechaHoraPuestaEnFuncionamiento, String tipoCombustible,
						 double objetivoEmisionesCo2PorHora, double capacidadAlmacenamientoCombustible) {
		
		super(nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento);
		
		// Chequeo de validez de la entrada específica. Los campos comunes se validan en Planta.
		if (tipoCombustible == null) {
			throw new IllegalArgumentException("Error. Ningún campo puede ser nulo.");
		}
		
		if (objetivoEmisionesCo2PorHora < 0 || capacidadAlmacenamientoCombustible <= 0) {
			throw new IllegalArgumentException("Error. El objetivo de emisiones CO2 no puede ser negativo y la capacidad de almacenamiento de combustible debe ser mayor a 0.");
		}
		
		this.tipoCombustible = tipoCombustible;
		this.objetivoEmisionesCo2PorHora = objetivoEmisionesCo2PorHora;
		this.capacidadAlmacenamientoCombustible = capacidadAlmacenamientoCombustible;
		this.cuotaGeneracion = this.capacidadMaxima/2;

	}
	
	@Override
	// Cuota de generación: capacidadMaxima/2
	// Cumple si energiaGenerada >= cuotaGeneracion && co2Generado < objetivo de emisioines de c02
	public boolean cumplioCuota(RegistroMonitoreo registro) {
		
		
		if ((registro==null) || !(registro instanceof RegistroTermica)) {
			
			throw new IllegalArgumentException("Error. El registro debe ser de Planta Termica.");
		}
		
		RegistroTermica registroTermica = (RegistroTermica)registro;
		
		boolean generoSuficiente = registroTermica.consultarEnergiaGenerada()>=this.cuotaGeneracion;
		boolean co2MenorQueObjetivo = registroTermica.consultarCo2Generado()<this.objetivoEmisionesCo2PorHora;
		
		return generoSuficiente && co2MenorQueObjetivo;
	}
	
	@Override
	public String toString() {
		String s = this.toStringBasePlanta();
		s = s.substring(0, s.length()-2);
		return String.format(Utilidades.LOCALE,
				s+"\n"
				+ "  Tipo de combustible: %s\n"
				+ "  Objetivo de emisiones de CO2 por hora: %.1f\n"
				+ "  Capacidad de almacenamiento de combustible: %.1f ]"
				,this.tipoCombustible, this.objetivoEmisionesCo2PorHora, this.capacidadAlmacenamientoCombustible);
	}
}
