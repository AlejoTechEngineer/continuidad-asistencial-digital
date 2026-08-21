# Lista de chequeo — Puerta de calidad G3 (incremento validado)

La gate se aprueba **por resultados verificables**, no por cumplimiento ceremonial.

## Evidencias mínimas exigidas

- [ ] **E1 — Pipeline activo con historial de pruebas de contrato** contra el motor HL7 FHIR,
      con al menos 10 ejecuciones en los últimos 14 días.
      *Trazable a:* señal dominante (riesgo tecnológico) · ADR-002 · CA-10.
- [ ] **E2 — Reporte de cobertura priorizada** sobre historia clínica unificada y
      remisión/contrarremisión, con los criterios CA-01 a CA-05 ejecutados y en verde.
      *Trazable a:* RF-01 a RF-04 · MT-01.
- [ ] **E3 — Bitácora de controles de conformidad** ejecutados y ligados a la liberación
      (consentimiento y auditoría de acceso).
      *Trazable a:* señal secundaria (exigencia regulatoria) · MT-05 · CA-06, CA-07.

## Verificaciones complementarias

- [ ] El par de métricas se reporta en conjunto y su lectura coincide con el protocolo definido.
- [ ] Los ADR relevantes están enlazados a los cambios que los materializan.
- [ ] No hay conmutadores vencidos en el catálogo (ADR-003).
- [ ] Los límites de WIP no fueron excedidos de forma sostenida durante el periodo.
- [ ] Existe punto de reevaluación acordado y vigente.

## Criterio de rechazo

Se rechaza la gate si alguna evidencia mínima no es verificable por un tercero en el tiempo
previsto, o si el porcentaje de ejecuciones verdes está por debajo del 85 % al momento de la revisión.
