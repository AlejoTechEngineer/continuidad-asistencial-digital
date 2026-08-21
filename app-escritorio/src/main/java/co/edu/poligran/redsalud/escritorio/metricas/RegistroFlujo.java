package co.edu.poligran.redsalud.escritorio.metricas;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Una fila del archivo de flujo del piloto. */
public record RegistroFlujo(
        String id,
        String claseServicio,
        LocalDate ingreso,
        LocalDate liberacion,
        int ejecuciones,
        int ejecucionesVerdes) {

    /** Tiempo de ciclo del ítem, en días. */
    public long leadTimeDias() {
        return ChronoUnit.DAYS.between(ingreso, liberacion);
    }
}
