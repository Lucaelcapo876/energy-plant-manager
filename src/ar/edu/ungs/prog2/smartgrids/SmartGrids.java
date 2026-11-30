package ar.edu.ungs.prog2.smartgrids;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;



import exceptions.*;

public class SmartGrids implements ISmartGrids{
	
	private Map<String, Planta> plantas;
	private Map<String, Map<String, RegistroMonitoreo>> monitoreos;
	private Map<String, Double> acumuladoEnergiaPorPlanta;
	
	// Constructor
	public SmartGrids() {
		this.plantas = new LinkedHashMap<String, Planta>();
		this.monitoreos = new LinkedHashMap<String,Map<String, RegistroMonitoreo>>();
		this.acumuladoEnergiaPorPlanta = new LinkedHashMap<String, Double>();
		
	}
	
	
	// Devuelve un arreglo de timestamps fecha-hora correspondientes a los monitoreos de una planta
	// en un día determinado. Si no hay monitoreos deuelve un arreglo vacío.
	private String[] monitoreosDePlantaEnFecha(String nombre, String fecha) {
		
		
		ArrayList<String> monitoreosPlanta = new ArrayList<String>();
		
		if (!this.plantas.containsKey(nombre)) {
			throw new EntradaNoExisteException("Error. La planta no existe.");
		}
		
		if (!this.monitoreos.containsKey(nombre)) {
			
			String[] monitoreosArr = monitoreosPlanta.toArray(new String[0]);
			return monitoreosArr;
		}
		
		
		for (String elem : this.monitoreos.get(nombre).keySet()) {
			
			
			if(elem.contains(fecha)) {
				monitoreosPlanta.add(elem);
			}
		}
		
		return monitoreosPlanta.toArray(new String[0]);
		
	}
	
	// Devuelve una planta por su nombre. Si no existe, devuelve un error.
	private Planta plantaPorNombre(String nombre) throws EntradaNoExisteException {
			
		Planta planta = this.plantas.get(nombre);
		if (planta==null) {
			throw new EntradaNoExisteException("Error. La planta no existe."); 
		} else {
			return planta;
		}
		
		
	}
	
	
	// Devuelve true si ya hay un monitoreo registrado para la planta en la fecha indicada y la hora indicada.
	private boolean existeMonitoreoEnEsaHora(String nombre, String fechaHora) {
		
		String fecha = Utilidades.extraerFecha(fechaHora);
		String hora = Utilidades.extraerHora(fechaHora);
		
		
		
		String[] monitoreosEnFecha = monitoreosDePlantaEnFecha(nombre,fecha);
		
		for (String elem : monitoreosEnFecha) {
			String horaMon = Utilidades.extraerHora(elem);
			if (horaMon.equals(hora)) return true;
		}
		
		return false;
				
	}
	
	
	// ############ Registrar Plantas ################### 
	
	// Registrar Planta Solar
	public void registrarPlantaSolar(
	String nombre, String direccion, double capacidadMaxima, String fechaHoraPuestaEnFuncionamiento, 
	String fuentePrimaria, double eficienciaPromedio,
	double superficieCubierta, int cantidadPaneles, double  horasRadiacionDiaria) {
		
		if (this.plantas.containsKey(nombre)) {
			throw new IllegalArgumentException("La planta ya existe. No se permiten nombres duplicados");
		}
		
		try {
			PlantaSolar planta = new PlantaSolar(
					nombre, direccion,capacidadMaxima, fechaHoraPuestaEnFuncionamiento,fuentePrimaria, eficienciaPromedio,
					superficieCubierta, cantidadPaneles, horasRadiacionDiaria);
			this.plantas.put(nombre, planta);
			this.acumuladoEnergiaPorPlanta.put(nombre, 0.0);
			
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Error al registrar la Planta, uno o más argumentos no son válidos.");
		} catch (Exception e) {
			throw new RuntimeException("Se produjo un error inesperado al registrar la Planta");
		}	
	}
	
	
	// Registrar Planta Eolica
	public void registrarPlantaEolica(
			String nombre, String direccion,double capacidadMaxima, String fechaHoraPuestaEnFuncionamiento, 
			 String fuentePrimaria, double eficienciaPromedio,
			int cantidadAerogeneradores, double alturaTorres, double  velocidadNecesaria) {
				
		if (this.plantas.containsKey(nombre)) {
			throw new IllegalArgumentException("La planta ya existe. No se permiten nombres duplicados");
		}
		
		try {
			PlantaEolica planta = new PlantaEolica(
					nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento,
					fuentePrimaria, eficienciaPromedio,cantidadAerogeneradores, alturaTorres,
					velocidadNecesaria);
			
			this.plantas.put(nombre, planta);
			this.acumuladoEnergiaPorPlanta.put(nombre, 0.0);
			
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Error al registrar la Planta, uno o más argumentos no son válidos.");
		} catch (Exception e) {
			throw new RuntimeException("Se produjo un error inesperado al registrar la Planta");
		}	
	}
	
