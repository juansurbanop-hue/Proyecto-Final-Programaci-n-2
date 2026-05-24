package com.proyecto.view;

import com.proyecto.patron.creacional.singleton.UserSession;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashboardAdminView {

    private Stage stage;

    public DashboardAdminView(Stage stage) {
        this.stage = stage;
    }

    public void mostrar() {
        BorderPane rootLayout = new BorderPane();
        rootLayout.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        VBox header = new VBox(10);
        header.setPadding(new Insets(15));
        header.setStyle("-fx-background-color: " + DashboardUsuarioView.COLOR_BARRA_LATERAL + ";");

        Label lbl = new Label("PANEL ADMINISTRATIVO CORPORATIVO");
        lbl.setStyle("-fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-font-weight: bold;");
        header.getChildren().add(lbl);
        rootLayout.setTop(header);

        VBox centerBox = new VBox(20);
        centerBox.setAlignment(Pos.CENTER);

        Label msg = new Label("Autenticación Completa del Administrador.");
        msg.setStyle("-fx-text-fill: white; -fx-font-size: 16px;");

        Button btnLogout = new Button("Cerrar Sesión");
        btnLogout.setStyle("-fx-background-color: transparent; -fx-border-color: #E74C3C; -fx-text-fill: #E74C3C; -fx-cursor: hand;");

        btnLogout.setOnAction(e -> {
            UserSession.obtenerInstancia().logout();
            new LoginView(stage).mostrar();
        });

        centerBox.getChildren().addAll(msg, btnLogout);
        rootLayout.setCenter(centerBox);

        Scene scene = new Scene(rootLayout, 1000, 650);
        stage.setScene(scene);
    }
}
