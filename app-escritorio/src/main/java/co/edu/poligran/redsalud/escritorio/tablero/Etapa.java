package co.edu.poligran.redsalud.escritorio.tablero;

/**
 * Etapas del flujo con su límite de trabajo en curso.
 *
 * <p>Los límites reproducen los acordados en el ADR-001: análisis 2,
 * construcción 3, verificación de conformidad 2 y listo para liberar 2. El
 * backlog y la producción no son etapas de trabajo activo y por eso no llevan
 * límite.</p>
 */
public enum Etapa {

    BACKLOG("Backlog priorizado", -1),
    ANALISIS("Análisis", 2),
    CONSTRUCCION("Construcción", 3),
    CONFORMIDAD("Verificación de conformidad", 2),
    LISTO("Listo para liberar", 2),
    PRODUCCION("En producción", -1);

    private final String etiqueta;
    private final int limiteWip;

    Etapa(String etiqueta, int limiteWip) {
        this.etiqueta = etiqueta;
        this.limiteWip = limiteWip;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    /** Devuelve el límite de trabajo en curso, o -1 si la etapa no tiene límite. */
    public int getLimiteWip() {
        return limiteWip;
    }

    public boolean tieneLimite() {
        return limiteWip > 0;
    }

    public String getEncabezado() {
        return tieneLimite() ? etiqueta + " (WIP " + limiteWip + ")" : etiqueta;
    }
}