	// Registrar Planta Hidraulica
	public void registrarPlantaHidraulica(
			String nombre, String direccion,double capacidadMaxima, String fechaHoraPuestaEnFuncionamiento, 
			String fuentePrimaria, double eficienciaPromedio,
			int cantidadTurbinas, double capacidadEmbalse) {
				
		if (this.plantas.containsKey(nombre)) {
			throw new IllegalArgumentException("La planta ya existe. No se permiten nombres duplicados");
		}
		
		try {
			PlantaHidraulica planta = new PlantaHidraulica(
					nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento,
					fuentePrimaria, eficienciaPromedio,cantidadTurbinas, capacidadEmbalse);
			
			this.plantas.put(nombre, planta);
			this.acumuladoEnergiaPorPlanta.put(nombre, 0.0);
			
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Error al registrar la Planta, uno o más argumentos no son válidos.");
		} catch (Exception e) {
			throw new RuntimeException("Se produjo un error inesperado al registrar la Planta");
		}	
	}
	
	// Registrar Planta Termica
	public void registrarPlantaTermica (
			 String nombre, String direccion, double capacidadMaxima,
			 String fechaHoraPuestaEnFuncionamiento, String tipoCombustible,
			 double objetivoEmisionesCo2PorHora, double capacidadAlmacenamientoCombustible) throws RuntimeException {
				
		if (this.plantas.containsKey(nombre)) {
			throw new IllegalArgumentException("La planta ya existe. No se permiten nombres duplicados");
		}
		
		try {
			PlantaTermica planta = new PlantaTermica(
					 nombre, direccion, capacidadMaxima,
					 fechaHoraPuestaEnFuncionamiento, tipoCombustible,
					 objetivoEmisionesCo2PorHora,capacidadAlmacenamientoCombustible);
			
			this.plantas.put(nombre, planta);
			this.acumuladoEnergiaPorPlanta.put(nombre, 0.0);
			
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Error al registrar la Planta, uno o más argumentos no son válidos.");
		} catch (Exception e) {
			throw new RuntimeException("Se produjo un error inesperado al registrar la Planta");
		}	
	}
	
	//  ######### Activar y desactivar plantas ##############
	
	// Activar
	public void activarPlanta(String nombre, String fechaHora) throws EstadoRepetidoException {

		Planta planta = plantaPorNombre(nombre);
		
		
		planta.actualizarEstado(true, fechaHora);
		
	}
	
	// Desactivar
	public void desactivarPlanta(String nombre, String fechaHora) throws EstadoRepetidoException {
	
		Planta planta = plantaPorNombre(nombre);
		
		planta.actualizarEstado(false, fechaHora);
		
	}
	
	// Saber si una planta está activa
	public boolean estaActiva(String nombre) {
		
		Planta planta = plantaPorNombre(nombre);
		return planta.estaActiva();
		
	}
	
	// ############### Registro de monitoreos #########################
	
	private void agregarEntradaMonitoreo(String nombre, String fechaHora, RegistroMonitoreo registro) throws EntradaRepetidaException{
		
		// Si no está la entrada de la planta la creamos.
		if (!this.monitoreos.containsKey(nombre)) {
			this.monitoreos.put(nombre, new HashMap<String,RegistroMonitoreo>());
		}
		
		// Monitoreos de esa planta.
		Map<String,RegistroMonitoreo> monsPlanta = this.monitoreos.get(nombre);
		
		// Registramos monitoreo.
		if (monsPlanta.containsKey(fechaHora)) {
			throw new EntradaRepetidaException("El monitoreo ya existe.");
		} else {
			monsPlanta.put(fechaHora, registro);
		}
		
	}
	
