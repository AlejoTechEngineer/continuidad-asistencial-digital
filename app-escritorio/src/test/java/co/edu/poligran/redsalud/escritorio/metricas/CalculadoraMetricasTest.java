package co.edu.poligran.redsalud.escritorio.metricas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Verifica que el cálculo del par de métricas en la aplicación coincida con el
 * script publicado en {@code metricas/calcular_metricas.py}. Si ambos
 * divergieran, la evidencia del informe dejaría de ser reproducible.
 */
class CalculadoraMetricasTest {

    private CalculadoraMetricas calculadora;

    @BeforeEach
    void cargar() throws IOException {
        calculadora = CalculadoraMetricas.desdeRecurso("/datos/flujo_piloto.csv");
    }

    @Test
    @DisplayName("Carga la totalidad de los ítems liberados del piloto")
    void cargaTodosLosItems() {
        assertEquals(44, calculadora.totalItems());
    }

    @Test
    @DisplayName("El porcentaje de ejecuciones verdes coincide con el script de referencia")
    void porcentajeVerdesCoincide() {
        assertEquals(86.3, calculadora.porcentajeVerdes(), 0.05);
    }

    @Test
    @DisplayName("Supera el umbral de la función de aptitud del ADR-002")
    void superaElUmbral() {
        assertTrue(calculadora.porcentajeVerdes() >= CalculadoraMetricas.UMBRAL_VERDES);
    }

    @Test
    @DisplayName("Desagrega el tiempo de ciclo por las tres clases de servicio")
    void desagregaPorClase() {
        Map<String, Double> porClase = calculadora.leadTimeMedianoPorClase();
        assertEquals(3, porClase.size());
        assertTrue(porClase.containsKey("conformidad"));
        assertTrue(porClase.containsKey("integracion"));
        assertTrue(porClase.containsKey("estandar"));
    }

    @Test
    @DisplayName("La clase expedita resuelve más rápido que la estándar")
    void laClaseExpeditaEsMasRapida() {
        Map<String, Double> porClase = calculadora.leadTimeMedianoPorClase();
        assertTrue(porClase.get("conformidad") < porClase.get("estandar"));
    }

    @Test
    @DisplayName("La lectura conjunta interpreta ambas métricas, no una sola")
    void lecturaConjuntaFavorable() {
        CalculadoraMetricas.LecturaConjunta lectura = calculadora.interpretar();
        assertTrue(lectura.favorable());
        assertFalse(lectura.accion().isBlank());
    }
}
