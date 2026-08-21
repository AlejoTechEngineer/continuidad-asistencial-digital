package co.edu.poligran.redsalud.escritorio.metricas;

import co.edu.poligran.redsalud.escritorio.comun.Tema;
import java.io.IOException;
import java.util.Map;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Panel del par de métricas acopladas.
 *
 * <p>Es la contraparte ejecutable de la Figura 6 y de la Tabla 7 del informe.
 * Las dos métricas se presentan siempre juntas y la interpretación se genera de
 * forma automática a partir del protocolo de lectura conjunta, de modo que no
 * dependa de la lectura selectiva de quien reporta.</p>
 */
public class MetricasView extends BorderPane {

    private static final String RUTA_DATOS = "/datos/flujo_piloto.csv";

    public MetricasView() {
        setPadding(new Insets(16));
        try {
            CalculadoraMetricas calculadora = CalculadoraMetricas.desdeRecurso(RUTA_DATOS);
            setTop(construirEncabezado(calculadora));
            setCenter(construirGraficos(calculadora));
            setBottom(construirLectura(calculadora));
        } catch (IOException | RuntimeException ex) {
            Label error = new Label("No fue posible cargar el archivo de flujo: " + ex.getMessage());
            error.setStyle("-fx-text-fill: " + Tema.ROJO + "; -fx-font-weight: bold;");
            setCenter(error);
        }
    }

    private VBox construirEncabezado(CalculadoraMetricas calculadora) {
        Label titulo = new Label("Par de métricas acopladas del piloto");
        titulo.setStyle("-fx-font-size: 17px; -fx-font-weight: bold; -fx-text-fill: " + Tema.AZUL + ";");

        Label subtitulo = new Label("Ninguna métrica se interpreta de forma aislada. "
                + "Fuente: " + RUTA_DATOS + " (" + calculadora.totalItems() + " ítems liberados).");
        subtitulo.setStyle("-fx-text-fill: " + Tema.GRIS + "; -fx-font-size: 12px;");

        Map<Integer, Double> serie = calculadora.leadTimeMedianoPorSemana();
        double ultimo = serie.isEmpty() ? 0
                : serie.values().stream().reduce((a, b) -> b).orElse(0.0);
        double verdes = calculadora.porcentajeVerdes();

        HBox tarjetas = new HBox(12,
                tarjeta("Flujo y valor", "Tiempo de ciclo mediano",
                        String.format("%.1f días", ultimo), "última semana observada", Tema.AZUL_MEDIO),
                tarjeta("Calidad y defecto", "Ejecuciones verdes por cambio",
                        String.format("%.1f %%", verdes),
                        "umbral " + CalculadoraMetricas.UMBRAL_VERDES + " % — "
                                + (verdes >= CalculadoraMetricas.UMBRAL_VERDES ? "CUMPLE" : "NO CUMPLE"),
                        verdes >= CalculadoraMetricas.UMBRAL_VERDES ? Tema.VERDE : Tema.ROJO));
        tarjetas.setPadding(new Insets(12, 0, 0, 0));

        VBox caja = new VBox(3, titulo, subtitulo, tarjetas);
        caja.setPadding(new Insets(0, 0, 12, 0));
        return caja;
    }

    private VBox tarjeta(String eje, String nombre, String valor, String nota, String color) {
        Label lblEje = new Label(eje.toUpperCase());
        lblEje.setStyle("-fx-font-size: 10px; -fx-font-weight: bold; -fx-text-fill: white;"
                + " -fx-background-color: " + color + "; -fx-padding: 2 7 2 7; -fx-background-radius: 3;");

        Label lblNombre = new Label(nombre);
        lblNombre.setStyle("-fx-font-size: 12px; -fx-text-fill: #333333;");

        Label lblValor = new Label(valor);
        lblValor.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: " + color + ";");

        Label lblNota = new Label(nota);
        lblNota.setStyle("-fx-font-size: 11px; -fx-text-fill: " + Tema.GRIS + ";");

        VBox caja = new VBox(3, lblEje, lblNombre, lblValor, lblNota);
        caja.setAlignment(Pos.CENTER_LEFT);
        caja.setPadding(new Insets(12));
        caja.setPrefWidth(300);
        caja.setStyle("-fx-background-color: " + Tema.FONDO_SUAVE + "; -fx-background-radius: 8;"
                + " -fx-border-color: #DDE3EC; -fx-border-radius: 8;");
        return caja;
    }

    private HBox construirGraficos(CalculadoraMetricas calculadora) {
        HBox fila = new HBox(12, graficoLeadTime(calculadora), graficoPorClase(calculadora));
        HBox.setHgrow(fila, Priority.ALWAYS);
        return fila;
    }

    private LineChart<String, Number> graficoLeadTime(CalculadoraMetricas calculadora) {
        CategoryAxis ejeX = new CategoryAxis();
        ejeX.setLabel("Semana de liberación");
        NumberAxis ejeY = new NumberAxis();
        ejeY.setLabel("Días");

        LineChart<String, Number> grafico = new LineChart<>(ejeX, ejeY);
        grafico.setTitle("Flujo y valor: tiempo de ciclo mediano");
        grafico.setLegendVisible(false);
        grafico.setCreateSymbols(true);

        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        for (Map.Entry<Integer, Double> entrada : calculadora.leadTimeMedianoPorSemana().entrySet()) {
            serie.getData().add(new XYChart.Data<>("S" + entrada.getKey(), entrada.getValue()));
        }
        grafico.getData().add(serie);
        HBox.setHgrow(grafico, Priority.ALWAYS);
        return grafico;
    }

    private BarChart<String, Number> graficoPorClase(CalculadoraMetricas calculadora) {
        CategoryAxis ejeX = new CategoryAxis();
        ejeX.setLabel("Clase de servicio");
        NumberAxis ejeY = new NumberAxis();
        ejeY.setLabel("Días");

        BarChart<String, Number> grafico = new BarChart<>(ejeX, ejeY);
        grafico.setTitle("Tiempo de ciclo mediano por clase de servicio");
        grafico.setLegendVisible(false);

        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        for (Map.Entry<String, Double> entrada : calculadora.leadTimeMedianoPorClase().entrySet()) {
            serie.getData().add(new XYChart.Data<>(entrada.getKey(), entrada.getValue()));
        }
        grafico.getData().add(serie);
        HBox.setHgrow(grafico, Priority.ALWAYS);
        return grafico;
    }

    private VBox construirLectura(CalculadoraMetricas calculadora) {
        CalculadoraMetricas.LecturaConjunta lectura = calculadora.interpretar();
        String color = lectura.favorable() ? Tema.VERDE : Tema.ROJO;

        Label encabezado = new Label("Lectura conjunta (protocolo de la Tabla 7 del informe)");
        encabezado.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: " + Tema.AZUL + ";");

        Label interpretacion = new Label(lectura.interpretacion());
        interpretacion.setWrapText(true);
        interpretacion.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: " + color + ";");

        Label accion = new Label(lectura.accion());
        accion.setWrapText(true);
        accion.setStyle("-fx-font-size: 12px; -fx-text-fill: #333333;");

        VBox caja = new VBox(4, encabezado, interpretacion, accion);
        caja.setPadding(new Insets(12));
        caja.setStyle("-fx-background-color: " + Tema.FONDO_SUAVE + "; -fx-background-radius: 8;"
                + " -fx-border-color: " + color + "; -fx-border-radius: 8; -fx-border-width: 0 0 0 4;");
        VBox contenedor = new VBox(caja);
        contenedor.setPadding(new Insets(12, 0, 0, 0));
        return contenedor;
    }
}
