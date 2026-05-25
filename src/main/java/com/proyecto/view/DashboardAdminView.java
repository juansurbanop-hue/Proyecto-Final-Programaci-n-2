package com.proyecto.view;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.estructural.proxy.GestionEventosProxy;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.patron.comportamental.state.evento.EventoPausadoState;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.text.SimpleDateFormat;
import java.util.List;

public class DashboardAdminView {

    private Stage stage;
    private BorderPane rootLayout;
    public static final String COLOR_BARRA_LATERAL = "#1E2636";
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");
    private GestionEventosProxy eventosProxy;

    public DashboardAdminView(Stage stage) {
        this.stage = stage;
        this.eventosProxy = new GestionEventosProxy();
    }

    public void mostrar() {
        rootLayout = new BorderPane();
        rootLayout.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        // --- BARRA LATERAL ---
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(30, 20, 20, 20));
        sidebar.setStyle("-fx-background-color: " + COLOR_BARRA_LATERAL + ";");
        sidebar.setPrefWidth(240);

        Label lblLogo = new Label("TicketMaster Admin");
        lblLogo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #E74C3C; -fx-padding: 0 0 20 0;");

        Button btnInicio   = crearBotonMenu("🏠 Panel Principal");
        Button btnUsuarios = crearBotonMenu("👥 Usuarios Registrados");
        Button btnEventos  = crearBotonMenu("📅 Gestión de Eventos");
        Button btnRecintos = crearBotonMenu("🏟 Recintos y Zonas");
        Button btnCompras  = crearBotonMenu("📋 Gestión de Compras");
        Button btnMetricas = crearBotonMenu("📊 Métricas y Reportes");

        btnInicio.setOnAction(e   -> mostrarPanelEstadisticas());
        btnUsuarios.setOnAction(e -> mostrarPanelUsuarios());
        btnEventos.setOnAction(e  -> mostrarPanelEventos());
        btnRecintos.setOnAction(e -> new GestionRecintosView(stage).mostrar());
        btnCompras.setOnAction(e  -> new GestionComprasAdminView(stage).mostrar());
        btnMetricas.setOnAction(e -> new MetricasAdminView(stage).mostrar());

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button btnLogout = new Button("🚪 Cerrar Sesión");
        btnLogout.setMaxWidth(Double.MAX_VALUE);
        btnLogout.setAlignment(Pos.BASELINE_LEFT);
        btnLogout.setStyle("-fx-background-color: transparent; -fx-text-fill: #E74C3C; -fx-cursor: hand;");
        btnLogout.setOnAction(e -> {
            com.proyecto.patron.creacional.singleton.UserSession.obtenerInstancia().logout();
            new LoginView(stage).mostrar();
        });

        sidebar.getChildren().addAll(
                lblLogo, btnInicio, btnUsuarios, btnEventos,
                btnRecintos, btnCompras, btnMetricas,
                spacer, btnLogout
        );
        rootLayout.setLeft(sidebar);

        mostrarPanelEstadisticas();

