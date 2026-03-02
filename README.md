# 🚗 Sistema de Liquidación de Impuestos Vehiculares

Este proyecto es una aplicación de escritorio desarrollada en **Java** que implementa el patrón de diseño **MVC (Modelo-Vista-Controlador)**. Su objetivo es permitir a los usuarios calcular el valor de los impuestos de su automóvil de forma rápida y a las entidades recaudadoras actualizar las tarifas según las regulaciones vigentes.

## 🛠️ Tecnologías Utilizadas
* **Lenguaje:** Java (JDK 8 o superior)
* **Librería Gráfica:** Java Swing (GUI)
* **Patrón de Diseño:** MVC (Separación de lógica, interfaz y control)

## ✨ Características Principales
* **Cálculo de Impuestos:** Basado en el avalúo comercial, año de fabricación y categoría del vehículo.
* **Gestión de Tarifas:** Panel de configuración para actualizar rangos y tasas impositivas en tiempo real.
* **Interfaz Intuitiva:** Validación de campos obligatorios y gestión de errores de formato numérico.
* **Bonificaciones:** Aplicación de descuentos automáticos según el tipo de uso (Particular o Público).

## 📂 Estructura del Proyecto
El código se organiza siguiendo la arquitectura MVC:
1. **Modelo:** Contiene la lógica de negocio (`Vehiculo`, `CalculadoraImpuestos`) y la gestión de datos (`ConfiguracionTarifas`, `TipoUso`).
2. **Vista:** Interfaces gráficas desarrolladas con Swing (`VistaImpuestos`, `DialogoTarifas`).
3. **Controlador:** Gestiona el flujo de datos y los eventos de usuario (`ControladorImpuestos`).

## 🚀 Instrucciones de Ejecución
1. **Clonar el repositorio:**
   ```bash
   git clone git@github.com:Nicovel98/Impuesto_Vehiculo.git
2.  **Crear carpeta de salida y Compilar        archivos**
    ```bash
    mkdir bin && javac -d bin src/**/*.java
3.  **Ejecutar la clase principal**
    ```bash
    java -cp bin Main
