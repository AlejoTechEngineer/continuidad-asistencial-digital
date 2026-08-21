# MT-02 — Trazabilidad señal de contexto → decisión → práctica → evidencia → gate

| Señal de contexto | Nivel | Indicador observable | Fuente de verificación | Decisión operativa | Práctica de agilismo | Evidencia mínima | Gate |
|---|---|---|---|---|---|---|---|
| Riesgo tecnológico | Muy alto (5) | 2 cambios de esquema del proveedor sin preaviso; 3 sistemas heredados heterogéneos | Mapa de integraciones; historial de incidentes | Capa anticorrupción + pruebas de contrato (ADR-002) | Integración frecuente y lotes pequeños | Historial de pruebas de contrato por cambio | G3 |
| Exigencia regulatoria | Muy alto (5) | Tratamiento de datos sensibles de salud; auditoría de acceso exigida por liberación | Lineamientos de protección de datos; acta del convenio | Columna de verificación de conformidad dentro del flujo (ADR-001) | Gobernanza por resultados verificables | Bitácora de accesos; reporte de control | G3 |
| Dependencias y acoplamientos | Muy alto (5) | Motor externo fuera de control del equipo; acuerdos de nivel de servicio del ente territorial | Mapa de dependencias; acuerdos de servicio | Dobles de prueba del proveedor; clase de servicio `integracion` | Visualización temprana del riesgo | Registro de experimentos con hipótesis y resultado | G2 |
| Presión de ventana temporal | Alto (4) | Hito contractual fijo a diez semanas | Acta del convenio | Planificación por lead time histórico, no por alcance comprometido | Lotes pequeños y cadencia estable | Diagrama de flujo acumulado semanal | G3 |
| Incertidumbre de requisitos | Medio (3) | Reglas de remisión por especialidad varían entre sedes | Backlog priorizado | Validación temprana con analistas clínicos | Criterios de aceptación orientados a uso | Criterios de aceptación cumplidos | G3 |
| Distribución del equipo | Medio (3) | 2 analistas itinerantes con conectividad intermitente | Registro del tablero | Coordinación asíncrona sobre tablero compartido | Políticas explícitas de flujo | Registro de revisiones por pares | G3 |

**Señal dominante:** riesgo tecnológico por dependencias de integración.
**Señal secundaria:** exigencia regulatoria (condiciona la evidencia exigible en cada gate).
