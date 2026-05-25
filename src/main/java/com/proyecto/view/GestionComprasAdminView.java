package com.proyecto.view;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.ubicacion.Asiento;
import com.proyecto.model.ubicacion.EstadoAsiento;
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
import java.util.List;
import java.util.stream.Collectors;

public class GestionComprasAdminView {

    private final Stage stage;
    private TableView<Compra> tablaCompras;
    private ObservableList<Compra> todasLasCompras;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public GestionComprasAdminView(Stage stage) {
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

        // PANEL CENTRAL
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblTitulo = new Label("Gestión de Compras");
        lblTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        // FILTROS
        HBox filtros = new HBox(12);
        filtros.setAlignment(Pos.CENTER_LEFT);

        TextField txtBuscar = new TextField();
        txtBuscar.setPromptText("Buscar por ID o usuario...");
        txtBuscar.setPrefWidth(220);
        txtBuscar.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-text-fill: white; -fx-prompt-text-fill: #888;");

        ComboBox<String> cmbEstado = new ComboBox<>();
        cmbEstado.getItems().addAll("Todos los estados", "Creada", "Pagada", "Confirmada", "Cancelada", "Reembolsada", "Incidencia");
        cmbEstado.getSelectionModel().selectFirst();
        cmbEstado.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-text-fill: white;");

        Button btnFiltrar = new Button("Filtrar");
        btnFiltrar.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white; -fx-cursor: hand;");

        Button btnLimpiar = new Button("Limpiar");
        btnLimpiar.setStyle("-fx-background-color: #7F8C8D; -fx-text-fill: white; -fx-cursor: hand;");

        filtros.getChildren().addAll(new Label("🔍") {{setStyle("-fx-text-fill: white;");}}, txtBuscar, cmbEstado, btnFiltrar, btnLimpiar);

        // TABLA
        tablaCompras = new TableView<>();
        tablaCompras.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-control-inner-background: " + LoginView.COLOR_TARJETA + ";");

        TableColumn<Compra, String> colId = new TableColumn<>("Código");
        colId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getIdCompra()));
        colId.setPrefWidth(80);

        TableColumn<Compra, String> colUsuario = new TableColumn<>("Usuario");
        colUsuario.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getUsuario() != null ? d.getValue().getUsuario().getNombre() : "N/A"));
        colUsuario.setPrefWidth(160);

        TableColumn<Compra, String> colEvento = new TableColumn<>("Evento");
        colEvento.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getEvento() != null ? d.getValue().getEvento().getNombre() : "N/A"));
        colEvento.setPrefWidth(160);

        TableColumn<Compra, String> colFecha = new TableColumn<>("Fecha");
        colFecha.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getFecha() != null ? DATE_FORMAT.format(d.getValue().getFecha()) : "N/A"));
        colFecha.setPrefWidth(130);

        TableColumn<Compra, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getEstado() != null ? d.getValue().getEstado().getDescripcion() : "Pendiente"));
        colEstado.setPrefWidth(180);

        TableColumn<Compra, String> colTotal = new TableColumn<>("Total");
        colTotal.setCellValueFactory(d -> new SimpleStringProperty("$" + String.format("%,.0f", d.getValue().getTotal())));
        colTotal.setPrefWidth(100);

        tablaCompras.getColumns().addAll(colId, colUsuario, colEvento, colFecha, colEstado, colTotal);

        tablaCompras.setRowFactory(tv -> {
            TableRow<Compra> row = new TableRow<>();
            row.setStyle("-fx-text-background-color: white; -fx-font-size: 13px;");
            return row;
        });

        List<Compra> compras = GestorDatos.getInstance().getCompras();
        todasLasCompras = FXCollections.observableArrayList(compras);
        tablaCompras.setItems(todasLasCompras);

        // ACCIONES
        HBox acciones = new HBox(12);
        acciones.setAlignment(Pos.CENTER_LEFT);

        Button btnCancelar    = new Button("❌ Cancelar compra");
        Button btnReembolsar  = new Button("💰 Registrar reembolso");
        Button btnConfirmar   = new Button("✅ Confirmar compra");
        Button btnReasignar   = new Button("🔄 Reasignar asiento");

        String btnStyle = "-fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 12;";
        btnCancelar.setStyle("-fx-background-color: #E74C3C;" + btnStyle);
        btnReembolsar.setStyle("-fx-background-color: #F39C12;" + btnStyle);
        btnConfirmar.setStyle("-fx-background-color: #2ECC71;" + btnStyle);
        btnReasignar.setStyle("-fx-background-color: #3498DB;" + btnStyle);

        Label lblFeedback = new Label();
        lblFeedback.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");
        lblFeedback.setWrapText(true);

        btnCancelar.setOnAction(e -> {
            Compra sel = tablaCompras.getSelectionModel().getSelectedItem();
            if (sel == null) { mostrarMsg(lblFeedback, "Selecciona una compra.", false); return; }
            sel.cancelarCompra();
            // Liberar asientos
            for (var entrada : sel.getItems()) {
                if (entrada.getAsiento() != null) entrada.getAsiento().cambiarEstadoAsiento(EstadoAsiento.DISPONIBLE);
            }
            tablaCompras.refresh();
            mostrarMsg(lblFeedback, "Compra " + sel.getIdCompra() + " cancelada.", true);
        });

        btnReembolsar.setOnAction(e -> {
            Compra sel = tablaCompras.getSelectionModel().getSelectedItem();
            if (sel == null) { mostrarMsg(lblFeedback, "Selecciona una compra.", false); return; }
            if (sel.getEstado() != null) sel.getEstado().reembolsar(sel);
            if (sel.getPago() != null) sel.getPago().procesarReembolso();
            tablaCompras.refresh();
            mostrarMsg(lblFeedback, "Reembolso registrado para " + sel.getIdCompra() + ".", true);
        });

        btnConfirmar.setOnAction(e -> {
            Compra sel = tablaCompras.getSelectionModel().getSelectedItem();
            if (sel == null) { mostrarMsg(lblFeedback, "Selecciona una compra.", false); return; }
            if (sel.getEstado() != null) sel.getEstado().confirmar(sel);
            tablaCompras.refresh();
            mostrarMsg(lblFeedback, "Compra " + sel.getIdCompra() + " confirmada.", true);
        });

        btnReasignar.setOnAction(e -> {
            Compra sel = tablaCompras.getSelectionModel().getSelectedItem();
            if (sel == null) { mostrarMsg(lblFeedback, "Selecciona una compra.", false); return; }
            mostrarDialogoReasignar(sel, lblFeedback);
        });

        acciones.getChildren().addAll(btnCancelar, btnReembolsar, btnConfirmar, btnReasignar);

        // LÓGICA FILTRADO
        btnFiltrar.setOnAction(e -> {
            String busq = txtBuscar.getText().trim().toLowerCase();
            String estSel = cmbEstado.getValue();
            ObservableList<Compra> filtradas = FXCollections.observableArrayList();
            for (Compra c : todasLasCompras) {
                boolean matchBusq = busq.isEmpty()
                        || c.getIdCompra().toLowerCase().contains(busq)
                        || (c.getUsuario() != null && c.getUsuario().getNombre().toLowerCase().contains(busq));
                String descEstado = c.getEstado() != null ? c.getEstado().getDescripcion() : "";
                boolean matchEst = estSel.equals("Todos los estados") || descEstado.contains(estSel);
                if (matchBusq && matchEst) filtradas.add(c);
            }
            tablaCompras.setItems(filtradas);
        });

        btnLimpiar.setOnAction(e -> {
            txtBuscar.clear();
            cmbEstado.getSelectionModel().selectFirst();
            tablaCompras.setItems(todasLasCompras);
        });

        VBox.setVgrow(tablaCompras, Priority.ALWAYS);
        panel.getChildren().addAll(lblTitulo, filtros, tablaCompras, acciones, lblFeedback);
        root.setCenter(panel);

        stage.setScene(new Scene(root, 1100, 700));
    }

    private void mostrarDialogoReasignar(Compra compra, Label lblFeedback) {
        if (compra.getItems().isEmpty()) {
            mostrarMsg(lblFeedback, "Esta compra no tiene entradas para reasignar.", false);
            return;
        }

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Reasignar asiento");
        dialog.setHeaderText("Selecciona el nuevo asiento para la compra " + compra.getIdCompra());

        ComboBox<Asiento> comboAsientos = new ComboBox<>();
        GestorDatos.getInstance().getRecintos().forEach(r ->
                r.getConjuntoZonas().forEach(z ->
                        z.getConfiguracionAsientos().stream()
                                .filter(a -> a.getEstado() == EstadoAsiento.DISPONIBLE)
                                .forEach(comboAsientos.getItems()::add)
                )
        );

        comboAsientos.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(Asiento item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getIdAsiento() + " (" + item.getEstado() + ")");
            }
        });
        comboAsientos.setButtonCell(new ListCell<>() {
            @Override protected void updateItem(Asiento item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "Seleccionar asiento..." : item.getIdAsiento());
            }
        });

        VBox content = new VBox(10, new Label("Asiento disponible:"), comboAsientos);
        content.setPadding(new Insets(15));
        dialog.getDialogPane().setContent(content);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.showAndWait().ifPresent(result -> {
            if (result == ButtonType.OK && comboAsientos.getValue() != null) {
                Asiento nuevo = comboAsientos.getValue();
                // Liberar asiento anterior
                var primeraEntrada = compra.getItems().get(0);
                if (primeraEntrada.getAsiento() != null) {
                    primeraEntrada.getAsiento().cambiarEstadoAsiento(EstadoAsiento.DISPONIBLE);
                }
                // Asignar nuevo
                nuevo.cambiarEstadoAsiento(EstadoAsiento.RESERVADO);
                primeraEntrada.setAsiento(nuevo);
                tablaCompras.refresh();
                mostrarMsg(lblFeedback, "Asiento reasignado a " + nuevo.getIdAsiento(), true);
            }
        });
    }

    private void mostrarMsg(Label lbl, String msg, boolean exito) {
        lbl.setStyle("-fx-font-weight: bold; -fx-font-size: 12px; -fx-text-fill: " + (exito ? "#2ECC71" : "#E74C3C") + ";");
        lbl.setText(msg);
    }
}