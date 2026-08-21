package co.edu.poligran.redsalud.escritorio.portal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Datos sintéticos del caso de estudio.
 *
 * <p>No corresponden a ninguna persona ni institución real, en coherencia con
 * las condiciones de entrega de la actividad.</p>
 */
public final class DatosSinteticos {

    private DatosSinteticos() {
    }

    public static List<Paciente> pacientes() {
        List<Paciente> lista = new ArrayList<>();
        lista.add(new Paciente("SN-100241", "Paciente sintético A", 63, "Sede 3 · Palmares", true));
        lista.add(new Paciente("SN-100582", "Paciente sintético B", 34, "Sede 1 · Central", true));
        lista.add(new Paciente("SN-100913", "Paciente sintético C", 7, "Sede 6 · Bellavista", false));
        return lista;
    }

    public static Map<String, List<Episodio>> episodios() {
        Map<String, List<Episodio>> mapa = new LinkedHashMap<>();

        List<Episodio> a = new ArrayList<>();
        a.add(new Episodio(LocalDate.of(2026, 1, 14), "Sede 3 · Palmares", "Consulta externa",
                "Control de hipertensión", "Ajuste de tratamiento. Se solicita perfil lipídico."));
        a.add(new Episodio(LocalDate.of(2026, 2, 2), "Sede 1 · Central", "Laboratorio",
                "Perfil lipídico", "Resultados dentro de rango esperado para la edad."));
        a.add(new Episodio(LocalDate.of(2026, 3, 9), "Sede 5 · La Unión", "Urgencias",
                "Dolor torácico atípico", "Electrocardiograma sin cambios agudos. Se remite a cardiología."));
        a.add(new Episodio(LocalDate.of(2026, 3, 21), "Sede 1 · Central", "Teleconsulta",
                "Cardiología de apoyo", "Se confirma conducta ambulatoria. Contrarremisión a sede de origen."));
        mapa.put("SN-100241", a);

        List<Episodio> b = new ArrayList<>();
        b.add(new Episodio(LocalDate.of(2026, 2, 18), "Sede 1 · Central", "Consulta externa",
                "Control prenatal", "Evolución normal. Se programa siguiente control."));
        b.add(new Episodio(LocalDate.of(2026, 3, 25), "Sede 2 · San Rafael", "Imágenes",
                "Ecografía obstétrica", "Hallazgos acordes con edad gestacional."));
        mapa.put("SN-100582", b);

        List<Episodio> c = new ArrayList<>();
        c.add(new Episodio(LocalDate.of(2026, 3, 4), "Sede 6 · Bellavista", "Urgencias",
                "Síndrome febril", "Manejo sintomático. Indicaciones de signos de alarma."));
        mapa.put("SN-100913", c);

        return mapa;
    }

    public static List<Remision> remisiones() {
        List<Remision> lista = new ArrayList<>();
        lista.add(new Remision("RM-0417", LocalDate.of(2026, 3, 9), "Sede 5 · La Unión",
                "Sede 1 · Central", "Cardiología", "Contrarremitida", true));
        lista.add(new Remision("RM-0422", LocalDate.of(2026, 3, 26), "Sede 2 · San Rafael",
                "Sede 1 · Central", "Ginecobstetricia", "Aceptada", true));
        lista.add(new Remision("RM-0431", LocalDate.of(2026, 4, 2), "Sede 6 · Bellavista",
                "Sede 4 · El Retiro", "Pediatría", "Enviada", false));
        lista.add(new Remision("RM-0435", LocalDate.of(2026, 4, 6), "Sede 7 · Villanueva",
                "Sede 1 · Central", "Ortopedia", "Enviada", false));
        return lista;
    }
}
