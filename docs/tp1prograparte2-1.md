# Programación II - COM5

# Trabajo Práctico Integrador - Parte 2

**Docentes**

- Caceres, Adrian
- Navarro Prieto, Joaquin

**Integrantes**

- Dragani, Simon
- Lupino, Lucas
- Isas, Emiliano

2026C5

Fecha de entrega: 23/10/2026

---

## Introducción

En el siguiente informe se detalla el diseño y la implementación del sistema de gestión de plantas generadoras SmartGrid.

La interfaz pública se accede a través del objeto SmartGrids y el resto de las entidades son gestionadas por el mismo. Esta versión de la especificación conserva el diseño de la versión anterior e incorpora el registro de los períodos de inactividad de cada planta, el formato del detalle de las plantas existentes, el formato del listado de plantas eólicas con horas sin velocidad mínima del viento, y las funcionalidades de limpieza de monitoreos sin datos, ordenamiento de plantas por energía generada y consulta de plantas inactivas en una fecha y hora.

Se solucionaron cuestiones de cohesión y acoplamiento y se tuvo en cuenta el diseño en términos de la Programación Orientada a Objetos. El sistema está modelado con herencia, polimorfismo, abstracción, sobreescritura, sobrecarga e interfaces, y se utilizaron las herramientas de Tecnologías Java vistas en la materia (StringBuilder, iteradores y foreach) donde su uso resultaba conveniente.

## Diagrama de clases


(insertar detalle acá)

## Especificación

### Objeto SmartGrids

**Datos**

- plantas
- monitoreos
- acumuladoEnergiaPorPlanta

**Operaciones**

_Registro de plantas_

- `registrarPlantaSolar(nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento, fuentePrimaria, eficienciaPromedio, superficieCubierta, cantidadPaneles, horasRadiacionDiaria)`
  // Crea y registra una Planta Solar. Falla si ya existe una planta con ese nombre o si alguno de los datos es inválido.
- `registrarPlantaEolica(nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento, fuentePrimaria, eficienciaPromedio, cantidadAerogeneradores, alturaTorres, velocidadMinimaViento)`
  // Crea y registra una Planta Eólica. Falla si ya existe una planta con ese nombre o si alguno de los datos es inválido.
- `registrarPlantaHidraulica(nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento, fuentePrimaria, eficienciaPromedio, cantidadTurbinas, capacidadEmbalse)`
  // Crea y registra una Planta Hidráulica. Falla si ya existe una planta con ese nombre o si alguno de los datos es inválido.
- `registrarPlantaTermica(nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento, tipoCombustible, objetivoEmisionesCo2PorHora, capacidadAlmacenamientoCombustible)`
  // Crea y registra una Planta Térmica. Falla si ya existe una planta con ese nombre o si alguno de los datos es inválido.

_Consulta de plantas_

- `consultarPlantas()`
  // Devuelve una lista con el detalle de cada planta, respetando el formato
`"{NOMBRE} ({ACTIVA|INACTIVA}): {FECHA_PUESTA_EN_FUNCIONAMIENTO}"`.
Ejemplo: `"Atucha II (ACTIVA): 2014-06-27T09:00:00"`.

_Estado de las plantas_

- `estaActiva(nombre)`
  // Indica si la planta está activa. Si la planta no existe, falla.
- `activarPlanta(nombre, fechaHora)`
  // Activa la planta. Si la planta estaba inactiva, cierra con esa fecha el período de inactividad que estaba abierto.
- `desactivarPlanta(nombre, fechaHora)`
  // Desactiva la planta y abre un nuevo período de inactividad a partir de esa fecha.
- En ambas operaciones la fechaHora debe tener formato válido y no puede ser anterior a la del último cambio de estado de la planta.

_Registro de monitoreos_

- `registrarMonitoreo(nombre, fechaHora, energiaGenerada, incidencias)`
  // Registra el monitoreo hora a hora para una planta genérica, sólo si la planta está activa.
Registra el nombre de la planta, la fecha y hora de monitoreo, la cantidad de energía generada
en esa hora y la cantidad de incidencias generadas en esa hora.
- `registrarMonitoreo(nombre, fechaHora, energiaGenerada, incidencias, velocidadViento)`
  // Registra el monitoreo hora a hora de una planta eólica, sólo si la planta está activa.
Además de los datos anteriores, registra la velocidad del viento promedio en ese período.
- `registrarMonitoreo(nombre, fechaHora, energiaGenerada, incidencias, co2Emitido, combustibleUtilizado)`
  // Registra el monitoreo hora a hora de una planta térmica, sólo si la planta está activa.
Además de los datos anteriores, registra la cantidad de emisiones de CO2 y la cantidad de
combustible utilizado en ese período.
- Las tres sobrecargas fallan si la planta no existe, si la planta está inactiva, si los datos son
  negativos o si ya existe un monitoreo de esa planta en esa fecha y hora.

_Consultas y cálculos_

- `totalGenerado(nombre)`
  // Devuelve el acumulado de energía generada por una planta.
- `capacidadMinimaCuota(nombre)`
  // Devuelve la cuota de generación de la planta.
- `incidenciasPorHora(nombre)`
  // Devuelve un arreglo de 24 posiciones con las incidencias acumuladas en cada hora del día,
sumando todos los monitoreos de la planta en cualquier fecha.
- `histogramaCumplimiento(nombre, fechaDesde, fechaHasta)`
  // Devuelve un histograma por hora con la cantidad de días (entre las dos fechas indicadas)
