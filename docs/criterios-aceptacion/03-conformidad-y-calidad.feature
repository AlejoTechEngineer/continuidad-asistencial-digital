# language: es
Característica: Controles de conformidad y barandas de calidad
  Como oficial de protección de datos y como arquitectura de plataforma
  Quiero que la conformidad y la calidad se verifiquen dentro del flujo
  Para no descubrir brechas al final del ciclo, cuando corregirlas es caro

  @CA-06 @RF-05 @G3
  Escenario: Bloqueo de acceso sin consentimiento vigente
    Dado que un paciente no tiene consentimiento informado digital vigente
    Cuando un profesional intenta consultar sus datos sensibles
    Entonces el sistema deniega el acceso con un mensaje explicativo
    Y registra el intento denegado en la bitácora, sin exponer datos clínicos

  @CA-07 @RF-06 @G3
  Escenario: Bitácora de acceso completa e inmutable
    Dado que se han realizado accesos a datos sensibles durante la jornada
    Cuando el auditor exporta la bitácora del periodo
    Entonces cada registro contiene identidad, rol, sede, momento y recurso accedido
    Y ningún registro puede ser alterado ni eliminado después de creado

  @CA-08 @RNF-01 @G4
  Escenario: Umbral de tiempo de respuesta bajo carga esperada
    Dado que el entorno controlado recibe la carga proyectada del piloto
    Cuando se ejecuta la prueba de rendimiento sobre la consulta de historia clínica
    Entonces el percentil 95 del tiempo de respuesta se mantiene por debajo de 5 segundos
    Y el reporte de percentiles queda adjunto a la ejecución del pipeline

  @CA-09 @RNF-03 @G4
  Escenario: Reversibilidad de una funcionalidad por sede
    Dado que una funcionalidad está activa mediante conmutador en la sede piloto
    Cuando se desactiva el conmutador de esa sede
    Entonces la funcionalidad deja de estar disponible únicamente en esa sede
    Y el porcentaje de ejecuciones verdes no desciende tras la reversión

  @CA-10 @RNF-04 @G3
  Escenario: Función de aptitud sobre la estabilidad de verificación
    Dado que se integra un cambio en la capa anticorrupción
    Cuando se ejecutan las pruebas de contrato contra el motor externo
    Entonces el porcentaje de ejecuciones verdes por cambio se mantiene igual o superior al 85 por ciento
    Y si desciende por debajo del umbral el pipeline falla y se activa la clase de servicio de conformidad

  @CA-11 @RNF-05 @G4
  Escenario: Cifrado verificado de datos sensibles
    Dado que se prepara una liberación a producción
    Cuando se ejecuta el control automatizado de configuración criptográfica
    Entonces se verifica cifrado en tránsito y en reposo para los datos sensibles
    Y el reporte del control queda como evidencia de la liberación

  @CA-12 @RNF-06 @G3
  Escenario: Trazabilidad completa de la decisión a la evidencia
    Dado que se solicita la aprobación de la puerta de calidad G3
    Cuando el revisor recorre las matrices MT-01 a MT-05
    Entonces cada requisito enlaza con un criterio de aceptación, una prueba y un artefacto de evidencia
    Y cada decisión estructural relevante cuenta con un ADR que registra las alternativas descartadas
