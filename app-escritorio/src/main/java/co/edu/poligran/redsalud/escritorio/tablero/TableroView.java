package co.edu.poligran.redsalud.escritorio.tablero;

import co.edu.poligran.redsalud.escritorio.comun.Tema;
import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;

/**
 * Tablero de flujo con límites de trabajo en curso y clases de servicio.
 *
 * <p>Es la contraparte ejecutable de la Figura 5 del informe: permite mover
 * ítems entre etapas arrastrándolos y hace cumplir en tiempo real las políticas
 * de flujo registradas en el ADR-001.</p>
 */
public class TableroView extends BorderPane {

    private final ObservableList<Item> items = FXCollections.observableArrayList();
    private final Label bitacora = new Label("Arrastre un ítem entre columnas para simular el flujo.");
    private final HBox columnas = new HBox(10);
    private int consecutivo = 1;

    public TableroView() {
        setPadding(new Insets(16));
        setTop(construirEncabezado());
        setCenter(construirColumnas());
        setBottom(construirPie());
        cargarDatosIniciales();
        redibujar();
    }

    /* ------------------------- construcción de la vista ------------------------- */

    private VBox construirEncabezado() {
        Label titulo = new Label("Tablero de flujo con límites de trabajo en curso");
        titulo.setStyle("-fx-font-size: 17px; -fx-font-weight: bold; -fx-text-fill: " + Tema.AZUL + ";");

        Label subtitulo = new Label(
                "Los límites reproducen el ADR-001. Solo la clase Conformidad puede excederlos.");
        subtitulo.setStyle("-fx-text-fill: " + Tema.GRIS + "; -fx-font-size: 12px;");

        VBox caja = new VBox(3, titulo, subtitulo, construirBarraAlta());
        caja.setPadding(new Insets(0, 0, 12, 0));
        return caja;
    }

    private HBox construirBarraAlta() {
        TextField campoTitulo = new TextField();
        campoTitulo.setPromptText("Título del nuevo ítem");
        campoTitulo.setPrefWidth(280);

        ComboBox<ClaseServicio> combo = new ComboBox<>();
        combo.getItems().setAll(ClaseServicio.values());
        combo.getSelectionModel().select(ClaseServicio.ESTANDAR);
        combo.setTooltip(new Tooltip("Clase de servicio del ítem"));

        Button agregar = new Button("Agregar al backlog");
        agregar.setStyle("-fx-background-color: " + Tema.AZUL_MEDIO + "; -fx-text-fill: white;");
        agregar.setOnAction(e -> {
            String texto = campoTitulo.getText() == null ? "" : campoTitulo.getText().trim();
            if (texto.isEmpty()) {
                texto = "Ítem sin título";
            }
            items.add(new Item(String.format("IT-%03d", ++consecutivo + 100),
                    texto, combo.getValue(), Etapa.BACKLOG));
            campoTitulo.clear();
            registrar("Ítem agregado al backlog priorizado.");
            redibujar();
        });

        HBox barra = new HBox(8, campoTitulo, combo, agregar);
        barra.setAlignment(Pos.CENTER_LEFT);
        barra.setPadding(new Insets(10, 0, 0, 0));
        return barra;
    }

    private ScrollPane construirColumnas() {
        columnas.setFillHeight(true);
        ScrollPane scroll = new ScrollPane(columnas);
        scroll.setFitToHeight(true);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent;");
        return scroll;
    }

    private VBox construirPie() {
        bitacora.setWrapText(true);
        bitacora.setStyle("-fx-text-fill: " + Tema.AZUL + "; -fx-font-size: 12px;");

        Label leyenda = new Label("Clases de servicio:   "
                + "Conformidad — expedita, puede exceder el límite   |   "
                + "Integración — prioridad alta   |   Estándar — orden de llegada");
        leyenda.setStyle("-fx-text-fill: " + Tema.GRIS + "; -fx-font-size: 11px;");

        VBox caja = new VBox(4, bitacora, leyenda);
        caja.setPadding(new Insets(12, 0, 0, 0));
        return caja;
    }

