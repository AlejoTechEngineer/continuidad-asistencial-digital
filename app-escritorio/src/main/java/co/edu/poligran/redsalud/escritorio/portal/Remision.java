package co.edu.poligran.redsalud.escritorio.portal;

import java.time.LocalDate;

/** Remisión o contrarremisión entre instituciones de la red. */
public record Remision(String id, LocalDate fecha, String origen, String destino,
                       String especialidad, String estado, boolean acuseRecibido) {
}
