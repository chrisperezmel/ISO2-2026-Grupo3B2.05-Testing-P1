# ISO2-2026-Grupo3B2.05-Testing-P1

Problema 1 del segundo trabajo de teoría de Ingeniería del Software II (curso 2026/27): cálculo de tarifas de aparcamiento.

## Descripción

Proyecto Maven organizado bajo el paquete `esi.uclm.iso2.aparcamiento` con las clases `Principal`, `dominio.CalculadoraTarifa`, `ui.IUConsola` y las excepciones personalizadas `excepciones.ValorNuloException`, `excepciones.HorasIncoherentesException` y `excepciones.FormatoFechaException`. A partir de la fecha y hora de entrada y salida, `CalculadoraTarifa.calcularTarifa(entrada, salida)` calcula el importe aplicando los tramos gratuitos, tarifas por minuto, topes diarios y estancias multidía, lanzando las excepciones correspondientes ante valores nulos o intervalos incoherentes.

## Estructura

- `src/main/java/esi/uclm/iso2/aparcamiento/Principal.java`: punto de entrada y coordinación del flujo por consola.
- `src/main/java/esi/uclm/iso2/aparcamiento/dominio/CalculadoraTarifa.java`: lógica de cálculo de tarifas y topes.
- `src/main/java/esi/uclm/iso2/aparcamiento/ui/IUConsola.java`: lectura y escritura por consola con formato `dd/MM/yyyy HH:mm`.
- `src/main/java/esi/uclm/iso2/aparcamiento/excepciones/`: excepciones del dominio (`ValorNuloException`, `HorasIncoherentesException`, `FormatoFechaException`).
- `src/test/java/`: pruebas JUnit 5 unitarias, por criterios, parametrizadas con CSV, consola/principal y excepciones.
- `src/test/resources/casos/`: ficheros CSV de casos de prueba (`each_use.csv`, `pairwise.csv`, `decisiones.csv`, `mcdc.csv`).
- `docs/`: documentación y material del problema.

## Requisitos

- Java 17 (el proyecto se compila con `release 17`)
- Maven 3.x

## Uso

    mvn clean compile
    mvn test

## Reparto de pasos

| Paso | Descripción | Pareja |
|---|---|---|
| 1 | Implementación del programa | *(Por confirmar en la documentación de P1)* |
| 2 | Ejercicio teórico (casos de prueba) | *(Por confirmar en la documentación de P1)* |
| 3 | Implementación de las pruebas JUnit | *(Por confirmar en la documentación de P1)* |

## Pruebas JUnit del Problema 1 (cálculo de tarifas de aparcamiento), implementadas a partir de los criterios y casos de prueba. Código en la rama `hotfix/pruebas-junit`.

## Resultado

| Herramienta | Resultado |
|---|---|
| Surefire | 76 tests, 0 errores, 0 fallos, 0 omitidos (100 %, 1,830 s en `mvn verify`) |
| JaCoCo | Umbral mínimo del 80 % en líneas (`LINE`) y ramas (`BRANCH`) superado (`All coverage checks have been met`) |

El mínimo exigido es el 80 %. El `pom.xml` incluye una comprobación de JaCoCo (`check` en fase `verify`) que hace fallar `mvn verify` si la cobertura de líneas o ramas baja de ese valor.

## Tests por técnica

| Clase de test | Técnica / Alcance | Casos |
|---|---|---|
| `EachUseTest` | Each use | 6 |
| `PairwiseTest` | Pairwise (`casos/pairwise.csv`) | 19 |
| `CoberturaDecisionesTest` | Cobertura de decisiones | 5 |
| `MCDCTest` | MC/DC | 6 |
| `CriteriosCsvTest` | Parametrizadas CSV (`each_use.csv`, `decisiones.csv`, `mcdc.csv`) | 28 |
| `CalculadoraTarifaTest` | Pruebas unitarias de `CalculadoraTarifa` | 6 |
| `ConsolaYPrincipalTest` | Pruebas de `IUConsola` y `Principal` | 5 |
| `ExcepcionesTest` | Pruebas de excepciones personalizadas | 1 |

## Cómo reproducirlo

```
mvn clean verify surefire-report:report-only
```
Informe de JaCoCo: `target/site/jacoco/index.html`. Informes de Surefire: `target/surefire-reports/`.

Entorno: Java 17 (`release 17`), JUnit 5.10.2, Surefire 3.2.5 y JaCoCo 0.8.12.

## Capturas

**Surefire**

<img width="1262" height="381" alt="imagen" src="https://github.com/user-attachments/assets/34d62a01-776d-4323-bcb3-19cc449172a6" />


**Jacoco**

<img width="1238" height="254" alt="imagen" src="https://github.com/user-attachments/assets/f834e4c3-c7d1-43c8-8b2f-15ccf2f89946" />

## Equipo

Grupo 3B2.05: Samuel Alcalá Serrano, Miguel Ángel Cano Medina, Álvaro Díaz Muñoz, Zhibin Zheng, Irene Gil Ruiz y Christian Pérez Melinte.