    /* ------------------------------ lógica de flujo ----------------------------- */

    private List<Item> porEtapa(Etapa etapa) {
        List<Item> resultado = new ArrayList<>();
        for (Item item : items) {
            if (item.getEtapa() == etapa) {
                resultado.add(item);
            }
        }
        return resultado;
    }

    private void mover(String idItem, Etapa destino) {
        Item item = null;
        for (Item candidato : items) {
            if (candidato.getId().equals(idItem)) {
                item = candidato;
                break;
            }
        }
        if (item == null) {
            return;
        }

        PoliticaWip.Resultado resultado = PoliticaWip.evaluar(item, destino, porEtapa(destino));
        if (resultado.permitido()) {
            item.setEtapa(destino);
            registrar(resultado.mensaje());
            if (resultado.excedeLimite()) {
                bitacora.setStyle("-fx-text-fill: " + Tema.AMBAR + "; -fx-font-size: 12px; -fx-font-weight: bold;");
            }
        } else {
            registrar(resultado.mensaje());
            bitacora.setStyle("-fx-text-fill: " + Tema.ROJO + "; -fx-font-size: 12px; -fx-font-weight: bold;");
        }
        redibujar();
    }

    private void registrar(String mensaje) {
        bitacora.setStyle("-fx-text-fill: " + Tema.AZUL + "; -fx-font-size: 12px;");
        bitacora.setText(mensaje);
    }

    /* ------------------------------- renderizado -------------------------------- */

    private void redibujar() {
        columnas.getChildren().clear();
        for (Etapa etapa : Etapa.values()) {
            columnas.getChildren().add(construirColumna(etapa));
        }
    }

    private VBox construirColumna(Etapa etapa) {
        List<Item> contenido = porEtapa(etapa);
        boolean saturada = etapa.tieneLimite() && contenido.size() >= etapa.getLimiteWip();

        Label encabezado = new Label(etapa.getEncabezado());
        encabezado.setWrapText(true);
        encabezado.setTextAlignment(TextAlignment.CENTER);
        encabezado.setMaxWidth(Double.MAX_VALUE);
        encabezado.setAlignment(Pos.CENTER);
        encabezado.setPadding(new Insets(8));
        String colorEncabezado = saturada ? Tema.ROJO : Tema.AZUL_MEDIO;
        encabezado.setStyle("-fx-background-color: " + colorEncabezado
                + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 12px;"
                + " -fx-background-radius: 6;");

        Label contador = new Label(etapa.tieneLimite()
                ? contenido.size() + " / " + etapa.getLimiteWip()
                : contenido.size() + " ítems");
        contador.setStyle("-fx-font-size: 11px; -fx-text-fill: "
                + (saturada ? Tema.ROJO : Tema.GRIS) + ";");

        VBox tarjetas = new VBox(6);
        for (Item item : contenido) {
            tarjetas.getChildren().add(construirTarjeta(item));
        }

        VBox columna = new VBox(6, encabezado, contador, tarjetas);
        columna.setPrefWidth(190);
        columna.setMinWidth(170);
        columna.setPadding(new Insets(8));
        columna.setStyle("-fx-background-color: " + Tema.FONDO_SUAVE
                + "; -fx-background-radius: 8; -fx-border-color: #DDE3EC; -fx-border-radius: 8;");
        HBox.setHgrow(columna, Priority.ALWAYS);

        columna.setOnDragOver((DragEvent evento) -> {
            if (evento.getGestureSource() != columna && evento.getDragboard().hasString()) {
                evento.acceptTransferModes(TransferMode.MOVE);
            }
            evento.consume();
        });
        columna.setOnDragDropped((DragEvent evento) -> {
            Dragboard tablero = evento.getDragboard();
            boolean exito = false;
            if (tablero.hasString()) {
                mover(tablero.getString(), etapa);
                exito = true;
            }
            evento.setDropCompleted(exito);
            evento.consume();
        });

        return columna;
    }

