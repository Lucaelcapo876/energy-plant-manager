package ar.edu.ungs.prog2.smartgrids;

 
 

// Usamos "extends Planta" para heredar todos los atributos y comportamiento común
public class PlantaSolar extends PlantaRenovable {

   
    private double superficieCubierta;
    private int cantidadPaneles;
    private double horasRadiacionDiaria;

  
    // constructor
    public PlantaSolar(String nombre, String direccion, double capacidadMaxima, String fechaHoraPuestaEnFuncionamiento,
                       String fuentePrimaria, double eficienciaPromedio, double superficieCubierta, 
                       int cantidadPaneles, double horasRadiacionDiaria) {
    	
        super(nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento,
        	  fuentePrimaria, eficienciaPromedio);

        // Chequeo de validez de la entrada específica. Los campos comunes se validan en Planta y PlantaRenovable.
        if (superficieCubierta <= 0 || cantidadPaneles <= 0) {
            throw new IllegalArgumentException("Error. Superficie cubierta y cantidad de paneles deben ser mayores a 0.");
        }

        if (horasRadiacionDiaria < 0) {
            throw new IllegalArgumentException("Error. Las horas de radiación diarias no pueden ser negativas.");
        }

        this.superficieCubierta = superficieCubierta;
        this.cantidadPaneles = cantidadPaneles;
        this.horasRadiacionDiaria = horasRadiacionDiaria;
        this.cuotaGeneracion = this.capacidadMaxima * this.eficienciaPromedio * this.horasRadiacionDiaria / 24;
    }

  

	

    @Override
    // Cuota de generación: capacidadMaxima * eficienciaPromedio * horasRadiacionDiara / 24
    public boolean cumplioCuota(RegistroMonitoreo registro) {
    	if (!(registro instanceof RegistroSolar)) {
			throw new IllegalArgumentException("Error. El registro debe ser de Planta Solar.");
		}
		return registro.consultarEnergiaGenerada() >= this.cuotaGeneracion;
    }
  
	@Override
	public String toString() {
		String s = this.toStringBasePlantaRenovable();
		s = s.substring(0, s.length()-2);
		return String.format(Utilidades.LOCALE,
				s+"\n"
				+"  Superficie cubierta: %.1f\n"
				+ "  Cantidad de paneles: %d\n"
				+ "  Horas de radiación diarias: %.1f ]"
				,this.superficieCubierta, this.cantidadPaneles, this.horasRadiacionDiaria);
		
	}

}