	private void registrarTotalEnergiaGenerada(String nombre, RegistroMonitoreo registro) {
		
		// Si la planta no existe devuelve error.
		if (!plantas.containsKey(nombre)) {
			throw new EntradaNoExisteException("Error. La planta no existe.");
		}
		
		// Si no hay una entrada para esta planta la crea.
		if (!this.acumuladoEnergiaPorPlanta.containsKey(nombre)) {
			this.acumuladoEnergiaPorPlanta.put(nombre, 0.0);
		}
		
		// Suma el total acumulado de la planta.
		double generadoEnRegistro = registro.consultarEnergiaGenerada();
		double acumulado = this.acumuladoEnergiaPorPlanta.get(nombre) + generadoEnRegistro;
		this.acumuladoEnergiaPorPlanta.replace(nombre, acumulado);
		
	}
	
	// Chequeo de validez de la entrada común a los tres registrarMonitoreo.
	private void monitoreoValido(String nombre, String fechaHora, double energiaGenerada, int incidencias) {
		
		if (energiaGenerada < 0 || incidencias < 0) {
			throw new IllegalArgumentException("Error. La energía generada y las incidencias no pueden ser negativas.");
		}
		
		if (!Utilidades.formatoCorrectoFechaHora(fechaHora)) {
			throw new IllegalArgumentException("Error. Formato de fecha incorrecto.");
		}
		
		Planta planta = plantaPorNombre(nombre);
		
		if (!planta.estaActiva()) {
			throw new IllegalArgumentException("La planta está inactiva. No se puede registrar un monitoreo de una planta inactiva");
		}
		
		// fix: si la planta estuvo inactiva en la fecha en la que se quiere registrar el monitoreo, devuelve un error.
		if(this.plantaEstuvoInactivaEn(planta, LocalDateTime.parse(fechaHora))) {
			throw new IllegalArgumentException("fechaHora corresponde a una fecha donde la planta se encuentra inactiva. No se puede registrar un monitoreo de una planta inactiva");
		}
	
		LocalDateTime puestaEnFuncionamiento = LocalDateTime.parse(planta.consultarFechaHoraPuestaEnFuncionamiento()) ;
		
		if (LocalDateTime.parse(fechaHora).isBefore(puestaEnFuncionamiento)) {
			throw new IllegalArgumentException("Error. La fecha de registro no puede ser anterior a la fecha de puesta en funcionamiento.");
		}
		
		if(existeMonitoreoEnEsaHora(nombre, fechaHora)) {
			throw new IllegalArgumentException("Ya existe un monitoreo en esta hora. Solo se puede registrar un monitoreo por hora.");
		}
	}
	
	
	// Registrar monitoreo para Solar e Hidráulica
	public void registrarMonitoreo(String nombre, String fechaHora, double energiaGenerada, int incidencias) {
		
		monitoreoValido(nombre, fechaHora, energiaGenerada, incidencias);
		
		Planta planta = plantaPorNombre(nombre);
		
		if (planta instanceof PlantaTermica || planta instanceof PlantaEolica) {
			
			throw new IllegalArgumentException("Faltan datos para el registro de esta planta.");
		
		} else if (planta instanceof PlantaSolar) {
			RegistroSolar reg = new RegistroSolar(nombre, fechaHora, energiaGenerada, incidencias);
			agregarEntradaMonitoreo(nombre, fechaHora, reg);
			registrarTotalEnergiaGenerada(nombre,reg);
		} else if (planta instanceof PlantaHidraulica) {
			RegistroHidraulica reg = new RegistroHidraulica(nombre, fechaHora, energiaGenerada, incidencias);
			agregarEntradaMonitoreo(nombre, fechaHora, reg);
			registrarTotalEnergiaGenerada(nombre,reg);
		}	
	}
	