    private VBox construirTarjeta(Item item) {
        Label id = new Label(item.getId());
        id.setStyle("-fx-font-size: 10px; -fx-text-fill: " + Tema.GRIS + ";");

        Label titulo = new Label(item.getTitulo());
        titulo.setWrapText(true);
        titulo.setStyle("-fx-font-size: 11px; -fx-text-fill: #333333;");

        Label clase = new Label("◆ " + item.getClase().getEtiqueta());
        clase.setStyle("-fx-font-size: 10px; -fx-font-weight: bold; -fx-text-fill: "
                + item.getClase().getColor() + ";");

        VBox tarjeta = new VBox(3, id, titulo, clase);
        tarjeta.setPadding(new Insets(7));
        tarjeta.setStyle("-fx-background-color: white; -fx-background-radius: 5;"
                + " -fx-border-color: #C9D2DE; -fx-border-radius: 5;");
        Tooltip.install(tarjeta, new Tooltip(item.getClase().getPolitica()
                + "\nArrastre la tarjeta a otra columna, o haga doble clic para elegir destino."));

        tarjeta.setOnDragDetected(evento -> {
            Dragboard tablero = tarjeta.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent contenido = new ClipboardContent();
            contenido.putString(item.getId());
            tablero.setContent(contenido);
            evento.consume();
        });

        tarjeta.setOnMouseClicked(evento -> {
            if (evento.getClickCount() == 2) {
                elegirDestino(item);
            }
        });

        return tarjeta;
    }

    /** Alternativa al arrastre, útil cuando la ventana es pequeña. */
    private void elegirDestino(Item item) {
        List<Etapa> opciones = new ArrayList<>();
        for (Etapa etapa : Etapa.values()) {
            if (etapa != item.getEtapa()) {
                opciones.add(etapa);
            }
        }
        ChoiceDialog<Etapa> dialogo = new ChoiceDialog<>(opciones.get(0), opciones);
        dialogo.setTitle("Mover ítem");
        dialogo.setHeaderText("Mover " + item.getId() + " a otra etapa del flujo");
        dialogo.setContentText("Etapa destino:");
        dialogo.showAndWait().ifPresent(destino -> mover(item.getId(), destino));
    }

    /* ------------------------------ datos iniciales ----------------------------- */

    private void cargarDatosIniciales() {
        agregar("Priorizar reglas de remisión por especialidad", ClaseServicio.ESTANDAR, Etapa.BACKLOG);
        agregar("Definir criterios de aceptación de teleconsulta", ClaseServicio.ESTANDAR, Etapa.BACKLOG);
        agregar("Mapear campos de admisión de la sede 4", ClaseServicio.ESTANDAR, Etapa.BACKLOG);
        agregar("Diseñar adaptador anticorrupción sede 5", ClaseServicio.INTEGRACION, Etapa.ANALISIS);
        agregar("Historia clínica unificada: consulta base", ClaseServicio.ESTANDAR, Etapa.ANALISIS);
        agregar("Cambio de esquema FHIR en recurso Encounter", ClaseServicio.INTEGRACION, Etapa.CONSTRUCCION);
        agregar("Remisión: acuse de recibo", ClaseServicio.ESTANDAR, Etapa.CONSTRUCCION);
        agregar("Operación degradada con marca de tiempo", ClaseServicio.ESTANDAR, Etapa.CONSTRUCCION);
        agregar("Hallazgo: bitácora sin campo de rol", ClaseServicio.CONFORMIDAD, Etapa.CONFORMIDAD);
        agregar("Consentimiento informado digital", ClaseServicio.ESTANDAR, Etapa.CONFORMIDAD);
        agregar("Conmutador de teleconsulta sede 2", ClaseServicio.ESTANDAR, Etapa.LISTO);
        agregar("Consulta de historia clínica sede 1", ClaseServicio.ESTANDAR, Etapa.PRODUCCION);
        agregar("Bitácora de accesos inmutable", ClaseServicio.CONFORMIDAD, Etapa.PRODUCCION);
    }

    private void agregar(String titulo, ClaseServicio clase, Etapa etapa) {
        items.add(new Item(String.format("IT-%03d", consecutivo++), titulo, clase, etapa));
    }
}
