package com.proyecto.view;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.incidencia.Incidencia;
import com.proyecto.model.incidencia.TipoIncidencia;
import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class GestionIncidenciasView {

    private final Stage stage;
    private TableView<Incidencia> tablaIncidencias;
    private ObservableList<Incidencia> todasLasIncidencias;
    private static final SimpleDateFormat SDF = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public GestionIncidenciasView(Stage stage) {
        this.stage = stage;
    }

    public void mostrar() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        // SIDEBAR
        VBox sidebar = new VBox(25);
        sidebar.setPadding(new Insets(30, 20, 20, 20));
        sidebar.setStyle("-fx-background-color: " + DashboardAdminView.COLOR_BARRA_LATERAL + ";");
        sidebar.setPrefWidth(220);

        Label lblLogo = new Label("TicketMaster Admin");
        lblLogo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #E74C3C;");

        Button btnVolver = new Button("← Panel Principal");
        btnVolver.setMaxWidth(Double.MAX_VALUE);
        btnVolver.setStyle("-fx-background-color: transparent; -fx-text-fill: #A0A0A0; -fx-cursor: hand;");
        btnVolver.setOnAction(e -> new DashboardAdminView(stage).mostrar());

        sidebar.getChildren().addAll(lblLogo, btnVolver);
        root.setLeft(sidebar);


        VBox panel = new VBox(15);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblTitulo = new Label("Gestión de Incidencias");
        lblTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");


        HBox filtros = new HBox(12);
        filtros.setAlignment(Pos.CENTER_LEFT);

        ComboBox<String> cmbTipo = new ComboBox<>();
        cmbTipo.getItems().add("Todos los tipos");
        for (TipoIncidencia t : TipoIncidencia.values()) {
            cmbTipo.getItems().add(t.name());
        }
        cmbTipo.getSelectionModel().selectFirst();
        cmbTipo.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-text-fill: white;");

        DatePicker dpDesde = new DatePicker();
        dpDesde.setPromptText("Desde");

        DatePicker dpHasta = new DatePicker();
        dpHasta.setPromptText("Hasta");

        Button btnFiltrar = new Button("Filtrar");
        btnFiltrar.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white; -fx-cursor: hand; -fx-padding: 6 12;");

        Button btnLimpiar = new Button("Limpiar");
        btnLimpiar.setStyle("-fx-background-color: #7F8C8D; -fx-text-fill: white; -fx-cursor: hand; -fx-padding: 6 12;");

        filtros.getChildren().addAll(
                new Label("Tipo:") {{ setStyle("-fx-text-fill: white;"); }},
                cmbTipo,
                new Label("Desde:") {{ setStyle("-fx-text-fill: white;"); }},
                dpDesde,
                new Label("Hasta:") {{ setStyle("-fx-text-fill: white;"); }},
                dpHasta,
                btnFiltrar, btnLimpiar
        );


        tablaIncidencias = new TableView<>();
        tablaIncidencias.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-control-inner-background: " + LoginView.COLOR_TARJETA + ";");

        TableColumn<Incidencia, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getIdIncidencia()));
        colId.setPrefWidth(90);

        TableColumn<Incidencia, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getTipo() != null ? d.getValue().getTipo().name() : "N/A"));
        colTipo.setPrefWidth(130);

        TableColumn<Incidencia, String> colDesc = new TableColumn<>("Descripción");
        colDesc.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDescripcion()));
        colDesc.setPrefWidth(250);

        TableColumn<Incidencia, String> colFecha = new TableColumn<>("Fecha");
        colFecha.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getFecha() != null ? SDF.format(d.getValue().getFecha()) : "N/A"));
        colFecha.setPrefWidth(130);

        TableColumn<Incidencia, String> colEvento = new TableColumn<>("Evento afectado");
        colEvento.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getEventoAfectado() != null
                        ? d.getValue().getEventoAfectado().getNombre() : "—"));
        colEvento.setPrefWidth(150);

        TableColumn<Incidencia, String> colCompra = new TableColumn<>("Compra afectada");
        colCompra.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getCompraAfectada() != null
                        ? d.getValue().getCompraAfectada().getIdCompra() : "—"));
        colCompra.setPrefWidth(110);

        tablaIncidencias.getColumns().addAll(colId, colTipo, colDesc, colFecha, colEvento, colCompra);
        tablaIncidencias.setRowFactory(tv -> {
            TableRow<Incidencia> row = new TableRow<>();
            row.setStyle("-fx-text-background-color: white; -fx-font-size: 13px;");
            return row;
        });

        todasLasIncidencias = FXCollections.observableArrayList(GestorDatos.getInstance().getIncidencias());
        tablaIncidencias.setItems(todasLasIncidencias);
        tablaIncidencias.setPlaceholder(new Label("No hay incidencias registradas.") {{
            setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + ";");
        }});


        VBox formCard = new VBox(10);
        formCard.setPadding(new Insets(15));
        formCard.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-background-radius: 10;");

        Label lblFormTitulo = new Label("Registrar Nueva Incidencia");
        lblFormTitulo.setStyle("-fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold;");

        String fieldStyle = "-fx-background-color: " + LoginView.COLOR_FONDO_MAIN
                + "; -fx-text-fill: white; -fx-prompt-text-fill: #888;";

        ComboBox<TipoIncidencia> cmbTipoNueva = new ComboBox<>();
        cmbTipoNueva.getItems().addAll(TipoIncidencia.values());
        cmbTipoNueva.getSelectionModel().selectFirst();
        cmbTipoNueva.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + "; -fx-text-fill: white;");
        cmbTipoNueva.setMaxWidth(Double.MAX_VALUE);

        TextArea txtDescripcion = new TextArea();
        txtDescripcion.setPromptText("Descripción detallada de la incidencia...");
        txtDescripcion.setPrefRowCount(3);
        txtDescripcion.setStyle(fieldStyle);

        ComboBox<Evento> cmbEventoAfectado = new ComboBox<>();
        cmbEventoAfectado.getItems().add(null);
        cmbEventoAfectado.getItems().addAll(GestorDatos.getInstance().getEventos());
        cmbEventoAfectado.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(Evento item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item == null ? "Sin evento" : item.getNombre());
            }
        });
        cmbEventoAfectado.setButtonCell(new ListCell<>() {
            @Override protected void updateItem(Evento item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item == null ? "Sin evento" : item.getNombre());
            }
        });
        cmbEventoAfectado.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + "; -fx-text-fill: white;");
        cmbEventoAfectado.setMaxWidth(Double.MAX_VALUE);
        cmbEventoAfectado.getSelectionModel().selectFirst();

        ComboBox<Compra> cmbCompraAfectada = new ComboBox<>();
        cmbCompraAfectada.getItems().add(null);
        cmbCompraAfectada.getItems().addAll(GestorDatos.getInstance().getCompras());
        cmbCompraAfectada.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(Compra item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item == null ? "Sin compra" : item.getIdCompra());
            }
        });
        cmbCompraAfectada.setButtonCell(new ListCell<>() {
            @Override protected void updateItem(Compra item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item == null ? "Sin compra" : item.getIdCompra());
            }
        });
        cmbCompraAfectada.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + "; -fx-text-fill: white;");
        cmbCompraAfectada.setMaxWidth(Double.MAX_VALUE);
        cmbCompraAfectada.getSelectionModel().selectFirst();

        Button btnRegistrar = new Button("+ Registrar Incidencia");
        btnRegistrar.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white;"
                + "-fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 16;");

        Label lblMsgForm = new Label();
        lblMsgForm.setStyle("-fx-font-size: 12px;"); lblMsgForm.setWrapText(true);

        HBox filasForm = new HBox(15,
                new VBox(4, new Label("Tipo:") {{ setStyle("-fx-text-fill: #A0A0A0;"); }}, cmbTipoNueva),
                new VBox(4, new Label("Evento afectado:") {{ setStyle("-fx-text-fill: #A0A0A0;"); }}, cmbEventoAfectado),
                new VBox(4, new Label("Compra afectada:") {{ setStyle("-fx-text-fill: #A0A0A0;"); }}, cmbCompraAfectada)
        );
        filasForm.getChildren().forEach(n -> HBox.setHgrow(n, Priority.ALWAYS));

        formCard.getChildren().addAll(
                lblFormTitulo,
                filasForm,
                new Label("Descripción:") {{ setStyle("-fx-text-fill: #A0A0A0;"); }},
                txtDescripcion,
                btnRegistrar, lblMsgForm
        );


        btnRegistrar.setOnAction(e -> {
            String desc = txtDescripcion.getText().trim();
            if (desc.isEmpty()) {
                lblMsgForm.setStyle("-fx-text-fill: #E74C3C;");
                lblMsgForm.setText("La descripción es obligatoria.");
                return;
            }
            String id = "INC" + String.format("%03d", GestorDatos.getInstance().getIncidencias().size() + 1);
            Incidencia nueva = new Incidencia(
                    id,
                    cmbTipoNueva.getValue(),
                    desc,
                    new Date(),
                    cmbEventoAfectado.getValue(),
                    cmbCompraAfectada.getValue(),
                    null
            );
            nueva.registrarIncidencia();
            GestorDatos.getInstance().agregarIncidencia(nueva);
            todasLasIncidencias.add(nueva);
            txtDescripcion.clear();
            lblMsgForm.setStyle("-fx-text-fill: #2ECC71;");
            lblMsgForm.setText("Incidencia " + id + " registrada correctamente.");
        });


        btnFiltrar.setOnAction(e -> {
            String tipoSel    = cmbTipo.getValue();
            LocalDate desde   = dpDesde.getValue();
            LocalDate hasta   = dpHasta.getValue();

            List<Incidencia> filtradas = GestorDatos.getInstance().getIncidencias().stream()
                    .filter(i -> tipoSel.equals("Todos los tipos")
                            || (i.getTipo() != null && i.getTipo().name().equals(tipoSel)))
                    .filter(i -> {
                        if (i.getFecha() == null) return true;
                        LocalDate fi = i.getFecha().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                        boolean ok = true;
                        if (desde != null) ok = ok && !fi.isBefore(desde);
                        if (hasta != null) ok = ok && !fi.isAfter(hasta);
                        return ok;
                    })
                    .collect(Collectors.toList());

            tablaIncidencias.setItems(FXCollections.observableArrayList(filtradas));
        });

        btnLimpiar.setOnAction(e -> {
            cmbTipo.getSelectionModel().selectFirst();
            dpDesde.setValue(null);
            dpHasta.setValue(null);
            tablaIncidencias.setItems(todasLasIncidencias);
        });

        VBox.setVgrow(tablaIncidencias, Priority.ALWAYS);
        panel.getChildren().addAll(lblTitulo, filtros, tablaIncidencias, formCard);
        root.setCenter(panel);

        stage.setScene(new Scene(root, 1200, 750));
    }
}
