# Par de métricas acopladas

La lectura conjunta es **obligatoria**. Reportar una sin la otra invita al antipatrón de
*optimización local de métricas* señalado en la lectura fundamental de la unidad.

## Métrica de flujo / valor — Lead time mediano de ítem

- **Definición operativa:** tiempo transcurrido entre el ingreso del ítem al tablero y su
  liberación en producción, medido por ítem y agregado semanalmente por la mediana.
- **Por qué la mediana:** los incidentes de integración generan valores atípicos que
  distorsionarían el promedio.
- **Lectura esperada a 30 días:** tendencia descendente, especialmente en ítems de clase
  `integracion`, como señal de que la visibilidad del cuello de botella acelera la resolución.

## Métrica de calidad / defecto — Ejecuciones verdes por cambio

- **Definición operativa:** porcentaje de cambios integrados cuyas pruebas de contrato contra el
  motor HL7 FHIR pasan sin intervención manual.
- **Umbral:** ≥ 85 % sostenido. Por debajo, el pipeline falla (función de aptitud de ADR-002).
- **Lectura esperada a 30 días:** ascenso sostenido, mostrando que la reducción del lead time
  no se obtiene sacrificando conformidad.

## Protocolo de lectura conjunta

| Lead time | Ejecuciones verdes | Interpretación | Acción |
|---|---|---|---|
| Baja | Sube | El flujo mejora sin sacrificar calidad | Sostener las políticas vigentes |
| Baja | Baja | Se acelera degradando la verificación | Activar clase `conformidad`; revisar ADR-002 |
| Sube | Sube | Verificación más exigente aún no absorbida | Revisar límites de WIP; puede ser transitorio |
| Sube | Baja | Deterioro en ambos ejes | Reabrir ADR-001 en el punto de reevaluación |

## Reproducir el cálculo

```bash
cd metricas
pip install -r requirements.txt
python calcular_metricas.py datos/flujo_piloto.csv
```
