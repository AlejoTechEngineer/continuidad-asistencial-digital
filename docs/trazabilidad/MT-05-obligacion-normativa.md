# MT-05 — Trazabilidad obligación normativa → requisito → control técnico → evidencia de auditoría

| Obligación (fuente) | Requisito derivado | Control técnico | Evidencia de auditoría | Frecuencia de verificación | Gate |
|---|---|---|---|---|---|
| Autorización previa del titular para tratar datos sensibles de salud (Ley 1581 de 2012, art. 6 y 9) | RF-05: registrar consentimiento informado digital | Bloqueo de acceso sin consentimiento vigente registrado | Reporte de consentimientos por episodio asistencial | Por liberación | G3 |
| Principio de finalidad y acceso restringido (Ley 1581 de 2012, art. 4) | RF-06: auditar todo acceso a datos sensibles | Bitácora inmutable con identidad, sede, momento y recurso | Exportación de bitácora de accesos | Por liberación | G3 |
| Principio de seguridad (Ley 1581 de 2012, art. 4, lit. g) | RNF-05: cifrado en tránsito y en reposo | Verificación automatizada de configuración criptográfica | Reporte del control de cifrado | Por cambio | G4 |
| Trazabilidad y validación formal en sistemas regulados (ISO/IEC/IEEE 12207:2017) | RNF-06: trazabilidad decisión → evidencia | Matrices MT-01 a MT-05 versionadas junto al código | Historial de cambios de las matrices | Por revisión quincenal | G3 |
| Gestión de riesgos del ciclo de vida del sistema (ISO/IEC/IEEE 15288:2023) | Gestión activa de R-01 a R-07 | Revisión de MT-04 con responsable y umbral | Registro de acciones con responsable | Quincenal | G5 |
| Preparación de despliegue seguro y reversible (PMI, 2021) | RNF-03: reversibilidad por sede | Conmutadores con retiro planificado (ADR-003) | Catálogo de conmutadores | Por liberación | G4 |

> Nota académica: el mapeo normativo se presenta con fines de estudio del caso; su aplicación real
> requeriría concepto jurídico formal.
