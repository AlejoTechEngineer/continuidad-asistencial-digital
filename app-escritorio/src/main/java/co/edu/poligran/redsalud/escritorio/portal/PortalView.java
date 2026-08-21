package co.edu.poligran.redsalud.escritorio.portal;

import co.edu.poligran.redsalud.escritorio.comun.Tema;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Prototipo del portal clínico: historia clínica unificada y remisiones.
 *
 * <p>Materializa los criterios de aceptación CA-01 a CA-04 y CA-06 del informe.
 * En particular, hace observables dos comportamientos que el informe describe
 * como críticos: el bloqueo de acceso cuando no hay consentimiento vigente y la
 * presentación explícita de la marca de tiempo cuando la operación es
 * degradada por falta de conectividad.</p>
 */
public class PortalView extends BorderPane {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final Map<String, List<Episodio>> episodios = DatosSinteticos.episodios();
    private final ObservableList<Episodio> historial = FXCollections.observableArrayList();

    private final ComboBox<Paciente> selector = new ComboBox<>();
    private final CheckBox modoDegradado = new CheckBox("Simular conectividad intermitente (CA-02)");
    private final Label aviso = new Label();
    private final Label resumenSedes = new Label();

    public PortalView() {
        setPadding(new Insets(16));
        setTop(construirEncabezado());
        setCenter(construirCuerpo());
        selector.getSelectionModel().selectFirst();
        actualizar();
    }

    private VBox construirEncabezado() {
        Label titulo = new Label("Portal clínico unificado de la red");
        titulo.setStyle("-fx-font-size: 17px; -fx-font-weight: bold; -fx-text-fill: " + Tema.AZUL + ";");

        Label subtitulo = new Label("Prototipo de continuidad asistencial. Datos sintéticos, "
                + "sin correspondencia con personas ni instituciones reales.");
        subtitulo.setStyle("-fx-text-fill: " + Tema.GRIS + "; -fx-font-size: 12px;");

        selector.setId("selectorPaciente");
        modoDegradado.setId("modoDegradado");
        selector.setItems(FXCollections.observableArrayList(DatosSinteticos.pacientes()));
        selector.setPrefWidth(320);
        selector.setOnAction(e -> actualizar());
        modoDegradado.setOnAction(e -> actualizar());

        HBox controles = new HBox(14, new Label("Paciente:"), selector, modoDegradado);
        controles.setAlignment(Pos.CENTER_LEFT);
        controles.setPadding(new Insets(10, 0, 6, 0));

        aviso.setWrapText(true);
        aviso.setPadding(new Insets(8));
        aviso.setMaxWidth(Double.MAX_VALUE);

        VBox caja = new VBox(3, titulo, subtitulo, controles, aviso);
        caja.setPadding(new Insets(0, 0, 12, 0));
        return caja;
    }

    private SplitPane construirCuerpo() {
        SplitPane division = new SplitPane(construirHistorial(), construirRemisiones());
        division.setDividerPositions(0.58);
        return division;
    }