        Scene scene = new Scene(rootLayout, 1100, 700);
        stage.setScene(scene);
    }

    // ========================================================================
    // 1. PANEL ESTADÍSTICAS
    // ========================================================================
    private void mostrarPanelEstadisticas() {
        VBox centerPanel = new VBox(30);
        centerPanel.setPadding(new Insets(40));
        centerPanel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblWelcome = new Label("Panel de Control Principal");
        lblWelcome.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: white;");

        List<Usuario> usuarios = GestorDatos.getInstance().getUsuarios();
        List<Evento>  eventos  = GestorDatos.getInstance().getEventos();
        List<Compra>  compras  = GestorDatos.getInstance().getCompras();

        double ingresosTotales = compras.stream().mapToDouble(Compra::getTotal).sum();
        long   canceladas      = compras.stream()
                .filter(c -> c.getEstado() instanceof com.proyecto.patron.comportamental.state.compra.CompraCanceladaState)
                .count();

        HBox statsBox = new HBox(20);
        statsBox.getChildren().addAll(
                crearTarjetaEstadistica("Usuarios Activos",  String.valueOf(usuarios.size()), "#9B59B6"),
                crearTarjetaEstadistica("Eventos Creados",   String.valueOf(eventos.size()),  "#3498DB"),
                crearTarjetaEstadistica("Ingresos Totales",  "$" + String.format("%,.0f", ingresosTotales), "#2ECC71"),
                crearTarjetaEstadistica("Compras Totales",   String.valueOf(compras.size()),  "#F39C12"),
                crearTarjetaEstadistica("Cancelaciones",     String.valueOf(canceladas),      "#E74C3C")
        );

        Label lblInstruccion = new Label("Utiliza el menú lateral para navegar por los módulos.");
        lblInstruccion.setStyle("-fx-text-fill: #A0A0A0; -fx-font-size: 14px;");

        centerPanel.getChildren().addAll(lblWelcome, statsBox, lblInstruccion);
        rootLayout.setCenter(centerPanel);
    }

    // ========================================================================
    // 2. PANEL USUARIOS
    // ========================================================================
    private void mostrarPanelUsuarios() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblTitulo = new Label("Directorio de Usuarios");
        lblTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        TableView<Usuario> tabla = new TableView<>();
        tabla.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-control-inner-background: " + LoginView.COLOR_TARJETA + ";");

        TableColumn<Usuario, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getIdUsuario()));
        colId.setPrefWidth(70);

        TableColumn<Usuario, String> colNombre = new TableColumn<>("Nombre Completo");
        colNombre.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombre()));
        colNombre.setPrefWidth(200);

        TableColumn<Usuario, String> colCorreo = new TableColumn<>("Correo Electrónico");
        colCorreo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCorreo()));
        colCorreo.setPrefWidth(220);

        TableColumn<Usuario, String> colTel = new TableColumn<>("Teléfono");
        colTel.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTelefono()));
        colTel.setPrefWidth(130);

        TableColumn<Usuario, String> colRol = new TableColumn<>("Rol");
        colRol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getRol()));
        colRol.setPrefWidth(90);

        tabla.getColumns().addAll(colId, colNombre, colCorreo, colTel, colRol);
        tabla.setRowFactory(tv -> {
            TableRow<Usuario> row = new TableRow<>();
            row.setStyle("-fx-text-background-color: white; -fx-font-size: 13px;");
            return row;
        });
        tabla.getItems().addAll(GestorDatos.getInstance().getUsuarios());

        // Acciones
        HBox acciones = new HBox(12);
        Button btnEliminar = new Button("🗑 Eliminar usuario");
        btnEliminar.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 15;");

        Label lblFeedback = new Label();
        lblFeedback.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");

        btnEliminar.setOnAction(e -> {
            Usuario sel = tabla.getSelectionModel().getSelectedItem();
            if (sel == null) {
                lblFeedback.setStyle("-fx-text-fill: #E74C3C;");
                lblFeedback.setText("Selecciona un usuario primero.");
                return;
            }
            if ("ADMIN".equals(sel.getRol())) {
                lblFeedback.setStyle("-fx-text-fill: #E74C3C;");
                lblFeedback.setText("No se puede eliminar al administrador.");
                return;
            }
            GestorDatos.getInstance().getUsuarios().remove(sel);
            GestorDatos.getInstance().guardarDatosTxt();
            tabla.getItems().remove(sel);
            lblFeedback.setStyle("-fx-text-fill: #2ECC71;");
            lblFeedback.setText("Usuario '" + sel.getNombre() + "' eliminado.");
        });

        acciones.getChildren().addAll(btnEliminar, lblFeedback);

        VBox.setVgrow(tabla, Priority.ALWAYS);
        panel.getChildren().addAll(lblTitulo, tabla, acciones);
        rootLayout.setCenter(panel);
    }

    // ========================================================================
    // 3. PANEL EVENTOS (con Proxy)
    // ========================================================================
    private void mostrarPanelEventos() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblTitulo = new Label("Control de Eventos (Protegido por Proxy)");
        lblTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        TableView<Evento> tabla = new TableView<>();
        tabla.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-control-inner-background: " + LoginView.COLOR_TARJETA + ";");

        TableColumn<Evento, String> colNombre = new TableColumn<>("Nombre del Evento");
        colNombre.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombre()));
        colNombre.setPrefWidth(200);

        TableColumn<Evento, String> colCat = new TableColumn<>("Categoría");
        colCat.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCategoria()));
        colCat.setPrefWidth(120);

        TableColumn<Evento, String> colCiudad = new TableColumn<>("Ciudad");
        colCiudad.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCiudad()));
        colCiudad.setPrefWidth(100);

        TableColumn<Evento, String> colFecha = new TableColumn<>("Fecha");
        colFecha.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getFecha() != null ? DATE_FORMAT.format(d.getValue().getFecha()) : "N/A"));
        colFecha.setPrefWidth(100);

        TableColumn<Evento, String> colEstado = new TableColumn<>("Estado Actual");
        colEstado.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getEstado() != null
                        ? d.getValue().getEstado().getDescripcion()
                        : "Sin estado"));
        colEstado.setPrefWidth(200);

        tabla.getColumns().addAll(colNombre, colCat, colCiudad, colFecha, colEstado);
        tabla.setRowFactory(tv -> {
            TableRow<Evento> row = new TableRow<>();
            row.setStyle("-fx-text-background-color: white; -fx-font-size: 13px;");
            return row;
        });
        tabla.getItems().addAll(GestorDatos.getInstance().getEventos());

        // Acciones
        HBox actionBar = new HBox(12);
        actionBar.setAlignment(Pos.CENTER_LEFT);

        Button btnEliminar  = new Button("🗑 Eliminar");
        Button btnPausar    = new Button("⏸ Pausar");
        Button btnPublicar  = new Button("▶ Publicar");
        Button btnCancelar  = new Button("✖ Cancelar");

        btnEliminar.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 12;");
        btnPausar.setStyle("-fx-background-color: #F1C40F; -fx-text-fill: black; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 12;");
        btnPublicar.setStyle("-fx-background-color: #2ECC71; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 12;");
        btnCancelar.setStyle("-fx-background-color: #7F8C8D; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 12;");

        Label lblFeedback = new Label();
        lblFeedback.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");
        lblFeedback.setWrapText(true);

        btnEliminar.setOnAction(e -> {
            Evento sel = tabla.getSelectionModel().getSelectedItem();
            if (sel == null) { setMsg(lblFeedback, "Selecciona un evento.", false); return; }
            boolean ok = eventosProxy.eliminarEvento(sel.getIdEvento());
            if (ok) {
                tabla.getItems().remove(sel);
                GestorDatos.getInstance().guardarDatosTxt();
                setMsg(lblFeedback, "Evento eliminado correctamente.", true);
            } else {
                setMsg(lblFeedback, "Acceso denegado por Proxy.", false);
            }
        });

        btnPausar.setOnAction(e -> {
            Evento sel = tabla.getSelectionModel().getSelectedItem();
            if (sel == null) { setMsg(lblFeedback, "Selecciona un evento.", false); return; }
            sel.pausarEvento();
            tabla.refresh();
            setMsg(lblFeedback, "Evento '" + sel.getNombre() + "' pausado.", true);
        });

        btnPublicar.setOnAction(e -> {
            Evento sel = tabla.getSelectionModel().getSelectedItem();
            if (sel == null) { setMsg(lblFeedback, "Selecciona un evento.", false); return; }
            sel.publicarEvento();
            tabla.refresh();
            setMsg(lblFeedback, "Evento '" + sel.getNombre() + "' publicado.", true);
        });

        btnCancelar.setOnAction(e -> {
            Evento sel = tabla.getSelectionModel().getSelectedItem();
            if (sel == null) { setMsg(lblFeedback, "Selecciona un evento.", false); return; }
            sel.cancelarEvento("Cancelado desde panel admin");
            tabla.refresh();
            setMsg(lblFeedback, "Evento '" + sel.getNombre() + "' cancelado.", true);
        });

        actionBar.getChildren().addAll(btnEliminar, btnPausar, btnPublicar, btnCancelar, lblFeedback);

        VBox.setVgrow(tabla, Priority.ALWAYS);
        panel.getChildren().addAll(lblTitulo, tabla, actionBar);
        rootLayout.setCenter(panel);
    }

    // ========================================================================
    // AUXILIARES
    // ========================================================================
    private void setMsg(Label lbl, String msg, boolean exito) {
        lbl.setStyle("-fx-font-weight: bold; -fx-font-size: 12px; -fx-text-fill: "
                + (exito ? "#2ECC71" : "#E74C3C") + ";");
        lbl.setText(msg);
    }

    private Button crearBotonMenu(String texto) {
        Button btn = new Button(texto);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.BASELINE_LEFT);
        btn.setPadding(new Insets(12));
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #A0A0A0; -fx-cursor: hand;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: rgba(255,255,255,0.05); -fx-text-fill: white; -fx-cursor: hand;"));
        btn.setOnMouseExited(e  -> btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #A0A0A0; -fx-cursor: hand;"));
        return btn;
    }

    private VBox crearTarjetaEstadistica(String titulo, String valor, String color) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setPrefWidth(180);
        card.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-background-radius: 10;"
                + "-fx-border-color: " + color + "; -fx-border-width: 0 0 0 4; -fx-border-radius: 10;");

        Label lTitulo = new Label(titulo);
        lTitulo.setStyle("-fx-text-fill: #A0A0A0; -fx-font-size: 13px;");

        Label lValor = new Label(valor);
        lValor.setStyle("-fx-text-fill: white; -fx-font-size: 22px; -fx-font-weight: bold;");
        lValor.setWrapText(true);

        card.getChildren().addAll(lTitulo, lValor);
        return card;
    }
}