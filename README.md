<div align="center">

# Continuidad Asistencial Digital en una Red Hospitalaria Pública
### Repositorio de Evidencia Verificable — Metodologías para el Desarrollo de Software

</div>

---

Este repositorio contiene la **evidencia verificable** que respalda el informe técnico de la
**Unidad 2** del módulo *Metodologías para el Desarrollo de Software*. El caso de estudio es
una red hospitalaria pública de ocho sedes que debe habilitar historia clínica unificada,
remisión y contrarremisión, y teleconsulta de apoyo, en una ventana contractual de diez semanas.

El propósito del repositorio es que la cadena
**señal de contexto → decisión → práctica → evidencia → métrica → gate**
pueda ser auditada por un tercero **en 10 a 15 minutos**, sin depender de narrativa.

## Verificación en 10–15 minutos

| Paso | Qué revisar | Dónde | Tiempo |
|:---:|---|---|:---:|
| 1 | Decisión metodológica y alternativas descartadas | `docs/adr/` | 4 min |
| 2 | Trazabilidad de requisitos, señales, riesgos y normativa | `docs/trazabilidad/` | 4 min |
| 3 | Criterios de aceptación ejecutables (Gherkin) | `docs/criterios-aceptacion/` | 3 min |
| 4 | Par de métricas acopladas y su lectura conjunta | `docs/metricas/` + `metricas/` | 2 min |
| 5 | Historial de ejecuciones del pipeline | Pestaña **Actions** | 2 min |

## Contenido del repositorio:

- `docs/adr/` → **Registros de decisión arquitectónica** (ADR-001 a ADR-003) con contexto,
  alternativas descartadas y consecuencias aceptadas.
- `docs/trazabilidad/` → **Cinco matrices de trazabilidad** (MT-01 a MT-05): requisito–prueba,
  señal–decisión, principio–práctica, riesgo–control y obligación normativa–control técnico.
- `docs/criterios-aceptacion/` → **Doce criterios de aceptación** en formato Gherkin ejecutable.
- `docs/metricas/` → Definición operativa del **par de métricas acopladas** y su protocolo de
  lectura conjunta.
- `docs/gates/` → Lista de chequeo de la **puerta de calidad G3**.
- `docs/capturas/` → Capturas de la aplicación de escritorio en ejecución.
- `metricas/calcular_metricas.py` → Cálculo reproducible del lead time y del porcentaje de
  ejecuciones verdes a partir del archivo de flujo.
- `app-escritorio/` → **Aplicación JavaFX** que convierte el informe en evidencia ejecutable.
- `.github/workflows/` → Pipeline de **verificación continua** de métricas y trazabilidad.

## Arquitectura

```mermaid
flowchart TD
    A[Informe técnico - Unidad 2] --> B[Repositorio de evidencia]
    B --> C[docs/adr - Decisiones y alternativas]
    B --> D[docs/trazabilidad - Matrices MT-01 a MT-05]
    B --> E[docs/criterios-aceptacion - 12 criterios Gherkin]
    B --> F[metricas - Cálculo reproducible]
    B --> G[app-escritorio - Aplicación JavaFX]
    G --> H[Tablero de flujo con límites de WIP]
    G --> I[Par de métricas acopladas]
    G --> J[Portal clínico prototipo]
    C & D & E & F & G --> K[GitHub Actions - Verificación continua]
    K --> L[Puerta de calidad G3 - Aprobación por evidencia]
```

## Ejecución de la aplicación JavaFX:

1. Verificar que se tiene **JDK 17 o superior** y **Maven 3.8+** instalados (`mvn -v`).
2. Ubicarse en el módulo: `cd app-escritorio`.
3. Ejecutar la aplicación con `mvn clean javafx:run`.
4. Recorrer las tres pestañas: **Tablero de flujo**, **Par de métricas** y **Portal clínico**.
5. En el tablero, arrastrar tarjetas entre columnas para comprobar cómo se aplican los
   límites de trabajo en curso.

No es necesario instalar JavaFX aparte: Maven descarga los artefactos de OpenJFX.

## Pruebas automatizadas:

```bash
cd app-escritorio
mvn test
```

Las **doce pruebas** verifican dos afirmaciones del informe:

- Que el cálculo del par de métricas en la aplicación **coincide** con el script de referencia
  `metricas/calcular_metricas.py` (86,3 % de ejecuciones verdes). Si divergieran, la evidencia
  dejaría de ser reproducible.
- Que las **políticas de flujo del ADR-001** se cumplen: un ítem estándar se bloquea cuando la
  etapa está en su límite, y solo la clase `Conformidad` puede excederlo dejando marcado el exceso.

## Aviso:

Caso de estudio **académico**. Todos los datos son **sintéticos**: no corresponden a ninguna
persona ni institución real y no contienen información personal.

## Autor:

Este repositorio fue desarrollado en el marco de la asignatura **Metodologías para el
Desarrollo de Software**, Maestría en Arquitectura de Software.

- ***Alejandro De Mendoza*** – [Perfil GitHub](https://github.com/AlejoTechEngineer)

---
