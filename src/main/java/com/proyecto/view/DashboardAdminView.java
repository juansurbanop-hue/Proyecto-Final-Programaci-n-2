package com.proyecto.view;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.comportamental.state.evento.EventoPausadoState;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.patron.creacional.singleton.UserSession;
import com.proyecto.patron.estructural.proxy.GestionEventosProxy;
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

    // Instancia de nuestro Proxy de Seguridad
    private GestionEventosProxy eventosProxy;

    public DashboardAdminView(Stage stage) {
        this.stage = stage;
        this.eventosProxy = new GestionEventosProxy();
    }

    public void mostrar() {
        rootLayout = new BorderPane();
        rootLayout.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        // --- BARRA LATERAL (MENÚ) ---
        VBox sidebar = new VBox(25);
        sidebar.setPadding(new Insets(30, 20, 20, 20));
        sidebar.setStyle("-fx-background-color: " + COLOR_BARRA_LATERAL + ";");
        sidebar.setPrefWidth(240);

        Label lblLogo = new Label("TicketMaster Admin");
        lblLogo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #E74C3C; -fx-padding: 0 0 20 0;");

        Button btnInicio = crearBotonMenu("🏠 Panel Principal");
        Button btnUsuarios = crearBotonMenu("👥 Usuarios Registrados");
        Button btnEventos = crearBotonMenu("📅 Gestión de Eventos");

        // --- ACCIONES DEL MENÚ ---
        btnInicio.setOnAction(e -> mostrarPanelEstadisticas());
        btnUsuarios.setOnAction(e -> mostrarPanelUsuarios());
        btnEventos.setOnAction(e -> mostrarPanelEventos());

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

        sidebar.getChildren().addAll(lblLogo, btnInicio, btnUsuarios, btnEventos, spacer, btnLogout);
        rootLayout.setLeft(sidebar);

        // --- CARGAR VISTA POR DEFECTO ---
        mostrarPanelEstadisticas();

        Scene scene = new Scene(rootLayout, 1100, 700);
        stage.setScene(scene);
    }

    // ========================================================================
    // 1. PANEL DE ESTADÍSTICAS Y RESUMEN
    // ========================================================================
    private void mostrarPanelEstadisticas() {
        VBox centerPanel = new VBox(30);
        centerPanel.setPadding(new Insets(40));
        centerPanel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblWelcome = new Label("Panel de Control Principal");
        lblWelcome.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: white;");

        HBox statsBox = new HBox(20);

        List<Usuario> usuarios = GestorDatos.getInstance().getUsuarios();
        List<Evento> eventos = GestorDatos.getInstance().getEventos();
        List<Compra> compras = GestorDatos.getInstance().getCompras();

        double ingresosTotales = compras.stream().mapToDouble(Compra::getTotal).sum();

        VBox cardUsers = crearTarjetaEstadistica("Usuarios Activos", String.valueOf(usuarios.size()), "#9B59B6");
        VBox cardEventos = crearTarjetaEstadistica("Eventos Creados", String.valueOf(eventos.size()), "#3498DB");
        VBox cardVentas = crearTarjetaEstadistica("Ingresos Totales", "$" + String.format("%,.0f", ingresosTotales), "#2ECC71");

        statsBox.getChildren().addAll(cardUsers, cardEventos, cardVentas);

        Label lblInstruccion = new Label("Utiliza el menú lateral para navegar por los módulos seguros.");
        lblInstruccion.setStyle("-fx-text-fill: #A0A0A0; -fx-font-size: 14px;");

        centerPanel.getChildren().addAll(lblWelcome, statsBox, lblInstruccion);
        rootLayout.setCenter(centerPanel);
    }

    // ========================================================================
    // 2. PANEL DE GESTIÓN DE USUARIOS
    // ========================================================================
    private void mostrarPanelUsuarios() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblTitulo = new Label("Directorio de Usuarios");
        lblTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        TableView<Usuario> tabla = new TableView<>();
        tabla.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-control-inner-background: " + LoginView.COLOR_TARJETA + ";");

        TableColumn<Usuario, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getIdUsuario()));

        TableColumn<Usuario, String> colNombre = new TableColumn<>("Nombre Completo");
        colNombre.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombre()));
        colNombre.setPrefWidth(200);

        TableColumn<Usuario, String> colCorreo = new TableColumn<>("Correo Electrónico");
        colCorreo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCorreo()));
        colCorreo.setPrefWidth(220);

        TableColumn<Usuario, String> colRol = new TableColumn<>("Rol");
        colRol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRol()));

        tabla.getColumns().addAll(colId, colNombre, colCorreo, colRol);

        tabla.setRowFactory(tv -> new TableRow<Usuario>() {
            @Override
            protected void updateItem(Usuario item, boolean empty) {
                super.updateItem(item, empty);
                setStyle(empty || item == null ? "" : "-fx-text-background-color: white; -fx-font-size: 13px;");
            }
        });

        tabla.getItems().addAll(GestorDatos.getInstance().getUsuarios());

        panel.getChildren().addAll(lblTitulo, tabla);
        VBox.setVgrow(tabla, Priority.ALWAYS);
        rootLayout.setCenter(panel);
    }

    // ========================================================================
    // 3. PANEL DE GESTIÓN DE EVENTOS (CON PROXY)
    // ========================================================================
    private void mostrarPanelEventos() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblTitulo = new Label("Control de Eventos (Protegido por Proxy)");
        lblTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        TableView<Evento> tabla = new TableView<>();
        tabla.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-control-inner-background: " + LoginView.COLOR_TARJETA + ";");

        TableColumn<Evento, String> colNombre = new TableColumn<>("Nombre del Evento");
        colNombre.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombre()));
        colNombre.setPrefWidth(200);

        TableColumn<Evento, String> colCat = new TableColumn<>("Categoría");
        colCat.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCategoria()));
        colCat.setPrefWidth(120);

        TableColumn<Evento, String> colEstado = new TableColumn<>("Estado Actual");
        colEstado.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getEstado() != null ? data.getValue().getEstado().getClass().getSimpleName().replace("State", "") : "Desconocido"
        ));
        colEstado.setPrefWidth(150);

        tabla.getColumns().addAll(colNombre, colCat, colEstado);

        tabla.setRowFactory(tv -> new TableRow<Evento>() {
            @Override
            protected void updateItem(Evento item, boolean empty) {
                super.updateItem(item, empty);
                setStyle(empty || item == null ? "" : "-fx-text-background-color: white; -fx-font-size: 13px;");
            }
        });

        tabla.getItems().addAll(GestorDatos.getInstance().getEventos());

        // --- BOTONES DE ACCIÓN ---
        HBox actionBar = new HBox(15);
        actionBar.setAlignment(Pos.CENTER_LEFT);

        Button btnEliminar = new Button("🗑 Eliminar Evento");
        btnEliminar.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 15;");

        Button btnPausar = new Button("⏸ Pausar Evento");
        btnPausar.setStyle("-fx-background-color: #F1C40F; -fx-text-fill: black; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 15;");

        Label lblFeedback = new Label();
        lblFeedback.setStyle("-fx-text-fill: #E74C3C; -fx-font-weight: bold;");

        // --- LÓGICA CON EL PROXY ---
        btnEliminar.setOnAction(e -> {
            Evento seleccionado = tabla.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                lblFeedback.setText("Selecciona un evento de la tabla primero.");
                return;
            }

            // Llamada al PROXY: Verificará sesión y rol antes de borrar
            boolean exito = eventosProxy.eliminarEvento(seleccionado.getIdEvento());
            if (exito) {
                tabla.getItems().remove(seleccionado);
                GestorDatos.getInstance().guardarDatosTxt();
                lblFeedback.setStyle("-fx-text-fill: #2ECC71;"); // Verde éxito
                lblFeedback.setText("✅ Evento eliminado correctamente vía Proxy.");
            } else {
                lblFeedback.setStyle("-fx-text-fill: #E74C3C;"); // Rojo error
                lblFeedback.setText("❌ Acceso Denegado por Proxy o error al eliminar.");
            }
        });

        btnPausar.setOnAction(e -> {
            Evento seleccionado = tabla.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                lblFeedback.setText("Selecciona un evento de la tabla primero.");
                return;
            }

            // Cambiamos el estado usando tu patrón State
            seleccionado.setEstado(new EventoPausadoState());
            tabla.refresh(); // Actualiza la tabla para mostrar el nuevo estado
            lblFeedback.setStyle("-fx-text-fill: #3498DB;");
            lblFeedback.setText("⏸ El evento ha sido pausado exitosamente.");
        });

        actionBar.getChildren().addAll(btnEliminar, btnPausar, lblFeedback);

        panel.getChildren().addAll(lblTitulo, tabla, actionBar);
        VBox.setVgrow(tabla, Priority.ALWAYS);
        rootLayout.setCenter(panel);
    }

    // ========================================================================
    // MÉTODOS AUXILIARES DE DISEÑO
    // ========================================================================
    private Button crearBotonMenu(String texto) {
        Button btn = new Button(texto);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.BASELINE_LEFT);
        btn.setPadding(new Insets(12));
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #A0A0A0; -fx-cursor: hand;");

        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: rgba(255,255,255,0.05); -fx-text-fill: white; -fx-cursor: hand;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #A0A0A0; -fx-cursor: hand;"));

        return btn;
    }

    private VBox crearTarjetaEstadistica(String titulo, String valor, String colorHex) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setPrefWidth(220);
        card.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 0); -fx-border-color: " + colorHex + "; -fx-border-width: 0 0 0 4; -fx-border-radius: 10;");

        Label lblTitulo = new Label(titulo);
        lblTitulo.setStyle("-fx-text-fill: #A0A0A0; -fx-font-size: 14px;");

        Label lblValor = new Label(valor);
        lblValor.setStyle("-fx-text-fill: white; -fx-font-size: 28px; -fx-font-weight: bold;");

        card.getChildren().addAll(lblTitulo, lblValor);
        return card;
    }
}
