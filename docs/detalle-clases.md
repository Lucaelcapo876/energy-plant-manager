# Detalle de clases — SmartGrids

El diagrama muestra **solo los nombres de las clases y las relaciones**; aquí va el detalle de cada clase.



---

## TAD (interfaz e implementación)

### `ISmartGrids` — *interfaz*

- Interfaz del TAD: declara todas las operaciones públicas.

**Métodos**

- `+ registrarPlantaSolar(String, String, double, String, String, double, double, int, double) : void`
- `+ registrarPlantaEolica(String, String, double, String, String, double, int, double, double) : void`
- `+ registrarPlantaHidraulica(String, String, double, String, String, double, int, double) : void`
- `+ registrarPlantaTermica(String, String, double, String, String, double, double) : void`
- `+ consultarPlantas() : List<String>`
- `+ capacidadMinimaCuota(String) : double`
- `+ activarPlanta(String, String) : void`
- `+ desactivarPlanta(String, String) : void`
- `+ estaActiva(String) : boolean`
- `+ registrarMonitoreo(String, String, double, int) : void`
- `+ registrarMonitoreo(String, String, double, int, double) : void`
- `+ registrarMonitoreo(String, String, double, int, double, double) : void`
- `+ totalGenerado(String) : double`
- `+ incidenciasPorHora(String) : int[]`
- `+ histogramaCumplimiento(String, String, String) : int[]`
- `+ plantasRenovablesPorFuente() : Map<String, Integer>`
- `+ plantasQueNuncaCumplieronCuota() : List<String>`
- `+ horasSinVelocidadMinimaPorPlantaEolica() : String`
- `+ limpiarMonitoreosSinDatos() : int`
- `+ plantasOrdenadasPorEnergiaGenerada() : List<String>`
- `+ plantasInactivasEn(String) : List<String>`

### `SmartGrids` — *clase*

- **Hereda de:** —
- **Implementa:** `ISmartGrids`
- Implementación del TAD: guarda las plantas y sus monitoreos en mapas indexados por nombre.

**Atributos**

- `- plantas : Map<String, Planta>`
- `- monitoreos : Map<String, Map<String, RegistroMonitoreo>>`
- `- acumuladoEnergiaPorPlanta : Map<String, Double>`

**Métodos**

- `+ SmartGrids()`
- `+ registrarPlantaSolar(String, String, double, String, String, double, double, int, double) : void`
- `+ registrarPlantaEolica(String, String, double, String, String, double, int, double, double) : void`
- `+ registrarPlantaHidraulica(String, String, double, String, String, double, int, double) : void`
- `+ registrarPlantaTermica(String, String, double, String, String, double, double) : void`
- `+ activarPlanta(String, String) : void`
- `+ desactivarPlanta(String, String) : void`
- `+ estaActiva(String) : boolean`
- `+ registrarMonitoreo(String, String, double, int) : void`
- `+ registrarMonitoreo(String, String, double, int, double) : void`
- `+ registrarMonitoreo(String, String, double, int, double, double) : void`
- `+ totalGenerado(String) : double`
- `+ incidenciasPorHora(String) : int[]`
- `+ consultarPlantas() : List<String>`
- `+ histogramaCumplimiento(String, String, String) : int[]`
- `+ plantasRenovablesPorFuente() : Map<String, Integer>`
- `+ plantasQueNuncaCumplieronCuota() : List<String>`
- `+ horasSinVelocidadMinimaPlantaEolica(String) : Map<Integer, Double>`
- `+ horasSinVelocidadMinimaPorPlantaEolica() : String`
- `+ limpiarMonitoreosSinDatos() : int`
- `+ plantasInactivasEn(String) : List<String>`
- `+ plantasOrdenadasPorEnergiaGenerada() : List<String>`
- `+ toString() : String`
- `+ capacidadMinimaCuota(String) : double`
- `- monitoreosDePlantaEnFecha(String, String) : String[]`
- `- plantaPorNombre(String) : Planta`
- `- existeMonitoreoEnEsaHora(String, String) : boolean`
- `- agregarEntradaMonitoreo(String, String, RegistroMonitoreo) : void`
- `- registrarTotalEnergiaGenerada(String, RegistroMonitoreo) : void`
- `- monitoreoValido(String, String, double, int) : void`
- `- listaPlantas() : Planta[]`
- `- nuncaCumplioCuota(Planta) : boolean`
- `- registrosDePlantaEnHora(String, int) : String[]`
- `- cumplioVelocidadMinimaEnHora(String, int) : boolean`
- `- velocidadPromedioMaximaAlcanzadaEnHora(String, int) : double`
- `- formatHora(int) : String`
- `- formatVelocidadViento(double) : String`
- `- formatHorasSinVelocidadMinimaPlantaEolica(String) : String`
- `- monitoreoEstaSinDatos(RegistroMonitoreo) : boolean`
- `- plantaEstuvoInactivaEn(Planta, LocalDateTime) : boolean`