en los que se cumplió con la cuota en cada hora.
Las dos fechas deben tener formato `"yyyy-MM-dd"` y fechaDesde <= fechaHasta.
- `plantasRenovablesPorFuente()`
  // Devuelve, para cada fuente renovable ("Sol", "Agua", "Viento"), la cantidad de plantas
registradas que la usan.
- `plantasQueNuncaCumplieronCuota()`
  // Devuelve la lista de los nombres de todas las plantas que nunca lograron cumplir con la cuota
de generación. Las plantas sin monitoreos nunca cumplieron la cuota.
- `plantasOrdenadasPorEnergiaGenerada()`
  // Devuelve las plantas ordenadas de mayor a menor energía generada. Cada elemento respeta el
formato `"{NOMBRE_PLANTA}: {TOTAL_GENERADO}"`.
- `horasSinVelocidadMinimaPorPlantaEolica()`
  // Devuelve para cada planta eólica las horas (de 0 a 23) con registros en las que nunca se
alcanzó la velocidad mínima del viento, con el formato detallado en la sección «Definiciones de esta versión de la especificación».
- `limpiarMonitoreosSinDatos()`
  // Elimina todos los registros con energía e incidencias en cero y devuelve la cantidad de
registros borrados.
- `plantasInactivasEn(fechaHora)`
  // Devuelve los nombres de las plantas que estuvieron inactivas en la fecha y hora indicada.
La fechaHora debe tener formato válido.
- `toString()`
  // Devuelve una representación legible del estado interno del sistema.

Además, la clase cuenta con operaciones auxiliares privadas que concentran las validaciones y el recorrido de las estructuras (por ejemplo: `plantaPorNombre`, `monitoreoValido`, `agregarEntradaMonitoreo`, `registrarTotalEnergiaGenerada`, `nuncaCumplioCuota`, `plantaEstuvoInactivaEn`, `monitoreoEstaSinDatos`, `cumplioVelocidadMinimaEnHora`, `formatHorasSinVelocidadMinimaPlantaEolica`).

### Objeto Planta (Abstracto)

**Datos**

- nombre
- direccion
- capacidadMaxima
- estaActiva
- fechaHoraPuestaEnFuncionamiento
- ultimoCambioDeEstado
- periodosDeInactividad
- cuotaGeneracion

**Operaciones**

- `crear(nombre, direccion, fechaHoraPuestaEnFuncionamiento, capacidadMaxima)`
  // Crea una planta en estado Activa (Constructor). El último cambio de estado queda en la fecha
y hora de puesta en funcionamiento.
- `consultarNombre()`
  // Devuelve el nombre de la planta.
- `estaActiva()`
  // Devuelve un bool que indica si la planta se encuentra activa.
- `consultarCuotaGeneracion()`
  // Devuelve la cuota de generación de la planta.
- `consultarFechaHoraPuestaEnFuncionamiento()`
  // Devuelve la fecha y hora de puesta en funcionamiento de la planta.
- `consultarUltimoCambioDeEstado()`
  // Devuelve la fecha y hora del último cambio de estado de la planta.
- `actualizarEstado(activa, fechaHora)`
  // Actualiza el estado operativo de la planta. Al pasar de activa a inactiva abre un período de
inactividad y al pasar de inactiva a activa lo cierra. La fecha debe tener formato válido, ser
mayor o igual a la del último cambio de estado y el nuevo estado debe ser distinto del actual.
- `periodosDeInactividad()`
  // Devuelve la lista de períodos de inactividad de la planta. Cada período es un par
[fechaHoraDeInicio, fechaHoraDeFin].
- `cumplioCuota(RegistroMonitoreo registro)`
  // Indica si la planta cumplió la cuota de generación en el registro indicado (abstracto).
- `toStringBasePlanta()`
  // Devuelve el bloque base de la representación legible de la planta, reutilizado por las subclases.
- `toStringResumido()`
  // Devuelve el detalle resumido de la planta, con el mismo formato que usa `consultarPlantas`.
- `toString()`
  // Devuelve la representación legible de la planta. Cada subclase con datos propios la sobreescribe
encadenando el bloque base con sus datos.

### Objeto PlantaRenovable (Abstracto)

**Datos**

- (Hereda de Planta)
- fuentePrimaria
- eficienciaPromedio

**Operaciones**

- (Hereda de Planta)
- `crear(nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento, fuentePrimaria, eficienciaPromedio)`
  // Crea una planta renovable (Constructor).
- `consultarFuentePrimaria()`
  // Devuelve la fuente primaria de la planta.
- `cumplioCuotaBase(RegistroMonitoreo registro)`
  // Devuelve true si la energía generada en el registro alcanza la cuota de la planta.
- `cumplioCuota(RegistroMonitoreo registro)`
  // Indica si la planta cumplió la cuota de generación en el registro indicado (sobreescribe a Planta).
- `toStringBasePlantaRenovable()`
  // Devuelve el bloque base de la representación legible de una planta renovable.

### Objeto PlantaSolar

**Hereda de PlantaRenovable**

**Datos**

- (Hereda atributos de PlantaRenovable)
- superficieCubierta
- cantidadPaneles
- horasRadiacionDiaria

**Operaciones**

- (Hereda operaciones de PlantaRenovable)
- `crear(nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento, fuentePrimaria, eficienciaPromedio, superficieCubierta, cantidadPaneles, horasRadiacionDiaria)`
  // Crea un objeto Planta Solar (Constructor).
- `cumplioCuota(RegistroMonitoreo registro)`
  // Indica si la planta cumplió la cuota de generación en el registro indicado.
Cuota: capacidadMaxima * eficienciaPromedio * horasRadiacionDiaria / 24.
- `toString()`
  // Devuelve el bloque base de la planta renovable junto con su superficie cubierta, su cantidad de
