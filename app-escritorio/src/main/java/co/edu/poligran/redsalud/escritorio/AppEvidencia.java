package co.edu.poligran.redsalud.escritorio;

import co.edu.poligran.redsalud.escritorio.comun.Tema;
import co.edu.poligran.redsalud.escritorio.metricas.MetricasView;
import co.edu.poligran.redsalud.escritorio.portal.PortalView;
import co.edu.poligran.redsalud.escritorio.tablero.TableroView;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * Aplicación de escritorio que acompaña al informe técnico de la Unidad 2.
 *
 * <p>Su propósito es convertir en evidencia ejecutable tres elementos que el
 * informe describe: el tablero de flujo con límites de trabajo en curso, el par
 * de métricas acopladas y el prototipo del portal clínico con los criterios de
 * aceptación observables.</p>
 */
public class AppEvidencia extends Application {

    @Override
    public void start(Stage escenario) {
        TabPane pestanas = new TabPane();
        pestanas.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        pestanas.getTabs().add(new Tab("Tablero de flujo", new TableroView()));
        pestanas.getTabs().add(new Tab("Par de métricas", new MetricasView()));
        pestanas.getTabs().add(new Tab("Portal clínico", new PortalView()));

        Label pie = new Label("Caso académico de estudio · Datos sintéticos · "
                + "Metodologías para el Desarrollo de Software, Unidad 2");
        pie.setStyle("-fx-text-fill: " + Tema.GRIS + "; -fx-font-size: 11px;");
        pie.setPadding(new Insets(6, 14, 8, 14));

        BorderPane raiz = new BorderPane();
        raiz.setCenter(pestanas);
        raiz.setBottom(pie);

        Scene escena = new Scene(raiz, 1180, 740);
        if (getClass().getResource("/co/edu/poligran/redsalud/escritorio/tema.css") != null) {
            escena.getStylesheets()
                  .add(getClass().getResource("/co/edu/poligran/redsalud/escritorio/tema.css")
                                 .toExternalForm());
        }

        escenario.setTitle("Continuidad asistencial digital · Evidencia ejecutable");
        escenario.setScene(escena);
        escenario.setMinWidth(980);
        escenario.setMinHeight(620);
        escenario.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