	// Registrar monitoreo para Eólica
	public void registrarMonitoreo(String nombre, String fechaHora, double energiaGenerada, int incidencias,
            double velocidadViento) {
		
		monitoreoValido(nombre, fechaHora, energiaGenerada, incidencias);
		Planta planta = plantaPorNombre(nombre);
		
		
		// Si la planta no es eólica devuelve un error
		if(!(planta instanceof PlantaEolica)) {
			throw new IllegalArgumentException("Faltan datos para el registro de esta planta.");
		}
		
		
		// Registra el monitoreo
		RegistroEolica reg = new RegistroEolica(nombre, fechaHora, energiaGenerada, incidencias, velocidadViento);
		agregarEntradaMonitoreo(nombre, fechaHora, reg);
		registrarTotalEnergiaGenerada(nombre,reg);
		
	}
	
	// Registrar monitoreo para Térmica
	public void registrarMonitoreo(String nombre, String fechaHora, double energiaGenerada, int incidencias,
            double co2Emitido, double combustibleUtilizado) {
		
		monitoreoValido(nombre, fechaHora, energiaGenerada, incidencias);
		Planta planta = plantaPorNombre(nombre);
		
		
		// Si la planta no es térmica devuelve un error
		if(!(planta instanceof PlantaTermica)) {
			throw new IllegalArgumentException("Faltan datos para el registro de esta planta.");
		}
		
		
		// Registra el monitoreo
		RegistroTermica reg = new RegistroTermica(nombre, fechaHora, energiaGenerada, incidencias, co2Emitido, combustibleUtilizado);
		agregarEntradaMonitoreo(nombre, fechaHora, reg);
		registrarTotalEnergiaGenerada(nombre,reg);
		
	}
	
	// ##############################################
	
	private Planta[] listaPlantas() {
		ArrayList<Planta> plantasList = new ArrayList<Planta>();
		
		for(String elem : this.plantas.keySet()) {
			Planta planta = this.plantas.get(elem);
			plantasList.add(planta);
		}
		
		Planta[] plantasArr = plantasList.toArray(new Planta[0]);
		
		return plantasArr;
	}
	
	// Devuelve el total de energía acumulado de una planta.
	public double totalGenerado(String nombre) {
		
		if (!this.plantas.containsKey(nombre)) {
			throw new EntradaNoExisteException("Error. La planta no existe.");
		}
		
		boolean tieneEntrada = this.acumuladoEnergiaPorPlanta.containsKey(nombre);
		
		// Si la planta tiene un al menos un registro, deuvelve el total de energía acumulado,
		// si no, devuelve 0.
		return tieneEntrada ? this.acumuladoEnergiaPorPlanta.get(nombre) : 0.0;
			
	}
	
	// Devuelve un arreglo con las incidencias acumuladas en cada hora del día,
	// sumando todos los monitoreos de la planta en cualquier fecha.
	public int[] incidenciasPorHora(String nombre) {
		
		if(!this.plantas.containsKey(nombre)) {
			throw new IllegalArgumentException("Error. La planta no existe");
		}
		
		int[] arregloIncidencias = new int[24];
		
		// Si no hay monitoreos devuelve un arreglo de 24 ceros.
		if (!this.monitoreos.containsKey(nombre)) {
			return arregloIncidencias;
		}
		
		// Acumula las incidencias de cada registro en la posición de su hora.
		for (String elem : this.monitoreos.get(nombre).keySet()) {
			
			int hora = Integer.parseInt(Utilidades.extraerHora(elem));
			RegistroMonitoreo reg = this.monitoreos.get(nombre).get(elem);
			arregloIncidencias[hora] += reg.consultarIncidencias();
		}
		
		return arregloIncidencias;
	}
	