paneles y sus horas de radiación diarias.

### Objeto PlantaEolica

**Hereda de PlantaRenovable**

**Datos**

- (Hereda atributos de PlantaRenovable)
- cantidadAerogeneradores
- alturaTorres
- velocidadMinimaViento

**Operaciones**

- (Hereda operaciones de PlantaRenovable)
- `crear(nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento, fuentePrimaria, eficienciaPromedio, cantidadAerogeneradores, alturaTorres, velocidadMinimaViento)`
  // Crea un objeto Planta Eólica (Constructor).
- `consultarVelocidadMinimaViento()`
  // Devuelve la velocidad mínima de viento necesaria para el funcionamiento de la planta.
- `cumplioVelocidadMinimaViento(RegistroEolica registro)`
  // Indica si en ese registro la planta alcanzó la velocidad mínima de viento.
- `cumplioCuota(RegistroMonitoreo registro)`
  // Indica si la planta cumplió la cuota de generación en el registro indicado.
Cuota: capacidadMaxima * eficienciaPromedio.
- `toString()`
  // Devuelve el bloque base de la planta renovable junto con su cantidad de aerogeneradores, la
altura de sus torres y su velocidad mínima de viento necesaria.

### Objeto PlantaHidraulica

**Hereda de PlantaRenovable**

**Datos**

- (Hereda atributos de PlantaRenovable)
- cantidadTurbinas
- capacidadEmbalse

**Operaciones**

- (Hereda operaciones de PlantaRenovable)
- `crear(nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento, fuentePrimaria, eficienciaPromedio, cantidadTurbinas, capacidadEmbalse)`
  // Crea un objeto Planta Hidráulica (Constructor).
- `cumplioCuota(RegistroMonitoreo registro)`
  // Indica si la planta cumplió la cuota de generación en el registro indicado.
Cuota: capacidadMaxima * eficienciaPromedio.
- `toString()`
  // Devuelve el bloque base de la planta renovable junto con su cantidad de turbinas y su capacidad
de embalse.

### Objeto PlantaTermica

**Hereda de Planta**

**Datos**

- (Hereda atributos de Planta)
- tipoCombustible
- objetivoEmisionesCo2PorHora
- capacidadAlmacenamientoCombustible

**Operaciones**

- (Hereda operaciones de Planta)
- `crear(nombre, direccion, capacidadMaxima, fechaHoraPuestaEnFuncionamiento, tipoCombustible, objetivoEmisionesCo2PorHora, capacidadAlmacenamientoCombustible)`
  // Crea un objeto Planta Térmica (Constructor).
- `cumplioCuota(RegistroMonitoreo registro)`
  // Indica si la planta cumplió la cuota de generación en el registro indicado. Cumple si la energía
generada alcanza la cuota (capacidadMaxima / 2) y las emisiones de CO2 son menores que el
objetivo de emisiones por hora de la planta.
- `toString()`
  // Devuelve el bloque base de la planta junto con su tipo de combustible, su objetivo de emisiones de
CO2 por hora y su capacidad de almacenamiento de combustible.

### Objeto RegistroMonitoreo (Abstracto)

**Datos**

- nombre
- fechaHora
- energiaGenerada
- incidencias

**Operaciones**

- `crear(nombre, fechaHora, energiaGenerada, incidencias)`
  // Crea un registro de monitoreo (Constructor). La fecha y hora debe tener formato válido.
- `consultarNombre()`
  // Devuelve el nombre de la planta.
- `consultarEnergiaGenerada()`
  // Devuelve la energía producida en ese período.
- `consultarIncidencias()`
  // Devuelve la cantidad de incidencias registradas.
- `toStringBaseRegistroMonitoreo()`
  // Devuelve el bloque base de la representación legible del registro.
- `toString()`
  // Devuelve la representación legible del registro. Las subclases con datos propios la sobreescriben.

### Objeto RegistroRenovable (Abstracto)

**Hereda de RegistroMonitoreo**

**Datos**

- (Hereda atributos de RegistroMonitoreo)

**Operaciones**

- (Hereda operaciones de RegistroMonitoreo)

### Objeto RegistroSolar y Objeto RegistroHidraulica

**Heredan de RegistroRenovable**

**Datos**

- (Hereda atributos de RegistroRenovable)

**Operaciones**

- (Hereda operaciones de RegistroRenovable)

### Objeto RegistroEolica

**Hereda de RegistroRenovable**

**Datos**

- (Hereda atributos de RegistroRenovable)
- velocidadVientoPromedio

**Operaciones**

- (Hereda operaciones de RegistroRenovable)
- `crear(nombre, fechaHora, energiaGenerada, incidencias, velocidadVientoPromedio)`
  // Crea un registro de monitoreo de una planta eólica (Constructor).
- `consultarVelocidadVientoPromedio()`
  // Devuelve la velocidad promedio del viento durante el período de monitoreo.
- `toString()`
  // Devuelve el bloque base del registro junto con la velocidad promedio del viento.

### Objeto RegistroTermica

**Hereda de RegistroMonitoreo**

**Datos**

- (Hereda atributos de RegistroMonitoreo)
- CO2Generado
- combustibleUsado

**Operaciones**

- (Hereda operaciones de RegistroMonitoreo)
- `crear(nombre, fechaHora, energiaGenerada, incidencias, CO2Generado, combustibleUsado)`
  // Crea un registro de monitoreo de una planta térmica (Constructor).
- `consultarCo2Generado()`
  // Devuelve la cantidad de CO2 generado en esa hora.
- `toString()`
  // Devuelve el bloque base del registro junto con el CO2 generado y el combustible usado.

