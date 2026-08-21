package co.edu.poligran.redsalud.escritorio.tablero;

import java.util.List;

/**
 * Evalúa si un movimiento entre etapas respeta las políticas de flujo.
 *
 * <p>Esta clase concentra la regla que el informe describe en el ADR-001: los
 * límites de trabajo en curso se respetan salvo para la clase de servicio
 * expedita, que puede excederlos de forma temporal y explícita.</p>
 */
public final class PoliticaWip {

    /** Resultado de evaluar un movimiento. */
    public record Resultado(boolean permitido, boolean excedeLimite, String mensaje) {
    }

    private PoliticaWip() {
    }

    public static Resultado evaluar(Item item, Etapa destino, List<Item> itemsEnDestino) {
        if (item.getEtapa() == destino) {
            return new Resultado(false, false, "El ítem ya se encuentra en esa etapa.");
        }

        if (!destino.tieneLimite()) {
            return new Resultado(true, false,
                    item.getId() + " movido a " + destino.getEtiqueta() + ".");
        }

        int ocupacion = itemsEnDestino.size();
        if (ocupacion < destino.getLimiteWip()) {
            return new Resultado(true, false,
                    item.getId() + " movido a " + destino.getEtiqueta()
                            + " (" + (ocupacion + 1) + "/" + destino.getLimiteWip() + ").");
        }

        if (item.getClase().esExpedita()) {
            return new Resultado(true, true,
                    "Límite de " + destino.getEtiqueta() + " excedido por la clase "
                            + item.getClase().getEtiqueta()
                            + ". Movimiento permitido y registrado como excepción.");
        }

        return new Resultado(false, false,
                "Movimiento bloqueado: " + destino.getEtiqueta() + " está en su límite de "
                        + destino.getLimiteWip() + ". Libere trabajo en curso antes de halar más.");
    }
}
