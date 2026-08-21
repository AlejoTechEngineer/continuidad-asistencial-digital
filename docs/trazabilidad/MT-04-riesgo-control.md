# MT-04 — Trazabilidad riesgo → control → prueba automatizada → responsable → frecuencia

| ID | Riesgo | Probabilidad / Impacto | Control adoptado | Prueba automatizada | Responsable (rol) | Frecuencia | Riesgo residual |
|---|---|---|---|---|---|---|---|
| R-01 | Cambio de esquema del proveedor FHIR rompe la integración | Alta / Alto | Capa anticorrupción (ADR-002) | Pruebas de contrato | Arquitectura de plataforma | Por cambio | Medio |
| R-02 | Brecha de conformidad detectada tarde | Media / Muy alto | Verificación de conformidad dentro del flujo (ADR-001) | Control de conformidad por liberación | Oficial de protección de datos | Por liberación | Bajo |
| R-03 | Saturación silenciosa del flujo | Media / Medio | Límites de WIP explícitos | Alerta automática al superar el límite | Líder de equipo | Diaria | Bajo |
| R-04 | Pérdida de datos clínicos por conectividad intermitente | Media / Alto | Operación degradada con última versión sincronizada y marca de tiempo | Prueba de caos de red | Ingeniería de plataforma | Semanal | Medio |
| R-05 | Conmutadores olvidados que se vuelven deuda | Alta / Medio | Catálogo con fecha de retiro obligatoria (ADR-003) | Verificación de conmutadores vencidos | Líder técnico | Por cambio | Bajo |
| R-06 | Optimización local: acelerar el lead time degradando conformidad | Media / Alto | Lectura obligatoria del par de métricas | Función de aptitud con umbral ≥ 85 % | Arquitectura + conformidad | Quincenal | Bajo |
| R-07 | Incumplimiento del hito de diez semanas | Media / Alto | Reducción de alcance por valor clínico, no por facilidad técnica | Proyección de lead time histórico | Dirección del proyecto | Semanal | Medio |