### Objeto Utilidades (Abstracto)

**Operaciones**

- `formatoCorrectoFechaHora(fechaHora)`
  // Devuelve true si el string recibido tiene formato válido de fecha y hora. Si es null, devuelve false.
- `formatoCorrectoFecha(fecha)`
  // Devuelve true si el string recibido tiene formato válido de fecha. Si es null, devuelve false.
- `extraerFecha(fechaHora)` / `extraerHora(fechaHora)`
  // Devuelven la parte de fecha y la parte de hora de un string con formato de fecha y hora.

### Excepciones

- `EntradaNoExisteException`: se lanza cuando se consulta u opera sobre una planta inexistente.
- `EntradaRepetidaException`: se lanza cuando se intenta registrar un monitoreo en una fecha y hora en la
  que ya existe un monitoreo de esa planta.
- `EstadoRepetidoException`: se lanza cuando se intenta cambiar el estado de una planta al mismo estado
  que ya tenía.
- El resto de las validaciones (formato de fecha inválido, datos negativos, nombre de planta duplicado,
  planta inactiva al registrar un monitoreo, rango de fechas invertido, registro de un tipo distinto al
  de la planta) lanzan `IllegalArgumentException`.

## Definiciones de esta versión de la especificación

Las siguientes definiciones son las que esta versión de la especificación agrega o precisa respecto de
la versión anterior; el resto de las clases y operaciones mantiene el comportamiento ya especificado.

- **Períodos de inactividad:** cada planta conoce todos los momentos en los que estuvo inactiva. Al
  desactivar una planta se abre un período con la fecha del cambio y al volver a activarla se cierra con
  la fecha de la reactivación; mientras la planta sigue inactiva, el período permanece abierto. Los
  períodos se guardan en `periodosDeInactividad`, se consultan desde `Planta` y son la base de
  `SmartGrids.plantasInactivasEn`.
- **Registro y consulta de plantas:** el registro se realiza con una operación por tipo de planta, y
  `consultarPlantas` devuelve el detalle de cada planta registrada con el formato
  `"{NOMBRE} ({ACTIVA|INACTIVA}): {FECHA_PUESTA_EN_FUNCIONAMIENTO}"`.
- **Histograma de cumplimiento:** `histogramaCumplimiento` cuantifica la cantidad de días, entre las dos
  fechas indicadas, en que la planta cumplió la cuota para cada hora.
- **Horas sin velocidad mínima del viento:** `horasSinVelocidadMinimaPorPlantaEolica` devuelve un string
  con el listado de las plantas eólicas que tienen monitoreos, encabezado por
  `"Plantas Eolicas: Horas con poco viento"`, y debajo de cada planta (con su velocidad mínima de viento
  necesaria en `m/s`) una línea por cada hora en la que nunca se alcanzó esa velocidad, con la hora y la
  velocidad registrada.
- **Limpieza de monitoreos sin datos:** `limpiarMonitoreosSinDatos` elimina los registros con energía e
  incidencias en cero y devuelve la cantidad de registros borrados.
- **Ordenamiento por energía generada:** `plantasOrdenadasPorEnergiaGenerada` devuelve las plantas
  ordenadas de mayor a menor energía generada, con el formato `"{NOMBRE_PLANTA}: {TOTAL_GENERADO}"`.
- **Plantas inactivas:** `plantasInactivasEn` devuelve los nombres de las plantas que estuvieron
  inactivas en la fecha y hora indicada.
## Interfaz Pública (Objeto SmartGrids)

void registrarPlantaSolar(String nombre, String direccion, double capacidadMaxima,
        String fechaHoraPuestaEnFuncionamiento, String fuentePrimaria, double eficienciaPromedio,
        double superficieCubierta, int cantidadPaneles, double horasRadiacionDiaria)
// Crea y registra en el gestor una Planta Solar.

void registrarPlantaEolica(String nombre, String direccion, double capacidadMaxima,
        String fechaHoraPuestaEnFuncionamiento, String fuentePrimaria, double eficienciaPromedio,
        int cantidadAerogeneradores, double alturaTorres, double velocidadMinimaViento)
// Crea y registra en el gestor una Planta Eólica.

void registrarPlantaHidraulica(String nombre, String direccion, double capacidadMaxima,
        String fechaHoraPuestaEnFuncionamiento, String fuentePrimaria, double eficienciaPromedio,
        int cantidadTurbinas, double capacidadEmbalse)
// Crea y registra en el gestor una Planta Hidráulica.

void registrarPlantaTermica(String nombre, String direccion, double capacidadMaxima,
        String fechaHoraPuestaEnFuncionamiento, String tipoCombustible, double objetivoEmisionesCo2PorHora,
        double capacidadAlmacenamientoCombustible)
// Crea y registra en el gestor una Planta Térmica.

List<String> consultarPlantas()
// Devuelve una lista con el detalle de cada planta.

void activarPlanta(String nombre, String fechaHora)
// Activa una planta.

void desactivarPlanta(String nombre, String fechaHora)
// Desactiva una planta.

boolean estaActiva(String nombre)
// Indica si una planta está activa.

void registrarMonitoreo(String nombre, String fechaHora, double energiaGenerada, int incidencias)
// Registra el monitoreo hora a hora para una planta genérica sólo si la planta está activa.

void registrarMonitoreo(String nombre, String fechaHora, double energiaGenerada, int incidencias,
        double velocidadViento)
// Registra el monitoreo hora a hora de una planta eólica, sólo si la planta está activa.

void registrarMonitoreo(String nombre, String fechaHora, double energiaGenerada, int incidencias,
        double co2Emitido, double combustibleUtilizado)
