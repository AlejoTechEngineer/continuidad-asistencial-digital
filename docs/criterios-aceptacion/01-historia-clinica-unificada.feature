# language: es
Característica: Consulta de historia clínica unificada entre sedes
  Como profesional de salud de cualquier sede de la red
  Quiero consultar el historial consolidado de un paciente
  Para decidir la conducta clínica sin repetir exámenes ya practicados

  Antecedentes:
    Dado que el profesional está autenticado con su rol asistencial
    Y que existe consentimiento informado digital vigente para el paciente

  @CA-01 @RF-01 @G3
  Escenario: Consolidación del historial de las ocho sedes
    Dado que el paciente fue atendido previamente en la sede rural de Palmares
    Cuando el profesional consulta su historia clínica desde la sede central
    Entonces el sistema muestra los episodios de las ocho sedes en un único historial ordenado cronológicamente
    Y cada episodio indica la sede de origen y su fecha
    Y la respuesta se entrega en menos de 5 segundos en el percentil 95

  @CA-02 @RNF-02 @G3
  Escenario: Operación degradada con conectividad intermitente
    Dado que la sede rural pierde conectividad durante la consulta
    Cuando el profesional solicita la historia clínica
    Entonces el sistema presenta la última versión sincronizada
    Y muestra de forma visible la marca de tiempo de esa sincronización
    Y registra el evento de degradación en la bitácora de acceso
