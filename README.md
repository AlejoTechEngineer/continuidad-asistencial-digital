<div align="center">

# 🏥 Continuidad Asistencial Digital en una Red Hospitalaria Pública

### *Repositorio de Evidencia Verificable — Metodologías para el Desarrollo de Software*

[![Asignatura](https://img.shields.io/badge/Asignatura-Metodolog%C3%ADas%20para%20el%20Desarrollo%20de%20Software-blueviolet.svg)]()
[![Status](https://img.shields.io/badge/Status-Completado-success.svg)]()
[![Metodología](https://img.shields.io/badge/Metodolog%C3%ADa-Flujo%20Continuo%20(Kanban)-orange.svg)]()
[![Java](https://img.shields.io/badge/Java-17%20%7C%20JavaFX-007396.svg?logo=openjdk&logoColor=white)]()

**[Descripción](#-descripción-del-proyecto) • [Verificación Rápida](#-verificación-en-1015-minutos) • [Temas Abordados](#-temas-abordados) • [Arquitectura](#-arquitectura) • [Contenido](#-contenido-del-repositorio) • [Metodología](#-metodología-aplicada) • [Autor](#-autor)**

<img src="https://img.shields.io/badge/Caso-Red%20Hospitalaria%20P%C3%BAblica%20de%208%20Sedes-blue?style=flat-square" alt="Caso de estudio"/>
<img src="https://img.shields.io/badge/Evidencia-ADR%20%7C%20Trazabilidad%20%7C%20Gherkin%20%7C%20M%C3%A9tricas-green?style=flat-square" alt="Tipos de evidencia"/>
<img src="https://img.shields.io/badge/App-JavaFX%20Ejecutable-red?style=flat-square" alt="Aplicación"/>
<img src="https://img.shields.io/badge/Idioma-Español-lightgrey?style=flat-square" alt="Idioma"/>

</div>

---

## 📋 Tabla de Contenidos

- [🎯 Descripción del Proyecto](#-descripción-del-proyecto)
- [⏱️ Verificación en 10–15 Minutos](#️-verificación-en-1015-minutos)
- [🧭 Temas Abordados](#-temas-abordados)
- [🏗️ Arquitectura](#️-arquitectura)
- [📁 Contenido del Repositorio](#-contenido-del-repositorio)
- [🔎 Metodología Aplicada](#-metodología-aplicada)
- [▶️ Ejecución de la Aplicación JavaFX](#️-ejecución-de-la-aplicación-javafx)
- [🧪 Pruebas Automatizadas](#-pruebas-automatizadas)
- [📂 Estructura del Proyecto](#-estructura-del-proyecto)
- [⚠️ Aviso](#️-aviso)
- [👨‍💻 Autor](#-autor)

---

## 🎯 Descripción del Proyecto

Este repositorio contiene la **evidencia verificable** que respalda el informe técnico de la
**Unidad 2** del módulo **Metodologías para el Desarrollo de Software** (Maestría en
Arquitectura de Software). El caso de estudio es una **red hospitalaria pública de ocho sedes**
que debe habilitar **historia clínica unificada**, **remisión y contrarremisión**, y
**teleconsulta de apoyo**, en una ventana contractual de **diez semanas**.

### 🌟 ¿Por qué este repositorio es relevante?

- 🔗 **Cadena de evidencia auditable**: señal de contexto → decisión → práctica → evidencia → métrica → gate, verificable por un tercero **en 10 a 15 minutos**, sin depender de narrativa.
- 📐 **Decisiones justificadas**: cada ADR documenta el contexto, las alternativas descartadas y las consecuencias aceptadas — no solo la opción elegida.
- 🧵 **Trazabilidad de extremo a extremo**: cinco matrices conectan requisitos, señales, principios, riesgos y obligaciones normativas con su control técnico.
- ✅ **Criterios ejecutables**: doce criterios de aceptación en Gherkin, no solo prosa.
- 🖥️ **Evidencia ejecutable**: una aplicación JavaFX que permite *correr* tres afirmaciones del informe en lugar de solo leerlas.
- 🔄 **Verificación continua**: un pipeline en GitHub Actions valida métricas y trazabilidad en cada cambio.

---

## ⏱️ Verificación en 10–15 Minutos

<div align="center">

| Paso | Qué revisar | Dónde | Tiempo |
|:---:|---|:---|:---:|
| 1 | Decisión metodológica y alternativas descartadas | `docs/adr/` | 4 min |
| 2 | Trazabilidad de requisitos, señales, riesgos y normativa | `docs/trazabilidad/` | 4 min |
| 3 | Criterios de aceptación ejecutables (Gherkin) | `docs/criterios-aceptacion/` | 3 min |
| 4 | Par de métricas acopladas y su lectura conjunta | `docs/metricas/` + `metricas/` | 2 min |
| 5 | Historial de ejecuciones del pipeline | Pestaña **Actions** | 2 min |

</div>

---

## 🧭 Temas Abordados

<div align="center">

| 📐 **Decisión** | 🧵 **Trazabilidad** | ✅ **Aceptación** | 🖥️ **Evidencia Ejecutable** |
|:---:|:---:|:---:|:---:|
| ADR-001 · Flujo continuo con gobernanza ligera | MT-01 · Requisito ↔ prueba | 12 criterios Gherkin | Tablero de flujo con límites de WIP |
| ADR-002 · Capa anticorrupción HL7/FHIR | MT-02 · Señal ↔ decisión | Historia clínica unificada | Par de métricas acopladas |
| ADR-003 · Conmutadores y reversibilidad | MT-03 · Principio ↔ práctica | Remisión y contrarremisión | Portal clínico prototipo |
| — | MT-04 · Riesgo ↔ control | Conformidad y calidad | 12 pruebas automatizadas |
| — | MT-05 · Obligación normativa ↔ control técnico | — | — |

</div>

El análisis desarrolla, entre otros puntos:
- Justificación de un enfoque de **flujo continuo con gobernanza ligera** frente a las
  alternativas descartadas, para una red de ocho sedes con ventana de diez semanas.
- Una **capa anticorrupción** que aísla el dominio clínico de los sistemas HL7/FHIR heredados
  de cada sede.
- **Conmutadores de reversibilidad** que permiten repliegue seguro ante fallas de integración.
- Políticas de flujo vigentes: límites de trabajo en curso, clases de servicio y umbral de
  calidad sostenido.

---

## 🏗️ Arquitectura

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

---

## 📁 Contenido del Repositorio

<table align="center">
  <tr>
    <th>Carpeta / Archivo</th>
    <th>Descripción</th>
  </tr>
  <tr>
    <td><code>docs/adr/</code></td>
    <td>📐 Registros de decisión arquitectónica (ADR-001 a ADR-003) con contexto, alternativas descartadas y consecuencias aceptadas</td>
  </tr>
  <tr>
    <td><code>docs/trazabilidad/</code></td>
    <td>🧵 Cinco matrices de trazabilidad (MT-01 a MT-05): requisito–prueba, señal–decisión, principio–práctica, riesgo–control y obligación normativa–control técnico</td>
  </tr>
  <tr>
    <td><code>docs/criterios-aceptacion/</code></td>
    <td>✅ Doce criterios de aceptación en formato Gherkin ejecutable</td>
  </tr>
  <tr>
    <td><code>docs/metricas/</code></td>
    <td>📊 Definición operativa del par de métricas acopladas y su protocolo de lectura conjunta</td>
  </tr>
  <tr>
    <td><code>docs/gates/</code></td>
    <td>🚦 Lista de chequeo de la puerta de calidad G3</td>
  </tr>
  <tr>
    <td><code>docs/capturas/</code></td>
    <td>🖼️ Capturas de la aplicación de escritorio en ejecución</td>
  </tr>
  <tr>
    <td><code>metricas/calcular_metricas.py</code></td>
    <td>🐍 Cálculo reproducible del lead time y del porcentaje de ejecuciones verdes a partir del archivo de flujo</td>
  </tr>
  <tr>
    <td><code>app-escritorio/</code></td>
    <td>☕ Aplicación JavaFX que convierte el informe en evidencia ejecutable</td>
  </tr>
  <tr>
    <td><code>.github/workflows/</code></td>
    <td>🔄 Pipeline de verificación continua de métricas y trazabilidad</td>
  </tr>
</table>

---

## 🔎 Metodología Aplicada

1. 📡 Identificación de las señales de contexto del caso (ocho sedes, ventana de diez semanas,
   sistemas heredados heterogéneos).
2. 📐 Formulación de decisiones arquitectónicas (ADR) con alternativas descartadas y
   consecuencias aceptadas.
3. 🧵 Construcción de las matrices de trazabilidad que conectan requisitos, señales, principios,
   riesgos y obligaciones normativas con su control técnico.
4. ✅ Redacción de criterios de aceptación ejecutables en Gherkin para las tres capacidades
   clínicas del caso.
5. 📊 Definición del par de métricas acopladas y su protocolo de lectura conjunta.
6. 🖥️ Implementación de una aplicación JavaFX que ejecuta las políticas de flujo y el cálculo
   de métricas descritos en el informe.
7. 🚦 Verificación continua vía GitHub Actions y aprobación mediante la puerta de calidad G3.

---

## ▶️ Ejecución de la Aplicación JavaFX

1. Verificar que se tiene **JDK 17 o superior** y **Maven 3.8+** instalados (`mvn -v`).
2. Ubicarse en el módulo: `cd app-escritorio`.
3. Ejecutar la aplicación con `mvn clean javafx:run`.
4. Recorrer las tres pestañas: **Tablero de flujo**, **Par de métricas** y **Portal clínico**.
5. En el tablero, arrastrar tarjetas entre columnas para comprobar cómo se aplican los
   límites de trabajo en curso.

> ℹ️ No es necesario instalar JavaFX aparte: Maven descarga los artefactos de OpenJFX.

---

## 🧪 Pruebas Automatizadas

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

---

## 📂 Estructura del Proyecto

```
continuidad-asistencial-digital/
│
├── 📐 docs/
│   ├── adr/                   # ADR-001 a ADR-003 + plantilla
│   ├── trazabilidad/          # MT-01 a MT-05
│   ├── criterios-aceptacion/  # 3 archivos .feature (12 criterios)
│   ├── metricas/              # Definición del par de métricas
│   ├── gates/                 # Checklist de la puerta G3
│   └── capturas/              # 4 capturas de la app en ejecución
│
├── 🐍 metricas/
│   ├── calcular_metricas.py
│   ├── datos/flujo_piloto.csv
│   └── requirements.txt
│
├── ☕ app-escritorio/
│   ├── pom.xml
│   ├── src/main/java/...      # Tablero, métricas, portal clínico
│   └── src/test/java/...      # 12 pruebas automatizadas
│
├── 🔄 .github/workflows/
│   └── verificacion.yml
│
└── 📄 README.md
```

---

## ⚠️ Aviso

Caso de estudio **académico**. Todos los datos son **sintéticos**: no corresponden a ninguna
persona ni institución real y no contienen información personal.

---

## 👨‍💻 Autor

<div align="center">

**Alejandro De Mendoza**

Repositorio desarrollado en el marco de la asignatura **Metodologías para el Desarrollo de
Software**, Maestría en Arquitectura de Software — Politécnico Grancolombiano.

[![GitHub](https://img.shields.io/badge/GitHub-AlejoTechEngineer-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/AlejoTechEngineer)

</div>

---

<div align="center">

### 🏥 *De la señal de contexto a la evidencia verificable: la continuidad asistencial digital como práctica auditable, no como narrativa*

</div>
