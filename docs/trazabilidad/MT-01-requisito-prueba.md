# MT-01 — Trazabilidad requisito → criterio de aceptación → prueba → evidencia

| ID | Requisito | Criterio de aceptación | Prueba / verificación | Evidencia (artefacto) | Gate |
|---|---|---|---|---|---|
| RF-01 | Consultar historia clínica unificada desde cualquier sede | CA-01, CA-02 | Prueba E2E contra el motor FHIR + prueba de degradación con red intermitente | Reporte E2E del pipeline; log de tiempos de respuesta | G3 |
| RF-02 | Registrar remisión entre sedes | CA-03 | Prueba de contrato del mensaje de remisión | Resultado de pruebas de contrato | G3 |
| RF-03 | Recibir contrarremisión con acuse | CA-04 | Prueba de integración de notificación | Captura del tablero de remisiones; log de acuses | G3 |
| RF-04 | Habilitar teleconsulta vinculada a la historia clínica | CA-05 | Prueba funcional de vinculación + revisión de bitácora | Bitácora de accesos; caso de prueba documentado | G3 |
| RF-05 | Registrar consentimiento informado digital | CA-06 | Control de conformidad automatizado por liberación | Reporte de control de conformidad | G3 |
| RF-06 | Auditar todo acceso a datos sensibles | CA-07 | Prueba de auditoría sobre la bitácora inmutable | Bitácora de accesos exportable | G3 |
| RNF-01 | Tiempo de respuesta de consulta < 5 s (p95) | CA-08 | Prueba de rendimiento en entorno controlado | Reporte de percentiles | G4 |
| RNF-02 | Operación degradada con conectividad intermitente | CA-02 | Prueba de caos de red | Registro del experimento con hipótesis y resultado | G3 |
| RNF-03 | Reversibilidad de funcionalidad por sede | CA-09 | Prueba de activación/desactivación de conmutador | Catálogo de conmutadores con fecha de retiro | G4 |
| RNF-04 | Estabilidad de verificación ≥ 85 % | CA-10 | Función de aptitud en el pipeline | Historial de ejecuciones (Actions) | G3 |
| RNF-05 | Cifrado de datos sensibles en tránsito y reposo | CA-11 | Análisis automatizado de configuración | Reporte del control de cifrado | G4 |
| RNF-06 | Trazabilidad decisión → evidencia completa | CA-12 | Revisión por pares de ADR y matrices | ADR enlazados a cambios | G3 |

**Cobertura:** 12/12 requisitos con al menos un criterio de aceptación ejecutable y un artefacto de evidencia.
