package co.edu.poligran.redsalud.escritorio.portal;

import java.time.LocalDate;

/** Episodio asistencial registrado en alguna sede de la red. */
public record Episodio(LocalDate fecha, String sede, String tipo, String motivo, String resumen) {
}
