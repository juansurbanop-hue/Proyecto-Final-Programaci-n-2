package com.proyecto.view;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.estructural.proxy.GestionEventosProxy;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.patron.creacional.singleton.UserSession;
import com.proyecto.patron.comportamental.state.compra.CompraCanceladaState;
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


        VBox sidebar = new VBox(12);
        sidebar.setPadding(new Insets(30, 20, 20, 20));
        sidebar.setStyle("-fx-background-color: " + COLOR_BARRA_LATERAL + ";");
        sidebar.setPrefWidth(250);

        Label lblLogo = new Label("TicketMaster Admin");
        lblLogo.setStyle("-fx-font-size: 17px; -fx-font-weight: bold; -fx-text-fill: #E74C3C; -fx-padding: 0 0 15 0;");

        Button btnInicio      = crearBotonMenu("  Panel Principal");
        Button btnUsuarios    = crearBotonMenu("  Usuarios");
        Button btnEventos     = crearBotonMenu("  Gestión de Eventos");
        Button btnRecintos    = crearBotonMenu("  Recintos y Zonas");
        Button btnCompras     = crearBotonMenu("  Gestión de Compras");
        Button btnMetricas    = crearBotonMenu("  Métricas y Reportes");
        Button btnIncidencias = crearBotonMenu("  Incidencias");
        Button btnReportes    = crearBotonMenu("  Exportar Reportes");

        btnInicio.setOnAction(e      -> mostrarPanelEstadisticas());
        btnUsuarios.setOnAction(e    -> mostrarPanelUsuarios());
        btnEventos.setOnAction(e     -> mostrarPanelEventos());
        btnRecintos.setOnAction(e    -> new GestionRecintosView(stage).mostrar());
        btnCompras.setOnAction(e     -> new GestionComprasAdminView(stage).mostrar());
        btnMetricas.setOnAction(e    -> new MetricasAdminView(stage).mostrar());
        btnIncidencias.setOnAction(e -> new GestionIncidenciasView(stage).mostrar());
        btnReportes.setOnAction(e    -> new ReportesView(stage, true).mostrar());

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button btnLogout = new Button("  Cerrar Sesión");
        btnLogout.setMaxWidth(Double.MAX_VALUE);
        btnLogout.setAlignment(Pos.BASELINE_LEFT);
        btnLogout.setStyle("-fx-background-color: transparent; -fx-text-fill: #E74C3C; -fx-cursor: hand;");
        btnLogout.setOnAction(e -> {
            UserSession.obtenerInstancia().logout();
            new LoginView(stage).mostrar();
        });

        sidebar.getChildren().addAll(
                lblLogo,
                btnInicio,
                btnUsuarios,
                btnEventos,
                btnRecintos,
                btnCompras,
                btnMetricas,
                btnIncidencias,
                btnReportes,
                spacer,
                btnLogout
        );
        rootLayout.setLeft(sidebar);

        mostrarPanelEstadisticas();

        Scene scene = new Scene(rootLayout, 1150, 720);
        stage.setScene(scene);
    }


    private void mostrarPanelEstadisticas() {
        VBox centerPanel = new VBox(30);
        centerPanel.setPadding(new Insets(40));
        centerPanel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblWelcome = new Label("Panel de Control Principal");
        lblWelcome.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: white;");

        List<Usuario> usuarios  = GestorDatos.getInstance().getUsuarios();
        List<Evento>  eventos   = GestorDatos.getInstance().getEventos();
        List<Compra>  compras   = GestorDatos.getInstance().getCompras();

        double ingresosTotales  = compras.stream().mapToDouble(Compra::getTotal).sum();
        long   canceladas       = compras.stream()
                .filter(c -> c.getEstado() instanceof CompraCanceladaState)
                .count();
        int    incidencias      = GestorDatos.getInstance().getIncidencias().size();

        HBox statsBox = new HBox(16);
        statsBox.getChildren().addAll(
                crearTarjetaEstadistica("Usuarios",         String.valueOf(usuarios.size()),                        "#9B59B6"),
                crearTarjetaEstadistica("Eventos",          String.valueOf(eventos.size()),                         "#3498DB"),
                crearTarjetaEstadistica("Ingresos Totales", "$" + String.format("%,.0f", ingresosTotales),          "#2ECC71"),
                crearTarjetaEstadistica("Compras",          String.valueOf(compras.size()),                         "#F39C12"),
                crearTarjetaEstadistica("Cancelaciones",    String.valueOf(canceladas),                             "#E74C3C"),
                crearTarjetaEstadistica("Incidencias",      String.valueOf(incidencias),                            "#E67E22")
        );


        Label lblAccesos = new Label("Accesos rápidos");
        lblAccesos.setStyle("-fx-text-fill: #A0A0A0; -fx-font-size: 15px; -fx-font-weight: bold;");

        HBox accesosBox = new HBox(15);
        accesosBox.getChildren().addAll(
                crearBotonAcceso(" Gestión de Eventos",      () -> mostrarPanelEventos()),
                crearBotonAcceso(" Gestión de Compras",      () -> new GestionComprasAdminView(stage).mostrar()),
                crearBotonAcceso(" Recintos y Zonas",        () -> new GestionRecintosView(stage).mostrar()),
                crearBotonAcceso(" Ver Métricas",            () -> new MetricasAdminView(stage).mostrar()),
                crearBotonAcceso(" Incidencias",             () -> new GestionIncidenciasView(stage).mostrar()),
                crearBotonAcceso(" Exportar Reportes",       () -> new ReportesView(stage, true).mostrar())
        );

        centerPanel.getChildren().addAll(lblWelcome, statsBox, lblAccesos, accesosBox);
        rootLayout.setCenter(centerPanel);
    }


    private void mostrarPanelUsuarios() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblTitulo = new Label("Directorio de Usuarios");
        lblTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");


        HBox busquedaBar = new HBox(12);
        busquedaBar.setAlignment(Pos.CENTER_LEFT);
        TextField txtBuscar = new TextField();
        txtBuscar.setPromptText("Buscar por nombre o correo...");
        txtBuscar.setPrefWidth(280);
        txtBuscar.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-text-fill: white; -fx-prompt-text-fill: #888;");

        Button btnBuscar = new Button("Buscar");
        btnBuscar.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white; -fx-cursor: hand; -fx-padding: 6 14;");
        Button btnLimpiar = new Button("Limpiar");
        btnLimpiar.setStyle("-fx-background-color: #7F8C8D; -fx-text-fill: white; -fx-cursor: hand; -fx-padding: 6 14;");
        busquedaBar.getChildren().addAll(txtBuscar, btnBuscar, btnLimpiar);

        TableView<Usuario> tabla = new TableView<>();
        tabla.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-control-inner-background: " + LoginView.COLOR_TARJETA + ";");

        TableColumn<Usuario, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getIdUsuario()));
        colId.setPrefWidth(70);

        TableColumn<Usuario, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombre()));
        colNombre.setPrefWidth(200);

        TableColumn<Usuario, String> colCorreo = new TableColumn<>("Correo");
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

        Label lblFeedback = new Label();
        lblFeedback.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");
        lblFeedback.setWrapText(true);


        btnBuscar.setOnAction(e -> {
            String q = txtBuscar.getText().trim().toLowerCase();
            tabla.getItems().setAll(
                    GestorDatos.getInstance().getUsuarios().stream()
                            .filter(u -> u.getNombre().toLowerCase().contains(q)
                                    || u.getCorreo().toLowerCase().contains(q))
                            .toList()
            );
        });
        btnLimpiar.setOnAction(e -> {
            txtBuscar.clear();
            tabla.getItems().setAll(GestorDatos.getInstance().getUsuarios());
        });

        HBox acciones = new HBox(12);
        Button btnEliminar = new Button("🗑 Eliminar usuario");
        btnEliminar.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white;"
                + "-fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 15;");

        btnEliminar.setOnAction(e -> {
            Usuario sel = tabla.getSelectionModel().getSelectedItem();
            if (sel == null) { setMsg(lblFeedback, "Selecciona un usuario.", false); return; }
            if ("ADMIN".equals(sel.getRol())) { setMsg(lblFeedback, "No puedes eliminar al administrador.", false); return; }
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                    "¿Eliminar al usuario '" + sel.getNombre() + "'?", ButtonType.YES, ButtonType.NO);
            confirm.setHeaderText(null);
            confirm.showAndWait().ifPresent(r -> {
                if (r == ButtonType.YES) {
                    GestorDatos.getInstance().getUsuarios().remove(sel);
                    GestorDatos.getInstance().guardarDatosTxt();
                    tabla.getItems().remove(sel);
                    setMsg(lblFeedback, "Usuario '" + sel.getNombre() + "' eliminado.", true);
                }
            });
        });

        acciones.getChildren().addAll(btnEliminar, lblFeedback);

        VBox.setVgrow(tabla, Priority.ALWAYS);
        panel.getChildren().addAll(lblTitulo, busquedaBar, tabla, acciones);
        rootLayout.setCenter(panel);
    }


    private void mostrarPanelEventos() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblTitulo = new Label("Control de Eventos");
        lblTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label lblProxy = new Label(" Operaciones protegidas por Proxy de seguridad");
        lblProxy.setStyle("-fx-text-fill: #A0A0A0; -fx-font-size: 12px;");

        TableView<Evento> tabla = new TableView<>();
        tabla.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-control-inner-background: " + LoginView.COLOR_TARJETA + ";");

        TableColumn<Evento, String> colNombre = new TableColumn<>("Nombre del Evento");
        colNombre.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombre()));
        colNombre.setPrefWidth(200);

        TableColumn<Evento, String> colCat = new TableColumn<>("Categoría");
        colCat.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getCategoria() != null ? d.getValue().getCategoria() : "N/A"));
        colCat.setPrefWidth(110);

        TableColumn<Evento, String> colCiudad = new TableColumn<>("Ciudad");
        colCiudad.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getCiudad() != null ? d.getValue().getCiudad() : "N/A"));
        colCiudad.setPrefWidth(100);

        TableColumn<Evento, String> colFecha = new TableColumn<>("Fecha");
        colFecha.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getFecha() != null ? DATE_FORMAT.format(d.getValue().getFecha()) : "N/A"));
        colFecha.setPrefWidth(100);

        TableColumn<Evento, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getEstado() != null
                        ? d.getValue().getEstado().getDescripcion() : "Sin estado"));
        colEstado.setPrefWidth(210);

        tabla.getColumns().addAll(colNombre, colCat, colCiudad, colFecha, colEstado);
        tabla.setRowFactory(tv -> {
            TableRow<Evento> row = new TableRow<>();
            row.setStyle("-fx-text-background-color: white; -fx-font-size: 13px;");
            return row;
        });
        tabla.getItems().addAll(GestorDatos.getInstance().getEventos());

        Label lblFeedback = new Label();
        lblFeedback.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");
        lblFeedback.setWrapText(true);

        HBox actionBar = new HBox(10);
        actionBar.setAlignment(Pos.CENTER_LEFT);

        Button btnEliminar = new Button("🗑 Eliminar");
        Button btnPausar   = new Button("⏸ Pausar");
        Button btnPublicar = new Button("▶ Publicar");
        Button btnCancelar = new Button("✖ Cancelar");

        btnEliminar.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 12;");
        btnPausar.setStyle(  "-fx-background-color: #F1C40F; -fx-text-fill: black;  -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 12;");
        btnPublicar.setStyle("-fx-background-color: #2ECC71; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 12;");
        btnCancelar.setStyle("-fx-background-color: #7F8C8D; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 12;");

        btnEliminar.setOnAction(e -> {
            Evento sel = tabla.getSelectionModel().getSelectedItem();
            if (sel == null) { setMsg(lblFeedback, "Selecciona un evento.", false); return; }
            boolean ok = eventosProxy.eliminarEvento(sel.getIdEvento());
            if (ok) { tabla.getItems().remove(sel); GestorDatos.getInstance().guardarDatosTxt(); setMsg(lblFeedback, "Evento eliminado.", true); }
            else     setMsg(lblFeedback, "Acceso denegado por Proxy.", false);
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
            sel.cancelarEvento("Cancelado desde panel de administración");
            tabla.refresh();
            setMsg(lblFeedback, "Evento '" + sel.getNombre() + "' cancelado.", true);
        });

        actionBar.getChildren().addAll(btnEliminar, btnPausar, btnPublicar, btnCancelar, lblFeedback);

        VBox.setVgrow(tabla, Priority.ALWAYS);
        panel.getChildren().addAll(lblTitulo, lblProxy, tabla, actionBar);
        rootLayout.setCenter(panel);
    }


    private void setMsg(Label lbl, String msg, boolean exito) {
        lbl.setStyle("-fx-font-weight: bold; -fx-font-size: 12px; -fx-text-fill: "
                + (exito ? "#2ECC71" : "#E74C3C") + ";");
        lbl.setText(msg);
    }

    private Button crearBotonMenu(String texto) {
        Button btn = new Button(texto);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.BASELINE_LEFT);
        btn.setPadding(new Insets(10));
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #A0A0A0; -fx-cursor: hand;");
        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: rgba(255,255,255,0.05); -fx-text-fill: white; -fx-cursor: hand;"));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #A0A0A0; -fx-cursor: hand;"));
        return btn;
    }

    private Button crearBotonAcceso(String texto, Runnable accion) {
        Button btn = new Button(texto);
        btn.setPrefWidth(160);
        btn.setPrefHeight(55);
        btn.setWrapText(true);
        btn.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-text-fill: white; -fx-font-size: 12px;"
                + "-fx-cursor: hand; -fx-background-radius: 8;");
        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: #2C3E50; -fx-text-fill: white; -fx-font-size: 12px;"
                        + "-fx-cursor: hand; -fx-background-radius: 8;"));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: " + LoginView.COLOR_TARJETA
                        + "; -fx-text-fill: white; -fx-font-size: 12px;"
                        + "-fx-cursor: hand; -fx-background-radius: 8;"));
        btn.setOnAction(e -> accion.run());
        return btn;
    }

    private VBox crearTarjetaEstadistica(String titulo, String valor, String color) {
        VBox card = new VBox(8);
        card.setPadding(new Insets(18));
        card.setPrefWidth(160);
        card.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-background-radius: 10;"
                + "-fx-border-color: " + color + "; -fx-border-width: 0 0 0 4; -fx-border-radius: 10;");

        Label lTitulo = new Label(titulo);
        lTitulo.setStyle("-fx-text-fill: #A0A0A0; -fx-font-size: 12px;");

        Label lValor = new Label(valor);
        lValor.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");
        lValor.setWrapText(true);

        card.getChildren().addAll(lTitulo, lValor);
        return card;
    }
}