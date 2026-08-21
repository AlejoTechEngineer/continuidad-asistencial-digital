package co.edu.poligran.redsalud.escritorio.metricas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Calcula el par de métricas acopladas del informe.
 *
 * <p>Reproduce exactamente la lógica del script publicado en {@code metricas/}
 * del repositorio, de modo que la aplicación de escritorio y la verificación
 * automatizada del pipeline no puedan divergir.</p>
 */
public final class CalculadoraMetricas {

    /** Umbral de la función de aptitud definida en el ADR-002. */
    public static final double UMBRAL_VERDES = 85.0;

    private final List<RegistroFlujo> registros;

    public CalculadoraMetricas(List<RegistroFlujo> registros) {
        this.registros = List.copyOf(registros);
    }

    /** Carga el archivo de flujo desde el classpath. */
    public static CalculadoraMetricas desdeRecurso(String ruta) throws IOException {
        List<RegistroFlujo> filas = new ArrayList<>();
        InputStream entrada = CalculadoraMetricas.class.getResourceAsStream(ruta);
        if (entrada == null) {
            throw new IOException("No se encontró el recurso de datos: " + ruta);
        }
        try (BufferedReader lector =
                     new BufferedReader(new InputStreamReader(entrada, StandardCharsets.UTF_8))) {
            String linea = lector.readLine(); // encabezado
            while ((linea = lector.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                String[] campos = linea.split(",");
                if (campos.length < 6) {
                    continue;
                }
                filas.add(new RegistroFlujo(
                        campos[0].trim(),
                        campos[1].trim(),
                        LocalDate.parse(campos[2].trim()),
                        LocalDate.parse(campos[3].trim()),
                        Integer.parseInt(campos[4].trim()),
                        Integer.parseInt(campos[5].trim())));
            }
        }
        return new CalculadoraMetricas(filas);
    }

    public List<RegistroFlujo> getRegistros() {
        return registros;
    }

    public int totalItems() {
        return registros.size();
    }

    /** Métrica de calidad y defecto: porcentaje de ejecuciones verdes por cambio. */
    public double porcentajeVerdes() {
        int total = 0;
        int verdes = 0;
        for (RegistroFlujo r : registros) {
            total += r.ejecuciones();
            verdes += r.ejecucionesVerdes();
        }
        if (total == 0) {
            return 0;
        }
        return Math.round(1000.0 * verdes / total) / 10.0;
    }

    /** Métrica de flujo y valor: tiempo de ciclo mediano por semana de liberación. */
    public Map<Integer, Double> leadTimeMedianoPorSemana() {
        Map<Integer, List<Long>> agrupado = new LinkedHashMap<>();
        for (RegistroFlujo r : registros) {
            int semana = r.liberacion().getDayOfYear() / 7;
            agrupado.computeIfAbsent(semana, k -> new ArrayList<>()).add(r.leadTimeDias());
        }
        Map<Integer, Double> resultado = new LinkedHashMap<>();
        List<Integer> semanas = new ArrayList<>(agrupado.keySet());
        Collections.sort(semanas);
        for (Integer semana : semanas) {
            resultado.put(semana, mediana(agrupado.get(semana)));
        }
        return resultado;
    }

    /** Tiempo de ciclo mediano desagregado por clase de servicio. */
    public Map<String, Double> leadTimeMedianoPorClase() {
        Map<String, List<Long>> agrupado = new LinkedHashMap<>();
        for (RegistroFlujo r : registros) {
            agrupado.computeIfAbsent(r.claseServicio(), k -> new ArrayList<>()).add(r.leadTimeDias());
        }
        Map<String, Double> resultado = new LinkedHashMap<>();
        for (Map.Entry<String, List<Long>> entrada : agrupado.entrySet()) {
            resultado.put(entrada.getKey(), mediana(entrada.getValue()));
        }
        return resultado;
    }

    private static double mediana(List<Long> valores) {
        List<Long> copia = new ArrayList<>(valores);
        Collections.sort(copia);
        int n = copia.size();
        if (n == 0) {
            return 0;
        }
        if (n % 2 == 1) {
            return copia.get(n / 2);
        }
        return (copia.get(n / 2 - 1) + copia.get(n / 2)) / 2.0;
    }

    /**
     * Aplica el protocolo de lectura conjunta descrito en la Tabla 7 del informe.
     * Ninguna métrica se interpreta de forma aislada.
     */
    public LecturaConjunta interpretar() {
        Map<Integer, Double> serie = leadTimeMedianoPorSemana();
        List<Double> valores = new ArrayList<>(serie.values());
        if (valores.isEmpty()) {
            return new LecturaConjunta("Sin datos suficientes", "Cargue un archivo de flujo válido.", false);
        }
        double primero = valores.get(0);
        double ultimo = valores.get(valores.size() - 1);
        boolean flujoMejora = ultimo <= primero;
        boolean calidadOk = porcentajeVerdes() >= UMBRAL_VERDES;

        if (flujoMejora && calidadOk) {
            return new LecturaConjunta(
                    "El flujo mejora sin sacrificar calidad",
                    "Acción prevista: sostener las políticas de flujo vigentes.", true);
        }
        if (flujoMejora) {
            return new LecturaConjunta(
                    "Se está acelerando degradando la verificación",
                    "Acción prevista: activar la clase de servicio Conformidad y revisar el ADR-002.", false);
        }
        if (calidadOk) {
            return new LecturaConjunta(
                    "Verificación más exigente aún no absorbida por el flujo",
                    "Acción prevista: revisar los límites de trabajo en curso; puede ser transitorio.", true);
        }
        return new LecturaConjunta(
                "Deterioro simultáneo en ambos ejes",
                "Acción prevista: reabrir el ADR-001 en el punto de reevaluación.", false);
    }

    /** Resultado de la lectura conjunta del par de métricas. */
    public record LecturaConjunta(String interpretacion, String accion, boolean favorable) {
    }
}