	// Devuelve una lista con la información de cada planta con el siguiente formato:
	// "{NOMBRE} ({ACTIVA|INACTIVA}): {FECHA_PUESTA_EN_FUNCIONAMIENTO}"
	public List<String> consultarPlantas(){
		ArrayList<String> listaPlantas = new ArrayList<String>();
		for (String nombre : this.plantas.keySet()) {
			Planta planta = plantaPorNombre(nombre);
			listaPlantas.add(planta.toStringResumido());
		}
		
		return listaPlantas;
		
	}
	

	
	// Devuelve un histograma de 24 posiciones (una por hora del día) con la cantidad de días
	// del período en que la planta cumplió la cuota en cada hora.
	// Si la planta no existe o las fechas son inválidas, lanza IllegalArgumentException.
	public int[] histogramaCumplimiento(String nombrePlanta, String fechaInicio, String fechaFin) {

	    int[] histograma = new int[24];

	    // Verifico que la planta exista
	    Planta planta = plantaPorNombre(nombrePlanta);
	    
	    if (!Utilidades.formatoCorrectoFecha(fechaInicio) || !Utilidades.formatoCorrectoFecha(fechaFin)) {
	    	throw new IllegalArgumentException("Error. Fechas inválidas");
	    }
	    
	    LocalDate inicio = LocalDate.parse(fechaInicio);
	    LocalDate fin = LocalDate.parse(fechaFin);
	    
	    if (!inicio.isBefore(fin.plusDays(1))) {
	    	throw new IllegalArgumentException("Error. La fecha de inicio debe ser menor o igual a la fecha de fin.");
	    }

	    // si la planta no tiene monitoreos, devuelvo 24 ceros
	    if (!this.monitoreos.containsKey(nombrePlanta)) {
	        return histograma;
	    }

	    // obtengo todos los monitoreos de esa planta
	    Map<String, RegistroMonitoreo> monitoreosPlanta =
	            this.monitoreos.get(nombrePlanta);
	    
	    
	    //Recorro todas las clave del map monitoreosplanta
	    for (String fechaHora : monitoreosPlanta.keySet()) {
	    	//obtengo la fechahora
	        RegistroMonitoreo registro =monitoreosPlanta.get(fechaHora);
	        //la parseo
	        LocalDateTime fechaHoraRegistro =LocalDateTime.parse(fechaHora);
	        
	        LocalDate fecha = fechaHoraRegistro.toLocalDate();

	        int hora = fechaHoraRegistro.getHour();

	        // Verifico que esté dentro del período solicitado
	        if (fecha.isBefore(inicio) || fecha.isAfter(fin)) {
	            continue;
	        }

	        
	        boolean cumplio = planta.cumplioCuota(registro);

	        

	        // si cumplió, agrego el día a la hora correspondiente.
	        if (cumplio) {
	            histograma[hora]++;
	        }
	    }

	    return histograma;
	}
	
	
	
	
	// Devuelve para cada fuente renovable la cantidad de plantas registradas que la usan.
	public Map<String, Integer> plantasRenovablesPorFuente(){
		
		HashMap<String, Integer> plantasPorFuente = new LinkedHashMap<String, Integer>();
		
		String[] fuentesRenovables = PlantaRenovable.fuentesRenovables;
		
		// Agrego una entrada para cada fuente renovable y la inicializo en 0.
		for (String fuente : fuentesRenovables) {
			plantasPorFuente.put(fuente, 0);
		}
		
		// Itero sobre las plantas registradas
		for (String elem : this.plantas.keySet()) {
			Planta planta = this.plantas.get(elem);
			
			if (!(planta instanceof PlantaRenovable)) {
				continue;
			}
			
			PlantaRenovable plantaRenovable = (PlantaRenovable)planta;
			
			String fuentePrimaria = plantaRenovable.consultarFuentePrimaria();
			
			// Incrementa en uno el conteo de la fuente correspondiente
			int cantidadAnterior = plantasPorFuente.get(fuentePrimaria);
			plantasPorFuente.put(fuentePrimaria, cantidadAnterior+1);
		
		}
		
		return plantasPorFuente;
	}
	
	// Auxiliar para plantasQueNuncaCumplieronCuota
	// devuelve true si la planta nunca cumplió la cuota
	private boolean nuncaCumplioCuota(Planta planta) {
		
		boolean acum = true;
		
		
		// Si la planta no tiene monitoreos, nunca cumplió la cuota.
		if (!this.monitoreos.containsKey(planta.consultarNombre())) {
			return true;
		}
		
		Map<String,RegistroMonitoreo> registros = this.monitoreos.get(planta.consultarNombre());
		
		for (String elem : registros.keySet()) {
			
			RegistroMonitoreo registro = registros.get(elem);
			boolean cumplioCuota = planta.cumplioCuota(registro);
			acum = acum&&(!cumplioCuota);
			
		}
		
		return acum;
		
	}
	
