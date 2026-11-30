# ⚡ Energy Plant Manager (SmartGrids)

Sistema backend desarrollado en **Java** para la administración, monitoreo y gestión operativa de redes eléctricas inteligentes (*Smart Grids*) y centrales generadoras de energía.

## 🚀 Características Principales
* **Gestión de Centrales Energéticas:** Modelado mediante herencia y polimorfismo de distintos tipos de plantas (`PlantaTermica`, `PlantaRenovable`, `PlantaSolar`, `PlantaEolica` y `PlantaHidraulica`).
* **Sistema de Monitoreo y Registros:** Seguimiento detallado del rendimiento y estado operativo de cada central (`RegistroMonitoreo`, `RegistroTermica`, `RegistroEolica`, `RegistroSolar`, `RegistroHidraulica`).
* **Validación y Manejo de Errores:** Implementación de excepciones personalizadas (`EntradaNoExisteException`, `EntradaRepetidaException`, `EstadoRepetidoException`) para garantizar la integridad de los datos.
* **Pruebas Automatizadas:** Suite de tests unitarios (`SmartGridsTest.java`) para verificar la lógica de negocio y el cumplimiento de contratos de la interfaz `ISmartGrids`.

## 🛠️ Tecnologías y Conceptos Aplicados
* **Lenguaje:** Java (JDK)
* **Paradigma:** Programación Orientada a Objetos (Interfaces, Clases Abstractas, Herencia, Polimorfismo y Encapsulamiento).
* **Calidad de Software:** JUnit para testing unitario y diseño basado en invariantes de representación.
* **Control de Versiones:** Git & GitHub.

## 📐 Arquitectura y Diagrama de Clases
El diseño del sistema está documentado dentro de la carpeta `/docs`, incluyendo el informe técnico completo y el diagrama UML de clases:

![Diagrama de Clases](docs/diagrama-clases.png)

## ⚙️ Cómo ejecutarlo
1. Clonar el repositorio:
   ```bash
   git clone [https://github.com/Lucaelcapo876/energy-plant-manager.git](https://github.com/Lucaelcapo876/energy-plant-manager.git)
