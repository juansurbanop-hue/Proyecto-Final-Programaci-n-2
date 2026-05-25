package com.proyecto.view;

import com.proyecto.model.evento.Evento;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.patron.creacional.singleton.UserSession;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class DashboardUsuarioView {

    private Stage stage;
    public static final String COLOR_BARRA_LATERAL = "#1E2636";

    public DashboardUsuarioView(Stage stage) {
        this.stage = stage;
    }

    public void mostrar() {
        BorderPane rootLayout = new BorderPane();

        // --- BARRA LATERAL ---
        VBox sidebar = new VBox(25);
        sidebar.setPadding(new Insets(30, 20, 20, 20));
        sidebar.setStyle("-fx-background-color: " + COLOR_BARRA_LATERAL + ";");
        sidebar.setPrefWidth(240);

        Label lblLogo = new Label("TicketMaster Core");
        lblLogo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-padding: 0 0 20 0;");

        Button btnDashboard = new Button("🏠 Dashboard");
        btnDashboard.setMaxWidth(Double.MAX_VALUE);
        btnDashboard.setAlignment(Pos.BASELINE_LEFT);
        btnDashboard.setStyle("-fx-background-color: rgba(255, 159, 67, 0.1); -fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand; -fx-border-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-border-width: 0 0 0 3;");
        btnDashboard.setPadding(new Insets(12));

        Button btnTickets = new Button("🎫 Mis Tickets");
        btnTickets.setMaxWidth(Double.MAX_VALUE);
        btnTickets.setAlignment(Pos.BASELINE_LEFT);
        btnTickets.setStyle("-fx-background-color: transparent; -fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-cursor: hand;");
        btnTickets.setPadding(new Insets(12));

        // --- ACCIÓN: Ir a Mis Tickets ---
        btnTickets.setOnAction(e -> new MisTicketsView(stage).mostrar());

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

        Label lblWelcome = new Label("Eventos Destacados");
        lblWelcome.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: " + LoginView.COLOR_TEXTO_PRINCIPAL + ";");

        FlowPane gridEventos = new FlowPane();
        gridEventos.setHgap(20);
        gridEventos.setVgap(20);

        for (Evento evento : GestorDatos.getInstance().getEventos()) {
            VBox card = new VBox(10);
            card.setPadding(new Insets(15));
            card.setPrefWidth(260);
            card.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-background-radius: 12; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 0);");

            Rectangle imgPlaceholder = new Rectangle(230, 130, Color.web("#37474F"));
            imgPlaceholder.setArcWidth(10);
            imgPlaceholder.setArcHeight(10);

            Label lblNombre = new Label(evento.getNombre());
            lblNombre.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: " + LoginView.COLOR_TEXTO_PRINCIPAL + ";");

            Label lblDetalle = new Label("🏢 " + evento.getRecintoAsociado().getNombre() + "\n📅 " + evento.getFecha().toString().substring(0, 10));
            lblDetalle.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-font-size: 12px;");

            Button btnReservar = new Button("Reservar →");
            btnReservar.setStyle("-fx-background-color: transparent; -fx-border-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-border-radius: 5; -fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-cursor: hand;");

            btnReservar.setOnAction(e -> {
                ReservaView reservaView = new ReservaView(stage, evento);
                reservaView.mostrar();
            });

            card.getChildren().addAll(imgPlaceholder, lblNombre, lblDetalle, new Separator(), btnReservar);
            gridEventos.getChildren().add(card);
        }

        ScrollPane scroll = new ScrollPane(gridEventos);
        scroll.setStyle("-fx-background: " + LoginView.COLOR_FONDO_MAIN + "; -fx-background-color: transparent;");
        scroll.setFitToWidth(true);

        centerPanel.getChildren().addAll(lblWelcome, scroll);
        rootLayout.setCenter(centerPanel);

        Scene scene = new Scene(rootLayout, 1000, 650);
        stage.setScene(scene);
    }
}