	//Devuelve la lista de los nombres de todas las plantas que nunca lograron cumplir con la
	// cuota de generacion.
	public List<String> plantasQueNuncaCumplieronCuota(){
		
		ArrayList<String> listaPlantasQueNoCumplieron = new ArrayList<String>();
		
		for (Planta planta : listaPlantas()) {
			if (nuncaCumplioCuota(planta)) {
				listaPlantasQueNoCumplieron.add(planta.consultarNombre());
			}
		}
		
		return listaPlantasQueNoCumplieron;
		
	}
	
	
	// Auxiliar de horasSinVelocidadMinimaPorPlantaEolica()
	// Devuelve un arreglo de strings con las claves de todos los registros de una planta que se tomaron
	// en una hora determinada.
	private String[] registrosDePlantaEnHora(String nombrePlanta, int hora) {
		
		List<String> registrosEnHora = new ArrayList<String>();
		
		if (!this.monitoreos.containsKey(nombrePlanta)) {
			return new String[0];
		}
		
		Map<String, RegistroMonitoreo> registrosPlanta = this.monitoreos.get(nombrePlanta);
		
		for (String fechaHora : registrosPlanta.keySet()) {
			
			LocalDateTime fechaHoraDate = LocalDateTime.parse(fechaHora);
			int horaRegistro = fechaHoraDate.getHour();
			if(horaRegistro == hora) registrosEnHora.add(fechaHora);
		}
		
		return registrosEnHora.toArray(new String[0]);
		
	}
	
	// Auxiliar de horasSinVelocidadMinimaPorPlantaEolica()
	// Devuelve true si una planta cumplió la velocidad mínima en al menos un registro tomado en la hora especificada, en cualquier día.
	private boolean cumplioVelocidadMinimaEnHora(String nombrePlanta, int hora) {
		
		if (hora<0 || hora>23) {
			throw new IllegalArgumentException("Error. Hora no válida. La hora tiene que estar entre 0 y 23 inclusive");
		}
		
		String[] registrosEnHora = this.registrosDePlantaEnHora(nombrePlanta, hora);
		PlantaEolica planta = (PlantaEolica)this.plantaPorNombre(nombrePlanta);
		
		
		
		boolean acum = false;
		
		for(String fechaHora : registrosEnHora) {
			
			RegistroEolica registro = (RegistroEolica)this.monitoreos.get(nombrePlanta).get(fechaHora);
			acum = acum || (planta.cumplioVelocidadMinimaViento(registro));
			
		}
		
		return acum;
	}
	
	// Auxiliar de horasSinVelocidadMinimaPorPlantaEolica()
	// Devuelve la velocidad promedio máxima registrada para una planta en los registros de una hora determinada, en cualquier día.
	private double velocidadPromedioMaximaAlcanzadaEnHora(String nombrePlanta, int hora) {
		
		if (hora<0 || hora>23) {
			throw new IllegalArgumentException("Error. Hora no válida. La hora tiene que estar entre 0 y 23 inclusive");
		}
		
		String[] registrosEnHora = this.registrosDePlantaEnHora(nombrePlanta, hora);
		
		double velocidadPromedioMaxima = 0.0;
		
		for (String fechaHora : registrosEnHora) {
			RegistroEolica registro = (RegistroEolica)this.monitoreos.get(nombrePlanta).get(fechaHora);
			double velocidadVientoPromedio = registro.consultarVelocidadVientoPromedio();
			if (velocidadVientoPromedio > velocidadPromedioMaxima) {
				velocidadPromedioMaxima = velocidadVientoPromedio;
			}
		}
		
		return velocidadPromedioMaxima;
		
		
	}
	
	// Auxiliar de horasSinVelocidadMinimaPorPlantaEolica()
	// Da el formato deseado a las horas, con dos dígitos.
	private String formatHora(int hora) {
		
		if (hora<0 || hora>23) {
			throw new IllegalArgumentException("Error. Hora no válida. La hora tiene que estar entre 0 y 23 inclusive");
		}
		
		return hora<10?String.format("0%d", hora):Integer.toString(hora);
		
	}
	
