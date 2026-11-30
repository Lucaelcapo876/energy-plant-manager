package ar.edu.ungs.prog2.smartgrids;

public class RegistroEolica extends RegistroRenovable {

	private double velocidadVientoPromedio;

	// Chequeo de validez de la entrada específica de un registro eólico.
	private void argumentosValidosEolico(double velocidadVientoPromedio) {
		
		if (velocidadVientoPromedio <= 0) {
			throw new IllegalArgumentException("Error. La velocidad promedio del viento debe ser mayor a 0.");
		}
	}
	
	// Constructor
	public RegistroEolica(String nombre, String fechaHora, double energiaGenerada, int incidencias,
			double velocidadVientoPromedio) {
		super(nombre, fechaHora, energiaGenerada, incidencias);
		
		argumentosValidosEolico(velocidadVientoPromedio);
		this.velocidadVientoPromedio = velocidadVientoPromedio;
	}
	
	// Devuelve la velocidad promedio del viento registrada en el monitoreo
	public double consultarVelocidadVientoPromedio() {
		return this.velocidadVientoPromedio;
	}
	
	@Override
	public String toString() {
		String s = this.toStringBaseRegistroMonitoreo();
		s = s.substring(0, s.length()-2);
		return String.format(Utilidades.LOCALE,
				s+"\n"
				+ "  Velocidad Promedio del Viento: %.1f ]"
				,this.velocidadVientoPromedio);
	}
}
