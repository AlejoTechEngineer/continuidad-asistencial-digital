package co.edu.poligran.redsalud.escritorio.tablero;

import java.util.Objects;

/**
 * Ítem de trabajo que circula por el tablero de flujo.
 *
 * <p>Es deliberadamente un objeto de dominio puro, sin dependencias del
 * framework de interfaz: así las políticas de flujo pueden verificarse con
 * pruebas unitarias que no requieren inicializar la plataforma gráfica.</p>
 */
public class Item {

    private final String id;
    private final String titulo;
    private final ClaseServicio clase;
    private Etapa etapa;

    public Item(String id, String titulo, ClaseServicio clase, Etapa etapa) {
        this.id = Objects.requireNonNull(id, "El identificador es obligatorio");
        this.titulo = Objects.requireNonNull(titulo, "El título es obligatorio");
        this.clase = Objects.requireNonNull(clase, "La clase de servicio es obligatoria");
        this.etapa = Objects.requireNonNull(etapa, "La etapa es obligatoria");
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public ClaseServicio getClase() {
        return clase;
    }

    public Etapa getEtapa() {
        return etapa;
    }

    public void setEtapa(Etapa nueva) {
        this.etapa = Objects.requireNonNull(nueva, "La etapa destino es obligatoria");
    }

    @Override
    public String toString() {
        return id + " · " + titulo;
    }
}
