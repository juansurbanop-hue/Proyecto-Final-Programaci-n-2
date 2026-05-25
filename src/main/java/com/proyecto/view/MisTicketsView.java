package com.proyecto.view;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.ubicacion.EstadoAsiento;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.patron.creacional.singleton.UserSession;
import com.proyecto.patron.comportamental.state.compra.CompraCanceladaState;
import com.proyecto.patron.comportamental.state.compra.CompraCreadaState;
import com.proyecto.model.usuario.Usuario;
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

    private final Stage stage;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy HH:mm");
    private ObservableList<Compra> todasLasComprasUsuario;
    private TableView<Compra> tablaTickets;

    public MisTicketsView(Stage stage) {
        this.stage = stage;
    }

    public void mostrar() {
        BorderPane rootLayout = new BorderPane();

        // --- SIDEBAR ---
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(30, 20, 20, 20));
        sidebar.setStyle("-fx-background-color: " + DashboardUsuarioView.COLOR_BARRA_LATERAL + ";");
        sidebar.setPrefWidth(240);

        Label lblLogo = new Label("TicketMaster Core");
        lblLogo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: "
                + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-padding: 0 0 20 0;");

        Button btnDashboard = new Button("🏠 Dashboard");
        btnDashboard.setMaxWidth(Double.MAX_VALUE);
        btnDashboard.setAlignment(Pos.BASELINE_LEFT);
        btnDashboard.setStyle("-fx-background-color: transparent; -fx-text-fill: "
                + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-cursor: hand;");
        btnDashboard.setPadding(new Insets(12));
        btnDashboard.setOnAction(e -> new DashboardUsuarioView(stage).mostrar());

        Button btnTickets = new Button("🎫 Mis Tickets");
        btnTickets.setMaxWidth(Double.MAX_VALUE);
        btnTickets.setAlignment(Pos.BASELINE_LEFT);
        btnTickets.setStyle("-fx-background-color: rgba(255,159,67,0.1); -fx-text-fill: "
                + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-font-weight: bold;"
                + "-fx-background-radius: 8; -fx-cursor: hand;"
                + "-fx-border-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-border-width: 0 0 0 3;");
        btnTickets.setPadding(new Insets(12));

        Button btnPerfil = new Button("👤 Mi Perfil");
        btnPerfil.setMaxWidth(Double.MAX_VALUE);
        btnPerfil.setAlignment(Pos.BASELINE_LEFT);
        btnPerfil.setStyle("-fx-background-color: transparent; -fx-text-fill: "
                + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-cursor: hand;");
        btnPerfil.setPadding(new Insets(12));
        btnPerfil.setOnAction(e -> new PerfilView(stage).mostrar());

        Button btnReportes = new Button("📄 Mis Reportes");
        btnReportes.setMaxWidth(Double.MAX_VALUE);
        btnReportes.setAlignment(Pos.BASELINE_LEFT);
        btnReportes.setStyle("-fx-background-color: transparent; -fx-text-fill: "
                + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-cursor: hand;");
        btnReportes.setPadding(new Insets(12));
        btnReportes.setOnAction(e -> new ReportesView(stage, false).mostrar());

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

        sidebar.getChildren().addAll(
                lblLogo, btnDashboard, btnTickets, btnPerfil, btnReportes, spacer, btnLogout);
        rootLayout.setLeft(sidebar);

        // --- PANEL CENTRAL ---
        VBox centerPanel = new VBox(15);
        centerPanel.setPadding(new Insets(30));
        centerPanel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblTitulo = new Label("Historial de Compras");
        lblTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: "
                + LoginView.COLOR_TEXTO_PRINCIPAL + ";");

        // --- DATOS DEL USUARIO ---
        Usuario usuarioActual = UserSession.obtenerInstancia().obtenerUsuarioActual();
        String idUser = (usuarioActual != null) ? usuarioActual.getIdUsuario() : "";

        List<Compra> comprasList = GestorDatos.getInstance().getCompras().stream()
                .filter(c -> c.getUsuario() != null
                        && c.getUsuario().getIdUsuario().equals(idUser))
                .collect(Collectors.toList());
        todasLasComprasUsuario = FXCollections.observableArrayList(comprasList);

        // --- FILTROS (RF-010) ---
        HBox topBar = new HBox(10);
        topBar.setAlignment(Pos.CENTER_LEFT);

        String cmbStyle = "-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-text-fill: white;";

        ComboBox<String> cmbEventos = new ComboBox<>();
        cmbEventos.getItems().add("Todos los Eventos");
        comprasList.stream()
                .filter(c -> c.getEvento() != null)
                .map(c -> c.getEvento().getNombre())
                .distinct()
                .forEach(cmbEventos.getItems()::add);
        cmbEventos.getSelectionModel().selectFirst();
        cmbEventos.setStyle(cmbStyle);

        ComboBox<String> cmbEstados = new ComboBox<>();
        cmbEstados.getItems().add("Todos los Estados");
        comprasList.stream()
                .filter(c -> c.getEstado() != null)
                .map(c -> c.getEstado().getClass().getSimpleName().replace("State", ""))
                .distinct()
                .forEach(cmbEstados.getItems()::add);
        cmbEstados.getSelectionModel().selectFirst();
        cmbEstados.setStyle(cmbStyle);

        DatePicker dpFecha = new DatePicker();
        dpFecha.setPromptText("Filtrar por Fecha");

        Button btnLimpiar = new Button("Limpiar");
        btnLimpiar.setStyle("-fx-background-color: #37474F; -fx-text-fill: white; -fx-cursor: hand; -fx-padding: 6 12;");

        Button btnExportarCSV = new Button("📥 CSV");
        btnExportarCSV.setStyle("-fx-background-color: #2ECC71; -fx-text-fill: white;"
                + "-fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 6 12;");

        Button btnExportarPDF = new Button("📄 PDF");
        btnExportarPDF.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white;"
                + "-fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 6 12;");

        Region spacerTop = new Region();
        HBox.setHgrow(spacerTop, Priority.ALWAYS);

        topBar.getChildren().addAll(
                new Label("Filtros:") {{ setStyle("-fx-text-fill: white; -fx-font-weight: bold;"); }},
                cmbEventos, cmbEstados, dpFecha, btnLimpiar,
                spacerTop, btnExportarCSV, btnExportarPDF
        );

        // --- TABLA ---
        tablaTickets = new TableView<>();
        tablaTickets.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-control-inner-background: " + LoginView.COLOR_TARJETA + ";");

        TableColumn<Compra, String> colCodigo = new TableColumn<>("Código");
        colCodigo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getIdCompra()));
        colCodigo.setPrefWidth(80);

        TableColumn<Compra, String> colEvento = new TableColumn<>("Evento");
        colEvento.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getEvento() != null ? d.getValue().getEvento().getNombre() : "N/A"));
        colEvento.setPrefWidth(170);

        TableColumn<Compra, String> colLugar = new TableColumn<>("Recinto");
        colLugar.setCellValueFactory(d -> new SimpleStringProperty(
                (d.getValue().getEvento() != null && d.getValue().getEvento().getRecintoAsociado() != null)
                        ? d.getValue().getEvento().getRecintoAsociado().getNombre() : "N/A"));
        colLugar.setPrefWidth(140);

        TableColumn<Compra, String> colFecha = new TableColumn<>("Fecha Compra");
        colFecha.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getFecha() != null ? DATE_FORMAT.format(d.getValue().getFecha()) : "N/A"));
        colFecha.setPrefWidth(130);

        TableColumn<Compra, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getEstado() != null
                        ? d.getValue().getEstado().getDescripcion() : "Pendiente"));
        colEstado.setPrefWidth(180);

        TableColumn<Compra, String> colTotal = new TableColumn<>("Total");
        colTotal.setCellValueFactory(d -> new SimpleStringProperty(
                "$" + String.format("%,.0f", d.getValue().getTotal())));
        colTotal.setPrefWidth(100);

        tablaTickets.getColumns().addAll(colCodigo, colEvento, colLugar, colFecha, colEstado, colTotal);
        tablaTickets.setRowFactory(tv -> {
            TableRow<Compra> row = new TableRow<>();
            row.setStyle("-fx-text-background-color: white; -fx-font-size: 13px;");
            return row;
        });
        tablaTickets.setItems(todasLasComprasUsuario);
        tablaTickets.setPlaceholder(new Label("No tienes compras registradas.") {{
            setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + ";");
        }});

        // --- BARRA DE ACCIONES (RF-006, RF-007, RF-035, RF-036, RF-037) ---
        HBox accionesBar = new HBox(10);
        accionesBar.setAlignment(Pos.CENTER_LEFT);

        Button btnVerDetalle     = new Button("🔍 Ver detalle");
        Button btnModificar      = new Button("✏️ Modificar");
        Button btnCancelarCompra = new Button("❌ Cancelar");

        btnVerDetalle.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white;"
                + "-fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 12;");
        btnModificar.setStyle("-fx-background-color: #F39C12; -fx-text-fill: white;"
                + "-fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 12;");
        btnCancelarCompra.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white;"
                + "-fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 12;");

        Label lblAccionMsg = new Label();
        lblAccionMsg.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");
        lblAccionMsg.setWrapText(true);

        // RF-037: Ver detalle / comprobante
        btnVerDetalle.setOnAction(e -> {
            Compra sel = tablaTickets.getSelectionModel().getSelectedItem();
            if (sel == null) { setMsg(lblAccionMsg, "Selecciona una compra de la tabla.", false); return; }
            new CompraDetalleView(stage, sel).mostrar();
        });

        // RF-035: Modificar compra (solo estado Creada)
        btnModificar.setOnAction(e -> {
            Compra sel = tablaTickets.getSelectionModel().getSelectedItem();
            if (sel == null) { setMsg(lblAccionMsg, "Selecciona una compra.", false); return; }
            if (!(sel.getEstado() instanceof CompraCreadaState)) {
                setMsg(lblAccionMsg, "Solo puedes modificar compras en estado 'Creada'.", false);
                return;
            }
            new ModificarCompraView(stage, sel).mostrar();
        });

        // RF-036: Cancelar compra
        btnCancelarCompra.setOnAction(e -> {
            Compra sel = tablaTickets.getSelectionModel().getSelectedItem();
            if (sel == null) { setMsg(lblAccionMsg, "Selecciona una compra.", false); return; }
            if (sel.getEstado() instanceof CompraCanceladaState) {
                setMsg(lblAccionMsg, "Esta compra ya está cancelada.", false);
                return;
            }
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                    "¿Cancelar la compra " + sel.getIdCompra() + "? Esta acción no se puede deshacer.",
                    ButtonType.YES, ButtonType.NO);
            confirm.setTitle("Confirmar cancelación");
            confirm.setHeaderText(null);
            confirm.showAndWait().ifPresent(resp -> {
                if (resp == ButtonType.YES) {
                    sel.cancelarCompra();
                    sel.getItems().forEach(entrada -> {
                        if (entrada.getAsiento() != null) {
                            entrada.getAsiento().cambiarEstadoAsiento(EstadoAsiento.DISPONIBLE);
                            entrada.anularEntrada();
                        }
                    });
                    GestorDatos.getInstance().guardarDatosTxt();
                    tablaTickets.refresh();
                    setMsg(lblAccionMsg, "Compra " + sel.getIdCompra() + " cancelada.", true);
                }
            });
        });

        accionesBar.getChildren().addAll(btnVerDetalle, btnModificar, btnCancelarCompra, lblAccionMsg);

        // --- FILTRADO (RF-010) ---
        Runnable aplicarFiltros = () -> {
            String evtSel = cmbEventos.getValue();
            String estSel = cmbEstados.getValue();
            LocalDate fecha = dpFecha.getValue();

            ObservableList<Compra> filtradas = FXCollections.observableArrayList();
            for (Compra c : todasLasComprasUsuario) {
                boolean matchEvento = evtSel.equals("Todos los Eventos")
                        || (c.getEvento() != null && c.getEvento().getNombre().equals(evtSel));
                String nombreEst = c.getEstado() != null
                        ? c.getEstado().getClass().getSimpleName().replace("State", "") : "Pendiente";
                boolean matchEst = estSel.equals("Todos los Estados") || nombreEst.equals(estSel);
                boolean matchFecha = true;
                if (fecha != null && c.getFecha() != null) {
                    LocalDate fc = c.getFecha().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                    matchFecha = fc.equals(fecha);
                }
                if (matchEvento && matchEst && matchFecha) filtradas.add(c);
            }
            tablaTickets.setItems(filtradas);
        };

        cmbEventos.setOnAction(e -> aplicarFiltros.run());
        cmbEstados.setOnAction(e -> aplicarFiltros.run());
        dpFecha.setOnAction(e    -> aplicarFiltros.run());

        btnLimpiar.setOnAction(e -> {
            cmbEventos.getSelectionModel().selectFirst();
            cmbEstados.getSelectionModel().selectFirst();
            dpFecha.setValue(null);
            tablaTickets.setItems(todasLasComprasUsuario);
        });

        // --- EXPORTAR CSV (RF-011) ---
        btnExportarCSV.setOnAction(e -> {
            try (FileWriter writer = new FileWriter("Reporte_Mis_Compras.csv")) {
                writer.append("Codigo,Evento,Recinto,Fecha Compra,Estado,Total Pagado\n");
                for (Compra c : tablaTickets.getItems()) {
                    String ev  = c.getEvento() != null ? c.getEvento().getNombre() : "N/A";
                    String rec = (c.getEvento() != null && c.getEvento().getRecintoAsociado() != null)
                            ? c.getEvento().getRecintoAsociado().getNombre() : "N/A";
                    String fec = c.getFecha() != null ? DATE_FORMAT.format(c.getFecha()) : "N/A";
                    String est = c.getEstado() != null ? c.getEstado().getDescripcion() : "N/A";
                    writer.append(c.getIdCompra()).append(",")
                            .append(ev.replace(",", " ")).append(",")
                            .append(rec.replace(",", " ")).append(",")
                            .append(fec).append(",")
                            .append(est.replace(",", " ")).append(",")
                            .append(String.valueOf(c.getTotal())).append("\n");
                }
                new Alert(Alert.AlertType.INFORMATION,
                        "CSV guardado como 'Reporte_Mis_Compras.csv'.").showAndWait();
            } catch (IOException ex) {
                new Alert(Alert.AlertType.ERROR, "Error al guardar el CSV.").showAndWait();
            }
        });

        // --- EXPORTAR PDF (RF-011) ---
        btnExportarPDF.setOnAction(e -> {
            new ReportesView(stage, false).mostrar();
        });

        VBox.setVgrow(tablaTickets, Priority.ALWAYS);
        centerPanel.getChildren().addAll(
                lblTitulo, topBar, tablaTickets, accionesBar);
        rootLayout.setCenter(centerPanel);

        stage.setScene(new Scene(rootLayout, 1150, 720));
    }

    private void setMsg(Label lbl, String msg, boolean exito) {
        lbl.setStyle("-fx-font-weight: bold; -fx-font-size: 12px; -fx-text-fill: "
                + (exito ? "#2ECC71" : "#E74C3C") + ";");
        lbl.setText(msg);
    }
}