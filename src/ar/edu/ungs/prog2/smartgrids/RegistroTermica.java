package ar.edu.ungs.prog2.smartgrids;

public class RegistroTermica extends RegistroMonitoreo {
	
	private double co2Generado;
	private double combustibleUsado;
	
	// Chequeo de validez de la entrada específica de un registro térmico.
	private void argumentosValidosTermico(double co2Generado, double combustibleUsado) {
		
		if (co2Generado < 0 || combustibleUsado < 0) {
			throw new IllegalArgumentException("Error. El CO2 generado y el combustible usado no pueden ser negativos.");
		}
	}
	
	// Constructor
	public RegistroTermica(String nombre, String fechaHora, double energiaGenerada, int incidencias, double co2Generado,
			double combustibleUsado) {
		super(nombre, fechaHora, energiaGenerada, incidencias);
		
		argumentosValidosTermico(co2Generado, combustibleUsado);
		this.co2Generado = co2Generado;
		this.combustibleUsado = combustibleUsado;
	}
	
	// Devuelve el CO2 generado en el monitoreo
	public double consultarCo2Generado() {
		return this.co2Generado;
	}
	
	@Override
	public String toString() {
		String s = this.toStringBaseRegistroMonitoreo();
		s = s.substring(0, s.length()-2);
		return String.format(Utilidades.LOCALE,
				s+"\n"
				+ "  CO2 Generado: %.1f"
				+ "  Combustible Usado: %.1f ]"
				,this.co2Generado,this.combustibleUsado);
	}
}