// Registra el monitoreo hora a hora de una planta térmica, sólo si la planta está activa.

double totalGenerado(String nombre)
// Devuelve el acumulado de energía generada por una planta.

double capacidadMinimaCuota(String nombre)
// Devuelve la cuota de generación de la planta.

int[] incidenciasPorHora(String nombre)
// Devuelve las incidencias acumuladas por hora de una planta.

int[] histogramaCumplimiento(String nombre, String fechaDesde, String fechaHasta)
// Devuelve un histograma por hora con la cantidad de días en los que se cumplió con la cuota en cada hora.

Map<String, Integer> plantasRenovablesPorFuente()
// Devuelve la cantidad de plantas que hay por tipo de fuente renovable.

List<String> plantasQueNuncaCumplieronCuota()
// Devuelve la lista de los nombres de todas las plantas que nunca lograron cumplir con la cuota de generación.

String horasSinVelocidadMinimaPorPlantaEolica()
// Devuelve para cada planta eólica las horas (de 0 a 23) con registros en las que nunca se alcanzó
la velocidad mínima del viento.

int limpiarMonitoreosSinDatos()
// Elimina todos los registros con energía e incidencias en cero. Devuelve la cantidad de registros borrados.

List<String> plantasOrdenadasPorEnergiaGenerada()
// Devuelve las plantas ordenadas de mayor a menor energía generada.

List<String> plantasInactivasEn(String fechaHora)
// Devuelve los nombres de las plantas inactivas en la fecha y hora indicada.


## Estructuras de Datos

**Objeto SmartGrids**

- Diccionario `<string, Planta>` **plantas** (LinkedHashMap)
- Diccionario `<string, Diccionario <string, RegistroMonitoreo>>` **monitoreos** (LinkedHashMap de LinkedHashMap)
- Diccionario `<string, double>` **acumuladoEnergiaPorPlanta** (LinkedHashMap)
- `periodosDeInactividad` de cada planta: lista de arreglos `<string, string>`

**Justificación de la elección**

- Los diccionarios permiten resolver las operaciones centrales en tiempo constante: registrar una planta,
  activarla o desactivarla, registrar un monitoreo y consultar el estado de una planta se
  resuelven con una búsqueda o una inserción por clave.
- El diccionario de monitoreos está indexado por la **fecha y hora completa** del monitoreo. Esto hace
  que la detección de un monitoreo repetido sea O(1) y, al mismo tiempo, garantice el IREP de que no
  existen dos monitoreos de una misma planta en la misma fecha y hora.
- El diccionario de monitoreos está anidado dentro del diccionario de plantas, de modo que todas las
  consultas que trabajan sobre una planta (histograma, incidencias por hora, limpieza de registros)
  recorren únicamente los registros de esa planta y no los de toda la red.
- El acumulado de energía por planta se mantiene actualizado en cada registro de monitoreo, por lo que
  `totalGenerado` y el ordenamiento por energía generada no necesitan recorrer los registros: se resuelven con
  las plantas registradas y el acumulado almacenado.
- `LinkedHashMap` conserva el orden de inserción, por lo que las listas de salida respetan el orden en
  que se registraron las plantas.

## Herramientas de Tecnologías Java utilizadas

### StringBuilder

Su uso se basa en la necesidad de modificar el string en un bucle, donde la concatenación encadenada
genera objetos intermedios innecesarios. Se utiliza en tres lugares, todos dentro de `SmartGrids`:

- `horasSinVelocidadMinimaPorPlantaEolica()`: recorre todas las plantas y acumula el listado de horas sin velocidad mínima del viento.
- `formatHorasSinVelocidadMinimaPlantaEolica(nombrePlanta)`: acumula el bloque de una planta eólica, con
  un encabezado y una línea por cada hora en la que nunca se alcanzó la velocidad mínima.
- `toString()`: acumula el encabezado y el detalle de todas las plantas, junto con el recuento final.

### Iteradores y Foreach

- **Foreach:** se utiliza en la mayoría de los recorridos de colecciones del sistema, por ejemplo sobre
  las claves del diccionario de plantas (`for (String nombre : this.plantas.keySet())`) en
  `plantasRenovablesPorFuente`, `horasSinVelocidadMinimaPorPlantaEolica` y `toString`, sobre los
  registros de una planta en `histogramaCumplimiento`, `incidenciasPorHora` y `nuncaCumplioCuota`, y
  sobre los períodos de inactividad en `plantaEstuvoInactivaEn`.
- **Iterador explícito:** en `limpiarMonitoreosSinDatos` se recorre el diccionario de monitoreos con un
  `Iterator<RegistroMonitoreo>` y se eliminan los registros sin datos con `it.remove()`. Es el único
  recorrido en el que se eliminan elementos de la colección que se está recorriendo: con un foreach la
  colección quedaría modificada durante la iteración y se produciría una `ConcurrentModificationException`.

## Herencia, polimorfismo y abstracción

### Herencia y clases abstractas

El sistema tiene dos jerarquías, ambas con tres niveles de profundidad:

- **Plantas:** `Planta` (abstracta) → `PlantaRenovable` (abstracta) → `PlantaSolar`, `PlantaEolica` y
  `PlantaHidraulica`. `PlantaTermica` hereda de `Planta`, ya que las plantas térmicas no son renovables
  y no comparten la fuente primaria ni la eficiencia promedio.
- **Registros de monitoreo:** `RegistroMonitoreo` (abstracta) → `RegistroRenovable` (abstracta) →
  `RegistroSolar`, `RegistroEolica` y `RegistroHidraulica`; `RegistroTermica` hereda de `RegistroMonitoreo`.

