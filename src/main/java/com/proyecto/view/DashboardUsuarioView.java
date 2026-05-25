package com.proyecto.view;

import com.proyecto.model.evento.Evento;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.patron.creacional.singleton.UserSession;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.util.List;
import java.util.stream.Collectors;

public class DashboardUsuarioView {

    private final Stage stage;
    public static final String COLOR_BARRA_LATERAL = "#1E2636";

    public DashboardUsuarioView(Stage stage) {
        this.stage = stage;
    }

    public void mostrar() {
        BorderPane rootLayout = new BorderPane();


        VBox sidebar = new VBox(25);
        sidebar.setPadding(new Insets(30, 20, 20, 20));
        sidebar.setStyle("-fx-background-color: " + COLOR_BARRA_LATERAL + ";");
        sidebar.setPrefWidth(240);

        Label lblLogo = new Label("TicketMaster Core");
        lblLogo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: "
                + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-padding: 0 0 20 0;");

        Button btnDashboard = new Button(" Dashboard");
        btnDashboard.setMaxWidth(Double.MAX_VALUE);
        btnDashboard.setAlignment(Pos.BASELINE_LEFT);
        btnDashboard.setStyle("-fx-background-color: rgba(255,159,67,0.1); -fx-text-fill: "
                + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-font-weight: bold;"
                + "-fx-background-radius: 8; -fx-cursor: hand;"
                + "-fx-border-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-border-width: 0 0 0 3;");
        btnDashboard.setPadding(new Insets(12));

        Button btnTickets = new Button(" Mis Tickets");
        btnTickets.setMaxWidth(Double.MAX_VALUE);
        btnTickets.setAlignment(Pos.BASELINE_LEFT);
        btnTickets.setStyle("-fx-background-color: transparent; -fx-text-fill: "
                + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-cursor: hand;");
        btnTickets.setPadding(new Insets(12));
        btnTickets.setOnAction(e -> new MisTicketsView(stage).mostrar());

        Button btnPerfil = new Button("👤 Mi Perfil");
        btnPerfil.setMaxWidth(Double.MAX_VALUE);
        btnPerfil.setAlignment(Pos.BASELINE_LEFT);
        btnPerfil.setStyle("-fx-background-color: transparent; -fx-text-fill: "
                + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-cursor: hand;");
        btnPerfil.setPadding(new Insets(12));
        btnPerfil.setOnAction(e -> new PerfilView(stage).mostrar());

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button btnLogout = new Button(" Cerrar Sesión");
        btnLogout.setMaxWidth(Double.MAX_VALUE);
        btnLogout.setAlignment(Pos.BASELINE_LEFT);
        btnLogout.setStyle("-fx-background-color: transparent; -fx-text-fill: #E74C3C; -fx-cursor: hand;");
        btnLogout.setOnAction(e -> {
            UserSession.obtenerInstancia().logout();
            new LoginView(stage).mostrar();
        });

        sidebar.getChildren().addAll(lblLogo, btnDashboard, btnTickets, btnPerfil, spacer, btnLogout);
        rootLayout.setLeft(sidebar);


        VBox centerPanel = new VBox(20);
        centerPanel.setPadding(new Insets(30));
        centerPanel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblTitulo = new Label("Explorar Eventos");
        lblTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: "
                + LoginView.COLOR_TEXTO_PRINCIPAL + ";");


        HBox filtrosBar = new HBox(12);
        filtrosBar.setAlignment(Pos.CENTER_LEFT);
        filtrosBar.setPadding(new Insets(10, 0, 5, 0));

        String fieldStyle = "-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-text-fill: white; -fx-prompt-text-fill: #888;";

        TextField txtBuscar = new TextField();
        txtBuscar.setPromptText("Buscar por nombre...");
        txtBuscar.setPrefWidth(180);
        txtBuscar.setStyle(fieldStyle);

        ComboBox<String> cmbCategoria = new ComboBox<>();
        cmbCategoria.getItems().addAll("Todas las categorías", "Concierto", "Teatro", "Conferencia");
        cmbCategoria.getSelectionModel().selectFirst();
        cmbCategoria.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-text-fill: white;");

        ComboBox<String> cmbCiudad = new ComboBox<>();
        cmbCiudad.getItems().add("Todas las ciudades");
        GestorDatos.getInstance().getEventos().stream()
                .map(Evento::getCiudad)
                .filter(c -> c != null && !c.isEmpty())
                .distinct()
                .forEach(cmbCiudad.getItems()::add);
        cmbCiudad.getSelectionModel().selectFirst();
        cmbCiudad.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-text-fill: white;");

        ComboBox<String> cmbPrecio = new ComboBox<>();
        cmbPrecio.getItems().addAll("Cualquier precio", "Hasta $100.000", "Hasta $200.000", "Más de $200.000");
        cmbPrecio.getSelectionModel().selectFirst();
        cmbPrecio.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-text-fill: white;");

        Button btnFiltrar = new Button(" Filtrar");
        btnFiltrar.setStyle("-fx-background-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA
                + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 6 14;");

        Button btnLimpiar = new Button("Limpiar");
        btnLimpiar.setStyle("-fx-background-color: #37474F; -fx-text-fill: white; -fx-cursor: hand; -fx-padding: 6 14;");

        filtrosBar.getChildren().addAll(
                txtBuscar, cmbCategoria, cmbCiudad, cmbPrecio, btnFiltrar, btnLimpiar
        );


        FlowPane gridEventos = new FlowPane();
        gridEventos.setHgap(20);
        gridEventos.setVgap(20);


        renderizarEventos(gridEventos, GestorDatos.getInstance().getEventos());

        ScrollPane scroll = new ScrollPane(gridEventos);
        scroll.setStyle("-fx-background: " + LoginView.COLOR_FONDO_MAIN + "; -fx-background-color: transparent;");
        scroll.setFitToWidth(true);

        VBox.setVgrow(scroll, Priority.ALWAYS);


        btnFiltrar.setOnAction(e -> {
            String busqueda  = txtBuscar.getText().trim().toLowerCase();
            String categoria = cmbCategoria.getValue();
            String ciudad    = cmbCiudad.getValue();
            String precio    = cmbPrecio.getValue();

            List<Evento> filtrados = GestorDatos.getInstance().getEventos().stream()
                    .filter(ev -> busqueda.isEmpty()
                            || ev.getNombre().toLowerCase().contains(busqueda)
                            || (ev.getDescripcion() != null && ev.getDescripcion().toLowerCase().contains(busqueda)))
                    .filter(ev -> categoria.equals("Todas las categorías")
                            || (ev.getCategoria() != null && ev.getCategoria().equalsIgnoreCase(categoria)))
                    .filter(ev -> ciudad.equals("Todas las ciudades")
                            || (ev.getCiudad() != null && ev.getCiudad().equalsIgnoreCase(ciudad)))
                    .filter(ev -> {
                        if (precio.equals("Cualquier precio")) return true;
                        double precioBase = ev.getRecintoAsociado() != null
                                && !ev.getRecintoAsociado().getConjuntoZonas().isEmpty()
                                ? ev.getRecintoAsociado().getConjuntoZonas().get(0).getPrecioBase()
                                : 0;
                        return switch (precio) {
                            case "Hasta $100.000"   -> precioBase <= 100000;
                            case "Hasta $200.000"   -> precioBase <= 200000;
                            case "Más de $200.000"  -> precioBase > 200000;
                            default -> true;
                        };
                    })
                    .collect(Collectors.toList());

            renderizarEventos(gridEventos, filtrados);
        });

        btnLimpiar.setOnAction(e -> {
            txtBuscar.clear();
            cmbCategoria.getSelectionModel().selectFirst();
            cmbCiudad.getSelectionModel().selectFirst();
            cmbPrecio.getSelectionModel().selectFirst();
            renderizarEventos(gridEventos, GestorDatos.getInstance().getEventos());
        });

        centerPanel.getChildren().addAll(lblTitulo, filtrosBar, scroll);
        rootLayout.setCenter(centerPanel);

        Scene scene = new Scene(rootLayout, 1050, 680);
        stage.setScene(scene);
    }


    private void renderizarEventos(FlowPane grid, List<Evento> eventos) {
        grid.getChildren().clear();

        if (eventos.isEmpty()) {
            Label lblVacio = new Label("No se encontraron eventos con esos filtros.");
            lblVacio.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-font-size: 14px;");
            grid.getChildren().add(lblVacio);
            return;
        }

        for (Evento evento : eventos) {
            VBox card = new VBox(10);
            card.setPadding(new Insets(15));
            card.setPrefWidth(260);
            card.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                    + "; -fx-background-radius: 12;"
                    + "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 0);");


            StackPane imgArea = new StackPane();
            Rectangle rect = new Rectangle(230, 120, Color.web("#37474F"));
            rect.setArcWidth(10); rect.setArcHeight(10);
            Label lblCat = new Label(evento.getCategoria() != null ? evento.getCategoria().toUpperCase() : "EVENTO");
            lblCat.setStyle("-fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA
                    + "; -fx-font-weight: bold; -fx-font-size: 13px;");
            imgArea.getChildren().addAll(rect, lblCat);

            Label lblNombre = new Label(evento.getNombre());
            lblNombre.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: "
                    + LoginView.COLOR_TEXTO_PRINCIPAL + ";");
            lblNombre.setWrapText(true);

            String recinto = evento.getRecintoAsociado() != null
                    ? evento.getRecintoAsociado().getNombre() : "Por definir";
            String ciudad  = evento.getCiudad() != null ? evento.getCiudad() : "";
            String fecha   = evento.getFecha() != null
                    ? evento.getFecha().toString().substring(0, 10) : "Por definir";
            String precioStr = evento.getRecintoAsociado() != null
                    && !evento.getRecintoAsociado().getConjuntoZonas().isEmpty()
                    ? "$" + String.format("%,.0f",
                    evento.getRecintoAsociado().getConjuntoZonas().get(0).getPrecioBase())
                    : "Consultar";

            Label lblDetalle = new Label(" " + recinto + "\n " + ciudad + "\n " + fecha + "\n Desde " + precioStr);
            lblDetalle.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-font-size: 12px;");

            Button btnDetalle   = new Button("Ver detalle");
            Button btnReservar  = new Button("Reservar →");

            btnDetalle.setStyle("-fx-background-color: transparent; -fx-border-color: #3498DB;"
                    + "-fx-border-radius: 5; -fx-text-fill: #3498DB; -fx-cursor: hand; -fx-font-size: 12px;");
            btnReservar.setStyle("-fx-background-color: transparent; -fx-border-color: "
                    + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-border-radius: 5; -fx-text-fill: "
                    + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-cursor: hand; -fx-font-size: 12px;");

            btnDetalle.setOnAction(e -> new DetalleEventoView(stage, evento).mostrar());
            btnReservar.setOnAction(e -> new ReservaView(stage, evento).mostrar());

            HBox botones = new HBox(8, btnDetalle, btnReservar);

            card.getChildren().addAll(imgArea, lblNombre, lblDetalle, new Separator(), botones);
            grid.getChildren().add(card);
        }
    }
}