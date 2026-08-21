# MT-03 — Trazabilidad principio ágil → práctica → artefacto verificable → métrica

| Principio (Lectura U2, Tabla 2) | Finalidad en este caso | Práctica adoptada | Artefacto verificable | Métrica asociada |
|---|---|---|---|---|
| Entrega de valor y retroalimentación temprana | Acortar el tiempo entre decisión de integración y aprendizaje real | Lotes pequeños; liberación por sede tras conmutador | Notas de versión ligadas a objetivos clínicos | Lead time mediano de ítem |
| Colaboración y alineación con interesados | Reducir asimetría con el ente territorial y los analistas clínicos | Revisión de incremento quincenal; criterios acordados con el líder clínico | Minutas con acuerdos y criterios | Proporción de criterios acordados antes de construir |
| Excelencia técnica y buen diseño | Preservar calidad bajo cambio del proveedor externo | Capa anticorrupción; pruebas de contrato; ADR con alternativas | ADR-001 a ADR-003 enlazados a cambios | Ejecuciones verdes por cambio |
| Ritmo sostenible y equipos autoorganizados | Evitar saturación silenciosa del flujo | Límites de WIP por columna; clases de servicio | Tablero con límites visibles | Variabilidad del tiempo de ciclo |
| Simplicidad y foco | Reducir complejidad accidental frente a la ventana de 10 semanas | Decisiones explícitas de no-hacer (se descarta réplica local FHIR) | ADR-002, sección de opciones descartadas | Número de componentes activos |
| Inspección y adaptación | Ajustar por resultados medibles y no por percepción | Punto de reevaluación en semana 5; acciones con responsable y umbral | Registro de acciones de mejora | Cambio observable en el par de métricas |
