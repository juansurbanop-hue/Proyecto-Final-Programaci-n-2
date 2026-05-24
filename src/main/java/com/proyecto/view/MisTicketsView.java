package com.proyecto.view;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.patron.creacional.singleton.UserSession;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.stream.Collectors;

public class MisTicketsView {

    private Stage stage;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy HH:mm");
    private ObservableList<Compra> todasLasComprasUsuario;
    private TableView<Compra> tablaTickets;

    public MisTicketsView(Stage stage) {
        this.stage = stage;
    }

    public void mostrar() {
        BorderPane rootLayout = new BorderPane();

        // --- BARRA LATERAL (Menú de Navegación) ---
        VBox sidebar = new VBox(25);
        sidebar.setPadding(new Insets(30, 20, 20, 20));
        sidebar.setStyle("-fx-background-color: " + DashboardUsuarioView.COLOR_BARRA_LATERAL + ";");
        sidebar.setPrefWidth(240);

        Label lblLogo = new Label("TicketMaster Core");
        lblLogo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-padding: 0 0 20 0;");

        Button btnDashboard = new Button("🏠 Dashboard");
        btnDashboard.setMaxWidth(Double.MAX_VALUE);
        btnDashboard.setAlignment(Pos.BASELINE_LEFT);
        btnDashboard.setStyle("-fx-background-color: transparent; -fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-cursor: hand;");
        btnDashboard.setPadding(new Insets(12));
        btnDashboard.setOnAction(e -> new DashboardUsuarioView(stage).mostrar());

        Button btnTickets = new Button("🎫 Mis Tickets");
        btnTickets.setMaxWidth(Double.MAX_VALUE);
        btnTickets.setAlignment(Pos.BASELINE_LEFT);
        btnTickets.setStyle("-fx-background-color: rgba(255, 159, 67, 0.1); -fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand; -fx-border-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-border-width: 0 0 0 3;");
        btnTickets.setPadding(new Insets(12));

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button btnLogout = new Button("🚪 Cerrar Sesión");
        btnLogout.setMaxWidth(Double.MAX_VALUE);
        btnLogout.setAlignment(Pos.BASELINE_LEFT);
        btnLogout.setStyle("-fx-background-color: transparent; -fx-text-fill: #E74C3C; -fx-cursor: hand;");
        btnLogout.setOnAction(e -> {
            UserSession.obtenerInstancia().logout();
            new LoginView(stage).mostrar();
        });

        sidebar.getChildren().addAll(lblLogo, btnDashboard, btnTickets, spacer, btnLogout);
        rootLayout.setLeft(sidebar);

        // --- PANEL CENTRAL ---
        VBox centerPanel = new VBox(20);
        centerPanel.setPadding(new Insets(30));
        centerPanel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblTitulo = new Label("Historial de Compras y Reportes");
        lblTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: " + LoginView.COLOR_TEXTO_PRINCIPAL + ";");

        // --- OBTENER DATOS DEL USUARIO ---
        Usuario usuarioActual = UserSession.obtenerInstancia().obtenerUsuarioActual();
        String idUser = (usuarioActual != null) ? usuarioActual.getIdUsuario() : "";

        List<Compra> comprasList = GestorDatos.getInstance().getCompras().stream()
                .filter(c -> c.getUsuario() != null && c.getUsuario().getIdUsuario().equals(idUser))
                .collect(Collectors.toList());
        todasLasComprasUsuario = FXCollections.observableArrayList(comprasList);

        // --- BARRA DE FILTROS (RF-010) Y EXPORTACIÓN (RF-011) ---
        HBox topBar = new HBox(15);
        topBar.setAlignment(Pos.CENTER_LEFT);

        ComboBox<String> cmbEventos = new ComboBox<>();
        cmbEventos.getItems().add("Todos los Eventos");
        cmbEventos.getItems().addAll(comprasList.stream().map(c -> c.getEvento().getNombre()).distinct().collect(Collectors.toList()));
        cmbEventos.getSelectionModel().selectFirst();

        ComboBox<String> cmbEstados = new ComboBox<>();
        cmbEstados.getItems().add("Todos los Estados");
        cmbEstados.getItems().addAll(comprasList.stream().map(c -> c.getEstado() != null ? c.getEstado().getClass().getSimpleName().replace("State", "") : "Pendiente").distinct().collect(Collectors.toList()));
        cmbEstados.getSelectionModel().selectFirst();

        DatePicker dpFecha = new DatePicker();
        dpFecha.setPromptText("Filtrar por Fecha");

        Button btnLimpiar = new Button("Limpiar");
        btnLimpiar.setStyle("-fx-background-color: #37474F; -fx-text-fill: white; -fx-cursor: hand;");

        Button btnExportar = new Button("📥 Descargar CSV");
        btnExportar.setStyle("-fx-background-color: #2ECC71; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");

        topBar.getChildren().addAll(new Label("Filtros: "), cmbEventos, cmbEstados, dpFecha, btnLimpiar, new Region(), btnExportar);
        HBox.setHgrow(topBar.getChildren().get(5), Priority.ALWAYS); // Empujar botón exportar a la derecha

        // --- TABLA DE TICKETS ---
        tablaTickets = new TableView<>();
        tablaTickets.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-control-inner-background: " + LoginView.COLOR_TARJETA + ";");

        TableColumn<Compra, String> colCodigo = new TableColumn<>("Código");
        colCodigo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getIdCompra()));
        colCodigo.setPrefWidth(90);

        TableColumn<Compra, String> colEvento = new TableColumn<>("Evento");
        colEvento.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEvento() != null ? data.getValue().getEvento().getNombre() : "N/A"));
        colEvento.setPrefWidth(180);

        TableColumn<Compra, String> colLugar = new TableColumn<>("Recinto");
        colLugar.setCellValueFactory(data -> new SimpleStringProperty((data.getValue().getEvento() != null && data.getValue().getEvento().getRecintoAsociado() != null) ? data.getValue().getEvento().getRecintoAsociado().getNombre() : "N/A"));
        colLugar.setPrefWidth(150);

        TableColumn<Compra, String> colFecha = new TableColumn<>("Fecha Compra");
        colFecha.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFecha() != null ? DATE_FORMAT.format(data.getValue().getFecha()) : "N/A"));
        colFecha.setPrefWidth(130);

        // NUEVA COLUMNA: ESTADO (RF-008)
        TableColumn<Compra, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEstado() != null ? data.getValue().getEstado().getDescripcion() : "Pendiente"));
        colEstado.setPrefWidth(160);

        TableColumn<Compra, String> colTotal = new TableColumn<>("Total Pagado");
        colTotal.setCellValueFactory(data -> new SimpleStringProperty("$" + String.format("%,.0f", data.getValue().getTotal())));
        colTotal.setPrefWidth(100);

        tablaTickets.getColumns().addAll(colCodigo, colEvento, colLugar, colFecha, colEstado, colTotal);

        tablaTickets.setRowFactory(tv -> new TableRow<Compra>() {
            @Override
            protected void updateItem(Compra item, boolean empty) {
                super.updateItem(item, empty);
                setStyle(empty || item == null ? "" : "-fx-text-background-color: white; -fx-font-size: 13px;");
            }
        });

        tablaTickets.setItems(todasLasComprasUsuario);

        Label lblPlaceholder = new Label("No se encontraron tickets con los filtros aplicados.");
        lblPlaceholder.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + ";");
        tablaTickets.setPlaceholder(lblPlaceholder);

        // --- LÓGICA DE FILTRADO (RF-010) ---
        Runnable aplicarFiltros = () -> {
            String evtSel = cmbEventos.getValue();
            String estSel = cmbEstados.getValue();
            LocalDate fechaSel = dpFecha.getValue();

            ObservableList<Compra> filtradas = FXCollections.observableArrayList();

            for (Compra c : todasLasComprasUsuario) {
                boolean matchEvento = evtSel.equals("Todos los Eventos") || c.getEvento().getNombre().equals(evtSel);
                String nombreEstado = c.getEstado() != null ? c.getEstado().getClass().getSimpleName().replace("State", "") : "Pendiente";
                boolean matchEstado = estSel.equals("Todos los Estados") || nombreEstado.equals(estSel);
                boolean matchFecha = true;

                if (fechaSel != null && c.getFecha() != null) {
                    LocalDate fechaCompra = c.getFecha().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                    matchFecha = fechaCompra.equals(fechaSel);
                }

                if (matchEvento && matchEstado && matchFecha) {
                    filtradas.add(c);
                }
            }
            tablaTickets.setItems(filtradas);
        };

        cmbEventos.setOnAction(e -> aplicarFiltros.run());
        cmbEstados.setOnAction(e -> aplicarFiltros.run());
        dpFecha.setOnAction(e -> aplicarFiltros.run());

        btnLimpiar.setOnAction(e -> {
            cmbEventos.getSelectionModel().selectFirst();
            cmbEstados.getSelectionModel().selectFirst();
            dpFecha.setValue(null);
            tablaTickets.setItems(todasLasComprasUsuario);
        });

        // --- LÓGICA DE EXPORTACIÓN CSV (RF-011) ---
        btnExportar.setOnAction(e -> {
            try (FileWriter writer = new FileWriter("Reporte_Mis_Compras.csv")) {
                writer.append("Codigo,Evento,Recinto,Fecha Compra,Estado,Total Pagado\n");
                for (Compra c : tablaTickets.getItems()) {
                    String eventoStr = c.getEvento() != null ? c.getEvento().getNombre() : "N/A";
                    String recintoStr = (c.getEvento() != null && c.getEvento().getRecintoAsociado() != null) ? c.getEvento().getRecintoAsociado().getNombre() : "N/A";
                    String fechaStr = c.getFecha() != null ? DATE_FORMAT.format(c.getFecha()) : "N/A";
                    String estadoStr = c.getEstado() != null ? c.getEstado().getDescripcion() : "Pendiente";

                    writer.append(c.getIdCompra()).append(",")
                            .append(eventoStr.replace(",", " ")).append(",")
                            .append(recintoStr.replace(",", " ")).append(",")
                            .append(fechaStr).append(",")
                            .append(estadoStr.replace(",", " ")).append(",")
                            .append(String.valueOf(c.getTotal())).append("\n");
                }

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Exportación Exitosa");
                alert.setHeaderText(null);
                alert.setContentText("El reporte se ha descargado correctamente como 'Reporte_Mis_Compras.csv' en la carpeta de tu proyecto.");
                alert.showAndWait();

            } catch (IOException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error al exportar");
                alert.setContentText("Ocurrió un error al intentar guardar el archivo CSV.");
                alert.showAndWait();
            }
        });

        centerPanel.getChildren().addAll(lblTitulo, topBar, tablaTickets);
        VBox.setVgrow(tablaTickets, Priority.ALWAYS);
        rootLayout.setCenter(centerPanel);

        Scene scene = new Scene(rootLayout, 1050, 650);
        stage.setScene(scene);
    }
}