package co.edu.poligran.redsalud.escritorio.tablero;

import co.edu.poligran.redsalud.escritorio.comun.Tema;

/**
 * Clases de servicio definidas en el ADR-001.
 *
 * <p>La clase determina la política de atención del ítem y, en particular, si
 * puede exceder temporalmente el límite de trabajo en curso de una etapa.</p>
 */
public enum ClaseServicio {

    CONFORMIDAD("Conformidad", Tema.ROJO,
            "Atención expedita: ignora el orden de cola y puede exceder el límite de la etapa.",
            true),
    INTEGRACION("Integración", Tema.AMBAR,
            "Prioridad alta dentro del orden de cola; no excede el límite de la etapa.",
            false),
    ESTANDAR("Estándar", Tema.GRIS,
            "Atención por orden de llegada.",
            false);

    private final String etiqueta;
    private final String color;
    private final String politica;
    private final boolean expedita;

    ClaseServicio(String etiqueta, String color, String politica, boolean expedita) {
        this.etiqueta = etiqueta;
        this.color = color;
        this.politica = politica;
        this.expedita = expedita;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public String getColor() {
        return color;
    }

    public String getPolitica() {
        return politica;
    }

    /** Indica si la clase puede exceder el límite de trabajo en curso de una etapa. */
    public boolean esExpedita() {
        return expedita;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