---

## Jerarquía de plantas

### `Planta` — *clase abstracta*

- **Hereda de:** —
- Raíz de la jerarquía de plantas: datos comunes a todas las plantas.

**Atributos**

- `# nombre : String`
- `# direccion : String`
- `# capacidadMaxima : double`
- `# estaActiva : boolean`
- `# fechaHoraPuestaEnFuncionamiento : String`
- `# ultimoCambioDeEstado : String`
- `# periodosDeInactividad : ArrayList<String[]>`
- `# cuotaGeneracion : double`

**Métodos**

- `+ Planta(String, String, double, String)`
- `+ consultarNombre() : String`
- `+ estaActiva() : boolean`
- `+ consultarCuotaGeneracion() : double`
- `+ consultarFechaHoraPuestaEnFuncionamiento() : String`
- `+ periodosDeInactividad() : List<String[]>`
- `+ actualizarEstado(boolean, String) : void`
- `+ consultarUltimoCambioDeEstado() : String`
- `+ abstract cumplioCuota(RegistroMonitoreo) : boolean`
- `+ toStringBasePlanta() : String`
- `+ toString() : String`
- `+ toStringResumido() : String`
- `- argumentosValidos(String, String, double, String) : void`
- `- actualizarPeriodoDeInactividad(String) : void`

### `PlantaRenovable` — *clase abstracta*

- **Hereda de:** `Planta`
- Nivel intermedio de la jerarquía: lo común a las plantas de fuente renovable.

**Atributos**

- `# fuentePrimaria : String`
- `# eficienciaPromedio : double`
- `+ static fuentesRenovables : String[]`

**Métodos**

- `+ PlantaRenovable(String, String, double, String, String, double)`
- `+ consultarFuentePrimaria() : String`
- `+ cumplioCuotaBase(RegistroMonitoreo) : boolean`
- `+ cumplioCuota(RegistroMonitoreo) : boolean`
- `+ toStringBasePlantaRenovable() : String`
- `+ toString() : String`

### `PlantaSolar` — *clase*

- **Hereda de:** `PlantaRenovable`
- Planta renovable de fuente solar.

**Atributos**

- `- superficieCubierta : double`
- `- cantidadPaneles : int`
- `- horasRadiacionDiaria : double`

**Métodos**

- `+ PlantaSolar(String, String, double, String, String, double, double, int, double)`
- `+ cumplioCuota(RegistroMonitoreo) : boolean`
- `+ toString() : String`

### `PlantaEolica` — *clase*

- **Hereda de:** `PlantaRenovable`
- Planta renovable de fuente eólica; además exige una velocidad mínima de viento.

**Atributos**

- `- cantidadAerogeneradores : int`
- `- alturaTorres : double`
- `- velocidadMinimaViento : double`

**Métodos**

- `+ PlantaEolica(String, String, double, String, String, double, int, double, double)`
- `+ consultarVelocidadMinimaViento() : double`
- `+ cumplioVelocidadMinimaViento(RegistroEolica) : boolean`
- `+ cumplioCuota(RegistroMonitoreo) : boolean`
- `+ toString() : String`

### `PlantaHidraulica` — *clase*

- **Hereda de:** `PlantaRenovable`
- Planta renovable de fuente hidráulica.

**Atributos**

- `- cantidadTurbinas : int`
- `- capacidadEmbalse : double`

**Métodos**

- `+ PlantaHidraulica(String, String, double, String, String, double, int, double)`
- `+ cumplioCuota(RegistroMonitoreo) : boolean`
- `+ toString() : String`

