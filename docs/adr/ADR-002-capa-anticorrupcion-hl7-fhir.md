# ADR-002 — Capa anticorrupción y pruebas de contrato frente al motor HL7 FHIR

- **Estado:** Aceptado
- **Fecha:** semana 2 del piloto
- **Relacionado con:** ADR-001
- **Punto de reevaluación:** al cierre del piloto o ante un cambio mayor de versión del proveedor

## Contexto

El motor de interoperabilidad HL7 FHIR es operado por el ente territorial y está **fuera del control
del equipo**. Su esquema ha cambiado sin preaviso en al menos dos ocasiones documentadas, y los tres
sistemas de admisión heredados exponen los mismos conceptos clínicos con estructuras distintas.

Acoplar el modelo interno directamente al esquema del proveedor haría que cada cambio externo se
propagara a toda la solución, lo cual es incompatible con la ventana de diez semanas.

## Opciones consideradas

1. **Consumo directo del esquema del proveedor.** Menor esfuerzo inicial, máximo acoplamiento.
2. **Capa anticorrupción con modelo interno propio y pruebas de contrato automatizadas.** *(elegida)*
3. **Réplica local del almacén FHIR.** Aísla del proveedor pero introduce sincronización y un
   duplicado de datos sensibles, lo que agrava el riesgo regulatorio.

## Decisión

Se implementa una **capa anticorrupción** que traduce entre el modelo interno de la red y los
recursos FHIR del proveedor, protegida por **pruebas de contrato ejecutadas en cada cambio**.
Se descarta la opción 3 por el riesgo de duplicar datos sensibles de salud.

## Consecuencias

- Un cambio de esquema del proveedor rompe la prueba de contrato **antes** de llegar a producción,
  y su impacto queda confinado a los adaptadores.
- Costo asumido: mantener el mapeo y los dobles de prueba del proveedor.
- Las pruebas de contrato pasan a ser la métrica de calidad/defecto del par (ver `docs/metricas/`).

## Función de aptitud asociada

`El porcentaje de ejecuciones verdes en pruebas de contrato debe mantenerse ≥ 85 % por cambio.`
Si cae por debajo del umbral, el pipeline falla y se activa la clase de servicio `conformidad`.
