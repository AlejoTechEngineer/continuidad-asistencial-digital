package co.edu.poligran.redsalud.escritorio.tablero;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Verifica que las políticas de flujo del ADR-001 se cumplan.
 *
 * <p>Estas pruebas son la evidencia de que el límite de trabajo en curso no es
 * una recomendación en un documento, sino una regla que el sistema hace
 * cumplir, y de que la excepción de la clase expedita es explícita y acotada.</p>
 */
class PoliticaWipTest {

    private List<Item> etapaLlena(Etapa etapa, int cantidad) {
        List<Item> items = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            items.add(new Item("IT-" + i, "ítem " + i, ClaseServicio.ESTANDAR, etapa));
        }
        return items;
    }

    @Test
    @DisplayName("Bloquea el ingreso de un ítem estándar a una etapa en su límite")
    void bloqueaCuandoLaEtapaEstaEnSuLimite() {
        Item item = new Item("IT-900", "nuevo", ClaseServicio.ESTANDAR, Etapa.ANALISIS);
        PoliticaWip.Resultado resultado = PoliticaWip.evaluar(
                item, Etapa.CONSTRUCCION, etapaLlena(Etapa.CONSTRUCCION, 3));
        assertFalse(resultado.permitido());
    }

    @Test
    @DisplayName("Permite el ingreso cuando la etapa tiene capacidad disponible")
    void permiteCuandoHayCapacidad() {
        Item item = new Item("IT-901", "nuevo", ClaseServicio.ESTANDAR, Etapa.ANALISIS);
        PoliticaWip.Resultado resultado = PoliticaWip.evaluar(
                item, Etapa.CONSTRUCCION, etapaLlena(Etapa.CONSTRUCCION, 1));
        assertTrue(resultado.permitido());
        assertFalse(resultado.excedeLimite());
    }

    @Test
    @DisplayName("La clase de conformidad excede el límite, y el exceso queda marcado")
    void laClaseExpeditaExcedeElLimiteDeFormaExplicita() {
        Item hallazgo = new Item("IT-902", "hallazgo regulatorio",
                ClaseServicio.CONFORMIDAD, Etapa.ANALISIS);
        PoliticaWip.Resultado resultado = PoliticaWip.evaluar(
                hallazgo, Etapa.CONSTRUCCION, etapaLlena(Etapa.CONSTRUCCION, 3));
        assertTrue(resultado.permitido());
        assertTrue(resultado.excedeLimite(), "El exceso debe registrarse como excepción");
    }

    @Test
    @DisplayName("La clase de integración tiene prioridad pero no excede el límite")
    void laClaseDeIntegracionNoExcedeElLimite() {
        Item incidente = new Item("IT-903", "cambio de esquema",
                ClaseServicio.INTEGRACION, Etapa.ANALISIS);
        PoliticaWip.Resultado resultado = PoliticaWip.evaluar(
                incidente, Etapa.CONSTRUCCION, etapaLlena(Etapa.CONSTRUCCION, 3));
        assertFalse(resultado.permitido());
    }

    @Test
    @DisplayName("Las etapas sin límite siempre aceptan trabajo")
    void etapasSinLimiteSiempreAceptan() {
        Item item = new Item("IT-904", "listo", ClaseServicio.ESTANDAR, Etapa.LISTO);
        PoliticaWip.Resultado resultado = PoliticaWip.evaluar(
                item, Etapa.PRODUCCION, etapaLlena(Etapa.PRODUCCION, 50));
        assertTrue(resultado.permitido());
    }

    @Test
    @DisplayName("Mover un ítem a la etapa en la que ya está se rechaza")
    void rechazaMovimientoALaMismaEtapa() {
        Item item = new Item("IT-905", "ítem", ClaseServicio.ESTANDAR, Etapa.ANALISIS);
        PoliticaWip.Resultado resultado = PoliticaWip.evaluar(
                item, Etapa.ANALISIS, etapaLlena(Etapa.ANALISIS, 1));
        assertFalse(resultado.permitido());
    }
}