### `PlantaTermica` — *clase*

- **Hereda de:** `Planta`
- Planta no renovable: hereda directamente de Planta (no pasa por PlantaRenovable).

**Atributos**

- `- tipoCombustible : String`
- `- objetivoEmisionesCo2PorHora : double`
- `- capacidadAlmacenamientoCombustible : double`

**Métodos**

- `+ PlantaTermica(String, String, double, String, String, double, double)`
- `+ cumplioCuota(RegistroMonitoreo) : boolean`
- `+ toString() : String`

---

## Jerarquía de registros de monitoreo

### `RegistroMonitoreo` — *clase abstracta*

- **Hereda de:** —
- Raíz de la jerarquía de registros de monitoreo.

**Atributos**

- `# nombre : String`
- `# fechaHora : String`
- `# energiaGenerada : double`
- `# incidencias : int`

**Métodos**

- `+ RegistroMonitoreo(String, String, double, int)`
- `+ consultarNombre() : String`
- `+ consultarEnergiaGenerada() : double`
- `+ consultarIncidencias() : int`
- `+ toStringBaseRegistroMonitoreo() : String`
- `+ toString() : String`
- `- argumentosValidos(String, String, double, int) : void`

### `RegistroRenovable` — *clase abstracta*

- **Hereda de:** `RegistroMonitoreo`
- Nivel intermedio de la jerarquía: lo común a los registros de plantas renovables.

**Métodos**

- `+ RegistroRenovable(String, String, double, int)`

### `RegistroSolar` — *clase*

- **Hereda de:** `RegistroRenovable`
- Registro de monitoreo de una planta solar.

**Métodos**

- `+ RegistroSolar(String, String, double, int)`

### `RegistroEolica` — *clase*

- **Hereda de:** `RegistroRenovable`
- Registro de monitoreo de una planta eólica; agrega la velocidad promedio del viento.

**Atributos**

- `- velocidadVientoPromedio : double`

**Métodos**

- `+ RegistroEolica(String, String, double, int, double)`
- `+ consultarVelocidadVientoPromedio() : double`
- `+ toString() : String`
- `- argumentosValidosEolico(double) : void`

### `RegistroHidraulica` — *clase*

- **Hereda de:** `RegistroRenovable`
- Registro de monitoreo de una planta hidráulica.

**Métodos**

- `+ RegistroHidraulica(String, String, double, int)`

### `RegistroTermica` — *clase*

- **Hereda de:** `RegistroMonitoreo`
- Registro no renovable: hereda directamente de RegistroMonitoreo.

**Atributos**

- `- co2Generado : double`
- `- combustibleUsado : double`

**Métodos**

- `+ RegistroTermica(String, String, double, int, double, double)`
- `+ consultarCo2Generado() : double`
- `+ toString() : String`
- `- argumentosValidosTermico(double, double) : void`

---

## Clases de apoyo

### `Utilidades` — *clase abstracta*

- **Hereda de:** —
- Métodos auxiliares compartidos: validación de formato y extracción de fecha y hora.

**Atributos**

- `+ static final LOCALE : Locale`

**Métodos**

- `+ Utilidades()`
- `+ static formatoCorrectoFechaHora(String) : boolean`
- `+ static formatoCorrectoFecha(String) : boolean`
- `+ static extraerFecha(String) : String`
- `+ static extraerHora(String) : String`

### `EntradaNoExisteException` — *clase*

- **Hereda de:** `RuntimeException`
- Se lanza cuando se busca una planta o un monitoreo que no existe.

**Métodos**

- `+ EntradaNoExisteException()`
- `+ EntradaNoExisteException(String)`

### `EntradaRepetidaException` — *clase*

- **Hereda de:** `RuntimeException`
- Se lanza cuando ya hay un monitoreo registrado en esa fecha y hora.

**Métodos**

- `+ EntradaRepetidaException()`
- `+ EntradaRepetidaException(String)`

### `EstadoRepetidoException` — *clase*

- **Hereda de:** `RuntimeException`
- Se lanza al intentar activar o desactivar una planta que ya está en ese estado.

**Métodos**

- `+ EstadoRepetidoException()`
- `+ EstadoRepetidoException(String)`
