# Aplicación de escritorio JavaFX — evidencia ejecutable

Aplicación JavaFX que acompaña al informe técnico de la Unidad 2. Su propósito es que
tres afirmaciones del informe dejen de ser figuras estáticas y puedan **ejecutarse**:

| Pestaña | Qué demuestra | Referencia en el informe |
|---|---|---|
| **Tablero de flujo** | Los límites de trabajo en curso se hacen cumplir en tiempo real; solo la clase `Conformidad` puede excederlos, y el exceso queda marcado como excepción | Figura 5 · ADR-001 |
| **Par de métricas** | Las dos métricas se calculan sobre el CSV real y la interpretación se genera automáticamente con el protocolo de lectura conjunta | Figura 6 · Tabla 7 |
| **Portal clínico** | Historia clínica unificada, remisiones con acuse, operación degradada con marca de tiempo y bloqueo por falta de consentimiento | CA-01 a CA-04 y CA-06 |

## Requisitos

- JDK 17 o superior (probado con OpenJDK 21)
- Maven 3.8 o superior

No es necesario instalar JavaFX por separado: Maven descarga los artefactos de OpenJFX.

## Ejecutar

```bash
cd app-escritorio
mvn clean javafx:run
```

## Ejecutar las pruebas

```bash
mvn test
```

Las doce pruebas verifican dos cosas que el informe afirma:

1. Que el cálculo del par de métricas coincide con el script de referencia
   `metricas/calcular_metricas.py` (86,3 % de ejecuciones verdes). Si ambos divergieran,
   la evidencia dejaría de ser reproducible.
2. Que las políticas de flujo del ADR-001 se cumplen: un ítem estándar se bloquea cuando la
   etapa está en su límite, un ítem de clase `Integración` tampoco lo excede, y solo la clase
   `Conformidad` puede excederlo dejando marcado el exceso.

## Capturas

Las capturas de la aplicación en ejecución están en [`../docs/capturas/`](../docs/capturas).

## Arquitectura

```
comun/      Paleta institucional compartida
tablero/    Etapa, ClaseServicio, Item, PoliticaWip (dominio puro) + TableroView (UI)
metricas/   RegistroFlujo, CalculadoraMetricas (dominio puro) + MetricasView (UI)
portal/     Paciente, Episodio, Remision, DatosSinteticos + PortalView (UI)
```

El dominio (`PoliticaWip`, `CalculadoraMetricas`, `Item`) no depende de JavaFX, de modo que
las reglas de negocio se verifican con pruebas unitarias sin inicializar la plataforma
gráfica. Esta separación es la misma decisión de arquitectura evolutiva que el informe
defiende: aislar lo que cambia por razones distintas.

## Aviso

Todos los datos son sintéticos. No corresponden a ninguna persona ni institución real
y no contienen información personal.