`Planta`, `PlantaRenovable`, `RegistroMonitoreo` y `RegistroRenovable` son abstractas porque no existen
instancias suyas en el sistema: sólo se instancian las plantas y los registros de un tipo concreto.
`Planta` y `PlantaRenovable` declaran el método abstracto `cumplioCuota`, que obliga a cada subclase a
definir su propia forma de calcular la cuota. `Utilidades` también es abstracta: sólo agrupa métodos
estáticos y no se instancia.

### Polimorfismo

El cálculo de la cuota se invoca de forma polimórfica: `SmartGrids` recorre objetos `Planta` (o
`RegistroMonitoreo`) y llama a `planta.cumplioCuota(registro)` sin preguntar de qué tipo concreto se
trata. En tiempo de ejecución se ejecuta la versión de la subclase correspondiente:

- `PlantaSolar`: la energía del registro alcanza `capacidadMaxima * eficienciaPromedio * horasRadiacionDiaria / 24`.
- `PlantaEolica` y `PlantaHidraulica`: delegan en el método heredado `cumplioCuotaBase`, que compara la
  energía generada con `capacidadMaxima * eficienciaPromedio`.
- `PlantaTermica`: además de comparar la energía con `capacidadMaxima / 2`, exige que el CO2 generado sea
  menor que el objetivo de emisiones por hora de la planta.

Este polimorfismo es el que permite que `histogramaCumplimiento`, `plantasQueNuncaCumplieronCuota` y
`capacidadMinimaCuota` funcionen igual para los cuatro tipos de planta.

En los casos en los que el tipo del registro importa (`PlantaTermica`), el objeto se recibe como
`RegistroMonitoreo` y se valida el tipo con `instanceof` antes de usarlo.

### Sobreescritura

Cada subclase redefine el comportamiento que hereda: `cumplioCuota` en las cuatro clases de planta,
`consultarVelocidadMinimaViento` y `cumplioVelocidadMinimaViento` en `PlantaEolica`,
`consultarVelocidadVientoPromedio` en `RegistroEolica`, `consultarCo2Generado` en `RegistroTermica` y
los `toString` que agregan los datos propios de cada tipo. Todos los métodos sobreescritos llevan la
anotación `@Override`.

### Sobrecarga

`registrarMonitoreo` está sobrecargado tres veces en `SmartGrids`, con la misma información básica
(nombre, fecha y hora, energía e incidencias) y los datos adicionales que corresponden al tipo de planta:
sin datos extra para una planta genérica, con la velocidad del viento para una planta eólica y con el CO2
emitido y el combustible utilizado para una planta térmica. Cada versión valida sus propios datos y
construye el registro del tipo correspondiente.

### Interfaces

`SmartGrids` implementa la interfaz `ISmartGrids`, que no fue modificada. La
interfaz declara las operaciones públicas del sistema y cada método está implementado en la clase
principal respetando su contrato, incluidas las validaciones que el contrato indica.

## IREP

### Objeto SmartGrids

- plantas != null
- monitoreos != null
- acumuladoEnergiaPorPlanta != null
- ninguna key string en ningún diccionario puede ser nula o vacía.
- para todo RegistroMonitoreo en la red, energiaGenerada >= 0 e incidencias >= 0.
- para todo RegistroMonitoreo en la red, fechaHora tiene formato válido de fecha y hora.
- para todo RegistroMonitoreo en la red, fechaHora >= fechaHoraPuestaEnFuncionamiento de su planta.
- no existen dos monitoreos de una misma planta en la misma fecha y hora.
- las plantas se registran con nombre único.
- para todo Planta en la red, capacidadMinimaCuota > 0.

### Objeto Planta (abstracto)

- nombre != null && !nombre.trim().isEmpty()
- direccion != null
- capacidadMaxima > 0
- fechaHoraPuestaEnFuncionamiento tiene formato válido de fecha y hora
- cuotaGeneracion > 0
- ultimoCambioDeEstado tiene formato válido de fecha y hora
- ultimoCambioDeEstado >= fechaHoraPuestaEnFuncionamiento
- en cada periodo de periodosDeInactividad: inicio <= fin y ambos con formato válido de fecha y hora
  (se admite inicio == fin: dos cambios de estado en el mismo instante dejan un periodo de largo cero,
  pero nunca un periodo invertido)

### Objeto PlantaRenovable (abstracto)

- (incluye los IREPs de Planta)
- fuentePrimaria != null
- fuentePrimaria in { "Sol", "Agua", "Viento" }
- eficienciaPromedio >= 0

### Objeto PlantaSolar

- (incluye los IREPs de PlantaRenovable)
- superficieCubierta > 0
- cantidadPaneles > 0
- horasRadiacionDiaria >= 0
- cuotaGeneracion = capacidadMaxima * eficienciaPromedio * horasRadiacionDiaria / 24

### Objeto PlantaEolica

- (incluye los IREPs de PlantaRenovable)
- cantidadAerogeneradores > 0
- alturaTorres > 0
- velocidadMinimaViento > 0
- cuotaGeneracion = capacidadMaxima * eficienciaPromedio

### Objeto PlantaHidraulica

- (incluye los IREPs de PlantaRenovable)
- cantidadTurbinas > 0
- capacidadEmbalse > 0
- cuotaGeneracion = capacidadMaxima * eficienciaPromedio

### Objeto PlantaTermica

- (incluye los IREPs de Planta)
- tipoCombustible != null
- objetivoEmisionesCo2PorHora >= 0
- capacidadAlmacenamientoCombustible > 0
- cuotaGeneracion = capacidadMaxima / 2

