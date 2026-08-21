# ADR-003 — Conmutadores de funcionalidad con retiro planificado

- **Estado:** Aceptado
- **Fecha:** semana 3 del piloto
- **Relacionado con:** ADR-001, ADR-002

## Contexto

Las tres sedes piloto tienen madurez y conectividad distintas. Liberar una funcionalidad a las ocho
sedes simultáneamente implicaría un cambio no reversible a bajo costo, contrario al criterio de
**decisiones reversibles por defecto** adoptado en ADR-001.

## Opciones consideradas

1. **Despliegue completo a las ocho sedes por versión.** Simple, pero la reversión exige un
   despliegue nuevo y afecta a toda la red.
2. **Conmutadores de funcionalidad por sede con catálogo y fecha de retiro.** *(elegida)*
3. **Ramas de larga duración por sede.** Retrasa la integración y contradice el criterio de
   lotes pequeños e integración frecuente.

## Decisión

Cada funcionalidad nueva se libera detrás de un **conmutador por sede**. Todo conmutador se
registra en un catálogo con responsable y **fecha de retiro obligatoria**, de modo que no se
conviertan en deuda técnica permanente.

## Consecuencias

- La reversión de una funcionalidad pasa de un despliegue a un cambio de configuración.
- Costo asumido: el catálogo debe revisarse en cada revisión quincenal; un conmutador vencido
  se trata como defecto y bloquea la gate G3.
- Se evita el antipatrón de ramas de larga duración señalado en la lectura de la unidad.
