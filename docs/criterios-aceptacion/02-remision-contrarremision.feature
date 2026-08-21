# language: es
Característica: Remisión y contrarremisión entre instituciones de la red
  Como profesional que remite a un paciente
  Quiero que la sede receptora reciba la remisión con acuse verificable
  Para que no se pierda la continuidad del cuidado en el traslado

  @CA-03 @RF-02 @G3
  Escenario: Remisión visible en la sede receptora
    Dado que el profesional registra una remisión de urgencias a la sede de referencia
    Cuando la remisión se confirma en el sistema
    Entonces la sede receptora la visualiza en su bandeja en menos de 2 minutos
    Y la remisión conserva el identificador del episodio de origen

  @CA-04 @RF-03 @G3
  Escenario: Acuse de recibo de la contrarremisión
    Dado que la sede receptora atendió al paciente remitido
    Cuando registra la contrarremisión hacia la sede de origen
    Entonces la sede de origen recibe un acuse con identidad del profesional receptor y momento
    Y el acuse queda enlazado al episodio original de forma auditable

  @CA-05 @RF-04 @G3
  Escenario: Teleconsulta vinculada al episodio asistencial
    Dado que la sede rural no cuenta con el especialista requerido
    Cuando se inicia una sesión de teleconsulta de apoyo
    Entonces la sesión queda vinculada al episodio del paciente
    Y el registro de la sesión aparece en la bitácora de acceso con los participantes