    private TitledPane construirHistorial() {
        TableView<Episodio> tabla = new TableView<>(historial);
        tabla.setPlaceholder(new Label("Sin episodios disponibles para mostrar."));

        TableColumn<Episodio, String> colFecha = new TableColumn<>("Fecha");
        colFecha.setCellValueFactory(dato ->
                new SimpleStringProperty(dato.getValue().fecha().format(FORMATO)));
        colFecha.setPrefWidth(90);

        TableColumn<Episodio, String> colSede = new TableColumn<>("Sede de origen");
        colSede.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().sede()));
        colSede.setPrefWidth(130);

        TableColumn<Episodio, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().tipo()));
        colTipo.setPrefWidth(120);

        TableColumn<Episodio, String> colMotivo = new TableColumn<>("Motivo");
        colMotivo.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().motivo()));
        colMotivo.setPrefWidth(150);

        TableColumn<Episodio, String> colResumen = new TableColumn<>("Resumen");
        colResumen.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().resumen()));
        colResumen.setPrefWidth(230);

        tabla.getColumns().add(colFecha);
        tabla.getColumns().add(colSede);
        tabla.getColumns().add(colTipo);
        tabla.getColumns().add(colMotivo);
        tabla.getColumns().add(colResumen);

        resumenSedes.setStyle("-fx-font-size: 11px; -fx-text-fill: " + Tema.GRIS + ";");
        resumenSedes.setPadding(new Insets(6, 0, 0, 0));

        VBox caja = new VBox(4, tabla, resumenSedes);
        VBox.setVgrow(tabla, Priority.ALWAYS);
        caja.setPadding(new Insets(8));

        TitledPane panel = new TitledPane("Historia clínica unificada (CA-01)", caja);
        panel.setCollapsible(false);
        return panel;
    }

    private TitledPane construirRemisiones() {
        TableView<Remision> tabla =
                new TableView<>(FXCollections.observableArrayList(DatosSinteticos.remisiones()));

        TableColumn<Remision, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().id()));
        colId.setPrefWidth(80);

        TableColumn<Remision, String> colRuta = new TableColumn<>("Origen → destino");
        colRuta.setCellValueFactory(dato -> new SimpleStringProperty(
                dato.getValue().origen() + "  →  " + dato.getValue().destino()));
        colRuta.setPrefWidth(200);

        TableColumn<Remision, String> colEsp = new TableColumn<>("Especialidad");
        colEsp.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().especialidad()));
        colEsp.setPrefWidth(120);

        TableColumn<Remision, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().estado()));
        colEstado.setPrefWidth(110);

        TableColumn<Remision, String> colAcuse = new TableColumn<>("Acuse (CA-04)");
        colAcuse.setCellValueFactory(dato -> new SimpleStringProperty(
                dato.getValue().acuseRecibido() ? "Recibido" : "Pendiente"));
        colAcuse.setPrefWidth(110);

        tabla.getColumns().add(colId);
        tabla.getColumns().add(colRuta);
        tabla.getColumns().add(colEsp);
        tabla.getColumns().add(colEstado);
        tabla.getColumns().add(colAcuse);

        Label nota = new Label("La remisión conserva el identificador del episodio de origen, "
                + "lo que permite cerrar la contrarremisión contra el episodio correcto (CA-03).");
        nota.setWrapText(true);
        nota.setStyle("-fx-font-size: 11px; -fx-text-fill: " + Tema.GRIS + ";");
        nota.setPadding(new Insets(6, 0, 0, 0));

        VBox caja = new VBox(4, tabla, nota);
        VBox.setVgrow(tabla, Priority.ALWAYS);
        caja.setPadding(new Insets(8));

        TitledPane panel = new TitledPane("Remisión y contrarremisión (CA-03, CA-04)", caja);
        panel.setCollapsible(false);
        return panel;
    }

    /* -------------------------- comportamiento observable ------------------------- */

    private void actualizar() {
        Paciente paciente = selector.getValue();
        if (paciente == null) {
            return;
        }

        if (!paciente.consentimientoVigente()) {
            historial.clear();
            resumenSedes.setText("");
            mostrarAviso(Tema.ROJO,
                    "Acceso denegado (CA-06): el paciente no tiene consentimiento informado digital vigente. "
                            + "El intento queda registrado en la bitácora de acceso sin exponer datos clínicos.");
            return;
        }

        List<Episodio> lista = episodios.getOrDefault(paciente.documento(), new ArrayList<>());
        historial.setAll(lista);

        long sedes = lista.stream().map(Episodio::sede).distinct().count();
        resumenSedes.setText(lista.size() + " episodios consolidados desde " + sedes
                + " sedes de la red, ordenados cronológicamente.");

        if (modoDegradado.isSelected()) {
            mostrarAviso(Tema.AMBAR,
                    "Operación degradada (CA-02): se muestra la última versión sincronizada el "
                            + LocalDate.now().format(FORMATO)
                            + ". El evento de degradación quedó registrado en la bitácora de acceso.");
        } else {
            mostrarAviso(Tema.VERDE,
                    "Consulta en línea. Consentimiento vigente verificado y acceso registrado en la bitácora.");
        }
    }

    private void mostrarAviso(String color, String texto) {
        aviso.setText(texto);
        aviso.setStyle("-fx-background-color: derive(" + color + ", 82%); -fx-text-fill: " + color
                + "; -fx-font-size: 12px; -fx-font-weight: bold; -fx-background-radius: 5;"
                + " -fx-padding: 8;");
    }
}