### Objeto RegistroMonitoreo (abstracto)

- nombre != null && !nombre.trim().isEmpty()
- fechaHora != null && fechaHora tiene formato válido de fecha y hora
- energiaGenerada >= 0
- incidencias >= 0

### Objeto RegistroSolar

- (incluye los IREPs de RegistroMonitoreo)

### Objeto RegistroEolica

- (incluye los IREPs de RegistroMonitoreo)
- velocidadVientoPromedio > 0

### Objeto RegistroHidraulica

- (incluye los IREPs de RegistroMonitoreo)

### Objeto RegistroTermica

- (incluye los IREPs de RegistroMonitoreo)
- CO2Generado >= 0
- combustibleUsado >= 0

### Validaciones agregadas en métodos (no constructores)

- `Planta.actualizarEstado`: fechaHora tiene formato válido de fecha y hora, y
  fechaHora >= ultimoCambioDeEstado (si es anterior, lanza IllegalArgumentException sin modificar el estado).
- `SmartGrids.registrarMonitoreo` (las 3 sobrecargas): energiaGenerada >= 0, incidencias >= 0,
  fechaHora tiene formato válido de fecha y hora. (Las validaciones específicas del registro,
  ej. velocidadVientoPromedio > 0, corren en el constructor del Registro correspondiente.)
- `SmartGrids.histogramaCumplimiento`: fechaDesde y fechaHasta tienen formato válido de fecha
  ("yyyy-MM-dd") y fechaDesde <= fechaHasta.
- `SmartGrids.plantasInactivasEn`: fechaHora tiene formato válido de fecha y hora.

Todas las validaciones lanzan IllegalArgumentException. Los mensajes de las validaciones de
formulario empiezan con "Error."; los de estado repetido y monitoreo duplicado tienen mensaje propio.

## Análisis de complejidad

Se analiza la complejidad del método `histogramaCumplimiento`, que devuelve un arreglo de 24 posiciones
con la cantidad de días en que se cumplió la cuota en cada hora, entre dos fechas indicadas. Se pega el
código de todas las funciones que intervienen en el cálculo.

```java
// SmartGrids.java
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
        RegistroMonitoreo registro = monitoreosPlanta.get(fechaHora);
        //la parseo
        LocalDateTime fechaHoraRegistro = LocalDateTime.parse(fechaHora);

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

// SmartGrids.java
private Planta plantaPorNombre(String nombre) throws EntradaNoExisteException {

    Planta planta = this.plantas.get(nombre);
    if (planta == null) {
        throw new EntradaNoExisteException("Error. La planta no existe.");
    } else {
        return planta;
    }
}

// Utilidades.java
public static boolean formatoCorrectoFecha(String fecha) {
    if (fecha == null) {
        return false;
    }

    try {
        LocalDate.parse(fecha);
        return true;
    } catch (DateTimeParseException e) {
        return false;
    }
}

// Planta.java
// Devuelve true si la planta cumplió con la cuota de generación.
public abstract boolean cumplioCuota(RegistroMonitoreo registro);

// PlantaRenovable.java
// Si el registro no es de una planta renovable, lanza IllegalArgumentException.
public boolean cumplioCuotaBase(RegistroMonitoreo registro) {
    if (!(registro instanceof RegistroRenovable)) {
        throw new IllegalArgumentException("Error. El registro debe ser de Planta Renovable.");
    }
    return registro.consultarEnergiaGenerada() >= this.cuotaGeneracion;
}

// PlantaEolica.java
// Cuota de generación: capacidadMaxima * eficienciaPromedio
@Override
public boolean cumplioCuota(RegistroMonitoreo registro) {

    if (!(registro instanceof RegistroEolica)) {
        throw new IllegalArgumentException("Error. El registro debe ser de Planta Eolica.");
    }

    return this.cumplioCuotaBase(registro);
}

// PlantaTermica.java
// Cumple si energiaGenerada >= cuotaGeneracion && co2Generado < objetivo de emisiones de CO2
@Override
public boolean cumplioCuota(RegistroMonitoreo registro) {

    if ((registro == null) || !(registro instanceof RegistroTermica)) {
        throw new IllegalArgumentException("Error. El registro debe ser de Planta Termica.");
    }

    RegistroTermica registroTermica = (RegistroTermica) registro;

    boolean generoSuficiente = registroTermica.consultarEnergiaGenerada() >= this.cuotaGeneracion;
    boolean co2MenorQueObjetivo = registroTermica.consultarCo2Generado() < this.objetivoEmisionesCo2PorHora;

    return generoSuficiente && co2MenorQueObjetivo;
}
```

Las implementaciones de `cumplioCuota` en `PlantaSolar` y `PlantaHidraulica` tienen la misma forma que
las anteriores: comparan la energía del registro con la cuota de la planta, sin recorrer ninguna
colección.

### Complejidad lograda

Sea **n** la cantidad de registros de monitoreo de la planta consultada, es decir el tamaño del
diccionario `monitoreos.get(nombrePlanta)`.

**Costo de las operaciones elementales**

Todas las operaciones que se ejecutan dentro del bucle son de orden constante, porque no dependen de n:

| Operación | Orden |
| --- | --- |
| `this.plantas.get(nombre)` / `monitoreos.containsKey(nombre)` (diccionario) | O(1) |
| `Utilidades.formatoCorrectoFecha` y `LocalDate.parse` (string de longitud fija) | O(1) |
| `monitoreosPlanta.get(fechaHora)` (diccionario) | O(1) |
| `LocalDateTime.parse(fechaHora)` (`"yyyy-MM-ddTHH:mm:ss"`, longitud fija) | O(1) |
| `fechaHoraRegistro.toLocalDate()`, `getHour()`, `fecha.isBefore(inicio)`, `fecha.isAfter(fin)` | O(1) |
| `planta.cumplioCuota(registro)` (comparaciones entre números y un `instanceof`) | O(1) |
| `histograma[hora]++` (arreglo de 24 posiciones) | O(1) |

