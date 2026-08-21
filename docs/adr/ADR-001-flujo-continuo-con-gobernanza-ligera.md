# ADR-001 — Adopción de flujo continuo con límites de WIP y gobernanza ligera

- **Estado:** Aceptado
- **Fecha:** semana 1 del piloto
- **Decisores:** arquitectura de plataforma, líder clínico de la red, oficial de protección de datos
- **Punto de reevaluación:** semana 5 (mitad del piloto) o antes si el par de métricas se desacopla

## Contexto

El módulo de continuidad asistencial debe habilitar historia clínica unificada, remisión/
contrarremisión y teleconsulta en tres sedes piloto en una ventana fija de diez semanas.

Las señales de contexto medidas (ver `docs/trazabilidad/MT-02-senal-decision.md`) son:
riesgo tecnológico **muy alto** por integración con un motor externo HL7 FHIR y tres sistemas
heredados heterogéneos; exigencia regulatoria **muy alta** por tratamiento de datos sensibles
de salud; dependencias y acoplamientos **muy altos**; incertidumbre de requisitos **media**;
distribución del equipo **media**; presión de ventana temporal **alta**.

La consecuencia operativa es que una fracción significativa del trabajo real **no es planificable
por adelantado**: cambios de esquema del proveedor, incidentes de mapeo de datos y hallazgos de
conformidad llegan de forma continua.

## Opciones consideradas

### Opción 1 — Scrum con sprints de dos semanas y alcance comprometido
- **A favor:** ritmo predecible de demostración de valor ante el ente territorial financiador;
  ceremonias conocidas por el equipo; bajo costo de adopción.
- **En contra:** el compromiso de alcance se rompe cuando el trabajo lo dominan incidentes
  externos; la verificación de conformidad se concentra al cierre del sprint, lo que retrasa la
  detección de brechas; el *burndown* no distingue trabajo bloqueado por el proveedor.

### Opción 2 — Kanban puro con flujo continuo
- **A favor:** absorbe trabajo impredecible sin renegociar compromisos; visibiliza los cuellos de
  botella en el momento en que ocurren; permite coordinación asíncrona con las sedes rurales.
- **En contra:** por sí solo no ofrece cadencia de rendición de cuentas hacia el patrocinador,
  lo que es un riesgo contractual dado que la financiación depende de un hito de diez semanas.

### Opción 3 — Flujo continuo con límites de WIP, clases de servicio y gobernanza ligera *(elegida)*
- **A favor:** conserva las ventajas de la opción 2 y recupera la cadencia de la opción 1 mediante
  dos ceremonias mínimas, sin comprometer alcance cerrado.
- **En contra:** exige disciplina explícita de límites de WIP; sin ella el flujo se satura en silencio.

## Decisión

Se adopta la **opción 3**:

1. Flujo continuo sobre un tablero con límites explícitos de trabajo en curso
   (Análisis 2, Construcción 3, Verificación de conformidad 2, Listo para liberar 2).
2. Tres clases de servicio: `conformidad` (expedita), `integracion` (prioridad alta) y `estandar` (FIFO).
3. Una columna dedicada de **verificación de conformidad** dentro del flujo, no al final del ciclo.
4. Coordinación semanal de 15 minutos y revisión de incremento cada dos semanas ante el ente territorial.
5. La planificación de mediano plazo se hace por **lead time histórico**, no por alcance comprometido.

## Consecuencias

**Positivas.** Se reduce el tiempo de detección de incidentes de integración y de hallazgos de
conformidad, porque el tablero expone el cuello de botella cuando ocurre. Se preserva la rendición
de cuentas hacia el financiador sin forzar compromisos que la variabilidad del proveedor incumpliría.

**Negativas / límites aceptados.**
- Se renuncia a la previsibilidad de velocidad por iteración.
- El enfoque depende de la disciplina del equipo para respetar los límites de WIP.
- La clase de servicio expedita obliga a reordenar trabajo en curso ante un hallazgo regulatorio,
  posponiendo ítems de menor riesgo ya iniciados.

## Evidencia de seguimiento

- Tablero con límites de WIP visibles (captura semanal).
- `metricas/calcular_metricas.py` sobre el flujo real: **lead time mediano** y
  **porcentaje de ejecuciones verdes por cambio**, leídos siempre en conjunto.
- Historial del pipeline en la pestaña *Actions*.