	// Auxiliar de horasSinVelocidadMinimaPorPlantaEolica()
	// Da el formato deseado a las velocidades del viento, agrega la unidad (m/s)
	private String formatVelocidadViento(double velocidadViento) {
		
		return String.format("%d m/s",(int)velocidadViento);
		
	}
	
	
	
	// Auxiliar de horasSinVelocidadMinimaPorPlantaEolica()
	// Devuelve una estructura clave valor con las horas en las que una planta en particular no cumplió
	// en ningún día la velocidad minima del viento, acompañadas de la velocidad promedio máxima que registró.
	public Map<Integer,Double> horasSinVelocidadMinimaPlantaEolica(String nombrePlanta){
		
		Planta planta = this.plantaPorNombre(nombrePlanta);
		
		if(!(planta instanceof PlantaEolica)) {
			throw new IllegalArgumentException("Error. La planta debe ser Eolica.");
		}
		
		Map<Integer,Double> horasSinVelocidadMinima = new LinkedHashMap<Integer,Double>();
		
		if (!this.monitoreos.containsKey(nombrePlanta))return horasSinVelocidadMinima;
		
		for(int i=0;i<24;i++) {
			
			if(this.registrosDePlantaEnHora(nombrePlanta, i).length == 0) continue;
			if(this.cumplioVelocidadMinimaEnHora(nombrePlanta, i))continue;
			horasSinVelocidadMinima.put(i, this.velocidadPromedioMaximaAlcanzadaEnHora(nombrePlanta, i));
			
		}
		
		return horasSinVelocidadMinima;
			
	}
	
	// Auxiliar de horasSinVelocidadMinimaPorPlantaEolica()
	// Da formato a los datos recibidos de horasSinVelocidadMinimaPlantaEolica
	private String formatHorasSinVelocidadMinimaPlantaEolica(String nombrePlanta) {
		
		Map<Integer,Double> horasSinVelocidadMinimaPlantaEolica = this.horasSinVelocidadMinimaPlantaEolica(nombrePlanta);
		
		PlantaEolica planta = (PlantaEolica)this.plantaPorNombre(nombrePlanta);
		
		double velocidadMinimaViento = planta.consultarVelocidadMinimaViento();
		
		StringBuilder sb = new StringBuilder(
				String.format("- %s: "+this.formatVelocidadViento(velocidadMinimaViento)+"\n", nombrePlanta)
				);
		
		for (Integer hora : horasSinVelocidadMinimaPlantaEolica.keySet()) {
			
			double velocidadViento = horasSinVelocidadMinimaPlantaEolica.get(hora);
			sb.append("       ");
			sb.append(String.format("%s: %s\n",this.formatHora(hora),this.formatVelocidadViento(velocidadViento)));
			
		}
		
		return (String)sb.toString();
		
	}	
			
		
		
		
		
	
	// Devuelve para cada planta eolica, las horas (de 0 a 23) con 
    // registros en las que nunca se alcanzo la velocidad minima del viento.
	public String horasSinVelocidadMinimaPorPlantaEolica() {
		
		StringBuilder sb = new StringBuilder("Plantas Eolicas: Horas con poco viento\n");
		
		for (String nombrePlanta : this.plantas.keySet()) {
			
			Planta planta = this.plantaPorNombre(nombrePlanta);
			if(!(planta instanceof PlantaEolica))continue;
			if(!this.monitoreos.containsKey(nombrePlanta))continue;
			sb.append(this.formatHorasSinVelocidadMinimaPlantaEolica(nombrePlanta));
			
		}
		
		return (String)sb.toString();
		
		
		
		
	}
	
	
	// Auxiliar para limpiarMonitoreosSinDatos.
	// Devuelve true si el monitoreo tiene la energía generada y las incidencias en 0.
	private boolean monitoreoEstaSinDatos(RegistroMonitoreo registro) {
		
		return registro.consultarEnergiaGenerada()==0 && registro.consultarIncidencias()==0;
		
	}
	