**Álgebra de Órdenes**

Primero se calcula el costo del cuerpo del bucle. Como es una suma de una cantidad constante de
operaciones constantes, el orden lo determina el término de mayor crecimiento:

```
O(1) + O(1) + O(1) + O(1) + O(1) + O(1)  =  O(1)
```

El bucle recorre las n claves del diccionario de la planta, ejecutando ese cuerpo en cada iteración.
Multiplicar un costo constante por una cantidad de iteraciones que depende de n da:

```
n * O(1)  =  O(n)
```

El resto del método son operaciones constantes que se ejecutan una sola vez (búsqueda de la planta,
validación y parseo de las dos fechas, creación del arreglo de 24 posiciones, consulta de existencia
del diccionario). Entonces el costo total del método es:

```
T(n)  =  O(1) + O(1) + O(1) + n * O(1)
      =  O(1) + O(n)
      =  O(n)
```

Reglas utilizadas: la suma de dos órdenes está dominada por el de mayor crecimiento
(`O(f) + O(g) = O(max(f, g))`), las constantes multiplicativas se descartan
(`k * O(f) = O(f)`) y una cantidad fija de operaciones constantes es `O(1)`.

**Conclusión**

El método tiene complejidad temporal **O(n)**, donde n es la cantidad de monitoreos de la planta
consultada, y complejidad espacial **O(1)** adicional, ya que el único espacio extra es el arreglo de
24 posiciones, cuyo tamaño no depende de n. Como el bucle siempre recorre todos los registros de la
planta, el mejor y el peor caso coinciden en O(n).

## Salida del sistema

El `toString` de la clase principal muestra el estado interno de una forma legible: un encabezado, el
detalle de cada planta registrada (con su detalle resumido) y el recuento total de plantas.

```text
 ########## SMARTGRIDS ############

 PLANTAS:

Atucha II (ACTIVA): 2014-06-27T09:00:00
Parque Patagonia (ACTIVA): 2019-03-15T08:00:00

 Recuento de plantas: 2
```

Los TADs también implementan su propio `toString`, que encadena los datos heredados con los propios del
tipo. Por ejemplo, el de una planta eólica:

```text
 Planta: Parque Patagonia

[ Puesta en funcionamiento: 2019-03-15T08:00:00
  Direccion: Ruta 40
  Estado: Activa
  Capacidad máxima: 800.0

  Fuente primaria: Viento
  Eficiencia promedio: 0.8
  Cantidad de aerogeneradores: 4
  Altura de torres: 80.0
  Velocidad mínima del viento necesaria: 5.0 ]
```

Para lograrlo, cada clase define un método con el bloque base de su representación
(`toStringBasePlanta`, `toStringBasePlantaRenovable`, `toStringBaseRegistroMonitoreo`) y las subclases
que tienen datos propios lo reutilizan y agregan sus datos: `PlantaSolar` agrega la superficie cubierta,
la cantidad de paneles y las horas de radiación diarias; `PlantaEolica` agrega la cantidad de
aerogeneradores, la altura de las torres y la velocidad mínima de viento; `PlantaHidraulica` agrega la
cantidad de turbinas y la capacidad de embalse; `RegistroEolica` agrega la velocidad promedio del viento
y `RegistroTermica` el CO2 generado y el combustible usado; `PlantaTermica` el tipo de combustible,
el objetivo de emisiones de CO2 por hora y la capacidad de almacenamiento de combustible. Los
registros solar e hidráulico reutilizan el bloque base de `RegistroMonitoreo`.

## Diseños descartados

Durante el desarrollo se consideraron distintas alternativas de diseño que finalmente fueron
descartadas:

- **Utilizar una clase RegistroMonitoreo concreta en lugar de una clase abstracta:** inicialmente se
  consideró que todos los monitoreos fueran instancias de una única clase. Se descartó porque el cálculo
  de `cumplioCuota()` depende del tipo de planta y algunos registros requieren información adicional,
  como la velocidad del viento o el combustible utilizado.
- **Usar herencia también para las plantas hidráulicas y térmicas desde una clase intermedia
  PlantaRenovable / PlantaNoRenovable:** se evaluó agrupar todas las plantas bajo dos clases intermedias
  según si la fuente era renovable o no. Se descartó la clase intermedia de plantas no renovables porque
  con una sola planta no renovable no aportaba responsabilidades suficientemente diferentes y agregaba
  un nivel de herencia innecesario. Finalmente se mantuvo la clase intermedia `PlantaRenovable`, que sí
  comparte la fuente primaria, la eficiencia promedio y el cálculo base de la cuota.
- **Almacenar los monitoreos directamente dentro de cada Planta:** inicialmente se consideró que cada
  planta mantuviera sus propios registros de monitoreo. Se descartó y se decidió centralizar esta
  información en SmartGrids, utilizando un diccionario de plantas y otro diccionario de monitoreos
  asociado a cada planta. Esto permite que SmartGrids gestione de forma centralizada las consultas y
  operaciones sobre la red.
- **Indexar los monitoreos por fecha y hora de forma global:** se evaluó una única colección de
  monitoreos para toda la red. Se descartó porque cada consulta habría tenido que recorrer los registros
  de todas las plantas para filtrar los de una sola.
