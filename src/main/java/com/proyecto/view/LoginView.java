package com.proyecto.view;

import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.patron.creacional.singleton.UserSession;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.Optional;

public class LoginView {

    private Stage stage;

    public static final String COLOR_FONDO_MAIN = "#181A1F";
    public static final String COLOR_TARJETA = "#242E42";
    public static final String COLOR_TEXTO_PRINCIPAL = "#FFFFFF";
    public static final String COLOR_TEXTO_SECUNDARIO = "#A0A0A0";
    public static final String COLOR_HIGHLIGHT_NARANJA = "#FF9F43";

    public LoginView(Stage stage) {
        this.stage = stage;
    }

    public void mostrar() {
        BorderPane rootLayout = new BorderPane();
        rootLayout.setStyle("-fx-background-color: " + COLOR_FONDO_MAIN + ";");

        VBox formBox = new VBox(15);
        formBox.setAlignment(Pos.CENTER);
        formBox.setPadding(new Insets(40));
        formBox.setMaxWidth(400);
        formBox.setStyle("-fx-background-color: " + COLOR_TARJETA + "; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 15, 0, 0, 0);");

        Label title = new Label("Inicio de Sesión");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setStyle("-fx-text-fill: " + COLOR_TEXTO_PRINCIPAL + ";");

        TextField txtEmail = new TextField();
        txtEmail.setPromptText("Correo Electrónico");
        txtEmail.setStyle("-fx-background-color: " + COLOR_FONDO_MAIN + "; -fx-text-fill: white; -fx-prompt-text-fill: #888;");

        PasswordField txtPassword = new PasswordField();
        txtPassword.setPromptText("Contraseña");
        txtPassword.setStyle("-fx-background-color: " + COLOR_FONDO_MAIN + "; -fx-text-fill: white; -fx-prompt-text-fill: #888;");

        Button btnLogin = new Button("Ingresar");
        btnLogin.setMaxWidth(Double.MAX_VALUE);
        btnLogin.setStyle("-fx-background-color: " + COLOR_HIGHLIGHT_NARANJA + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8; -fx-cursor: hand;");

        Separator separator = new Separator();

        Label lblRegistroPrompt = new Label("¿No tienes cuenta?");
        lblRegistroPrompt.setStyle("-fx-text-fill: " + COLOR_TEXTO_SECUNDARIO + "; -fx-font-size: 12px;");

        Button btnIrARegistro = new Button("Registrarse Ahora");
        btnIrARegistro.setMaxWidth(Double.MAX_VALUE);
        btnIrARegistro.setStyle("-fx-background-color: transparent; -fx-text-fill: " + COLOR_HIGHLIGHT_NARANJA + "; -fx-border-color: " + COLOR_HIGHLIGHT_NARANJA + "; -fx-border-radius: 5; -fx-cursor: hand;");

        Label lblError = new Label();
        lblError.setStyle("-fx-text-fill: #E74C3C; -fx-font-weight: bold; -fx-font-size: 12px;");

        Label lblCorreo = new Label("Correo:");
        lblCorreo.setStyle("-fx-text-fill: " + COLOR_TEXTO_SECUNDARIO + ";");
        Label lblPass = new Label("Contraseña:");
        lblPass.setStyle("-fx-text-fill: " + COLOR_TEXTO_SECUNDARIO + ";");

        formBox.getChildren().addAll(
                title, lblCorreo, txtEmail, lblPass, txtPassword,
                btnLogin, separator, lblRegistroPrompt, btnIrARegistro, lblError
        );
        rootLayout.setCenter(formBox);

        btnLogin.setOnAction(e -> {
            String email = txtEmail.getText().trim();
            String pass = txtPassword.getText().trim();

            if (email.isEmpty() || pass.isEmpty()) {
                lblError.setText("Debe diligenciar todos los campos.");
                return;
            }

            Optional<Usuario> usuarioOpt = GestorDatos.getInstance().buscarUsuarioPorCorreo(email);
            if (usuarioOpt.isPresent()) {
                Usuario u = usuarioOpt.get();
                if (u.getContrasena().equals(pass)) {
                    UserSession.obtenerInstancia().login(u);
                    if (UserSession.obtenerInstancia().esAdministrador()) {
                        new DashboardAdminView(stage).mostrar();
                    } else {
                        new DashboardUsuarioView(stage).mostrar();
                    }
                } else {
                    lblError.setText("Contraseña inválida.");
                }
            } else {
                lblError.setText("El correo electrónico no está registrado.");
            }
        });

        btnIrARegistro.setOnAction(e -> new RegistroView(stage).mostrar());

        Scene scene = new Scene(rootLayout, 1000, 650);
        stage.setScene(scene);
        stage.show();
    }
}