	// Limpia todos los monitoreos con energía generada e incidencias en 0 y devuelve la cantidad de entradas que borró.
	public int limpiarMonitoreosSinDatos() {
	    int borrados = 0;

	    for (Map<String, RegistroMonitoreo> monitoreosPlanta : this.monitoreos.values()) {
	        Iterator<RegistroMonitoreo> it = monitoreosPlanta.values().iterator();

	        while (it.hasNext()) {
	            RegistroMonitoreo reg = it.next();

	            if (monitoreoEstaSinDatos(reg)) {
	                it.remove();
	                borrados++;
	            }
	        }
	    }
	    return borrados;
	}
	
	
	
	// Auxiliar para plantasInactivasEn
	// Devuelve true si la planta estuvo inactiva en la fecha especificada.
	private boolean plantaEstuvoInactivaEn(Planta planta, LocalDateTime fechaHora) {
		
		List<String[]> periodosDeInactividad = planta.periodosDeInactividad();
		
		
		
		for (String[] periodo : periodosDeInactividad) {
			
			LocalDateTime fechaHoraInicio = LocalDateTime.parse(periodo[0]);
			LocalDateTime fechaHoraFin = LocalDateTime.parse(periodo[1]);
			
			boolean fechaHoraDentroDePeriodo = (fechaHora.isAfter(fechaHoraInicio)
											   ||fechaHora.isEqual(fechaHoraInicio))
											   &&(fechaHora.isBefore(fechaHoraFin));
			
			if (fechaHoraDentroDePeriodo) {return true;}
			
			
		}
		
		if (!planta.estaActiva() && !fechaHora.isBefore(
		        LocalDateTime.parse(planta.consultarUltimoCambioDeEstado()))) { return true; }

		
		
		return false;
		
	}
	
	
	// Devuelve los nombres de las plantas inactivas en la fecha y hora indicada.
	public List<String> plantasInactivasEn(String fechaHora){
		
		if (!Utilidades.formatoCorrectoFechaHora(fechaHora)) {
			throw new IllegalArgumentException("Error. Formato de fecha incorrecto.");
		}
		
		LocalDateTime fechaHoraDate = LocalDateTime.parse(fechaHora);
		
		ArrayList<String> plantasInactivas = new ArrayList<String>();
		
		for (Planta planta : this.plantas.values()) {
			
			if(plantaEstuvoInactivaEn(planta,fechaHoraDate)) {
				plantasInactivas.add(planta.consultarNombre());
			}
			
		}
		
		return plantasInactivas;
		
	}
	
	
	// Devuelve las plantas ordenadas de mayor a menor energia generada.
    // Cada elemento respeta el formato "{NOMBRE_PLANTA}: {TOTAL_GENERADO}".
	public List<String> plantasOrdenadasPorEnergiaGenerada(){
		
		String[] plantas = (String[])this.plantas.keySet().toArray(new String[0]);
		
		
		Arrays.sort(plantas, (x,y) -> Double.compare(
				this.acumuladoEnergiaPorPlanta.get(y),
				this.acumuladoEnergiaPorPlanta.get(x)));
		
		ArrayList<String> plantasFormat = new ArrayList<String>();
		
		for (String nombrePlanta : plantas) {
			
			String plantaFormat = String.format(Utilidades.LOCALE,"%s: %.1f",
												nombrePlanta,
												this.acumuladoEnergiaPorPlanta.get(nombrePlanta));
			
			plantasFormat.add(plantaFormat);
		}
		
		return plantasFormat;
				
	}
	

	// Devuelve el detalle de todas las plantas registradas, con el recuento al final.
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		List<String> listaPlantas = consultarPlantas();
		
		sb.append(" ########## SMARTGRIDS ############ \n\n");
		sb.append(" PLANTAS: \n\n");
		for(String planta : listaPlantas) {
			sb.append(planta+"\n");
		}
		
		sb.append("\n\n Recuento de plantas: " + listaPlantas.size());
		
		return sb.toString();
		
		
	}
	
	
	// Devuelve la cuota mínima de generación que la planta debe cumplir en un monitoreo.
	// Cada tipo de planta la define de forma distinta (ver las subclases).
	@Override
	public double capacidadMinimaCuota(String nombre) {
		
		Planta planta = this.plantaPorNombre(nombre);
		
		return planta.consultarCuotaGeneracion();
		
	}
}

