package com.proyecto.view;

import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class RegistroView {

    private Stage stage;

    public RegistroView(Stage stage) {
        this.stage = stage;
    }

    public void mostrar() {
        BorderPane rootLayout = new BorderPane();
        rootLayout.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        VBox regBox = new VBox(10);
        regBox.setAlignment(Pos.CENTER);
        regBox.setPadding(new Insets(25));
        regBox.setMaxWidth(400);
        regBox.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 15, 0, 0, 0);");

        Label title = new Label("Crear Cuenta Nueva");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_PRINCIPAL + ";");

        String fieldStyle = "-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + "; -fx-text-fill: white; -fx-prompt-text-fill: #888;";
        String labelStyle = "-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + ";";

        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Nombre completo (sin números)");
        txtNombre.setStyle(fieldStyle);

        TextField txtEmail = new TextField();
        txtEmail.setPromptText("ejemplo@correo.com");
        txtEmail.setStyle(fieldStyle);

        TextField txtTelefono = new TextField();
        txtTelefono.setPromptText("Teléfono celular");
        txtTelefono.setStyle(fieldStyle);

        ComboBox<String> comboPago = new ComboBox<>();
        comboPago.getItems().addAll("TARJETA", "PSE", "EFECTIVO");
        comboPago.setValue("TARJETA");
        comboPago.setMaxWidth(Double.MAX_VALUE);
        comboPago.setStyle(
                "-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + "; " +
                        "-fx-mark-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; " +
                        "-fx-text-fill: white; -fx-font-size: 13px; -fx-cursor: hand;"
        );

        comboPago.setCellFactory(lv -> new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("-fx-background-color: transparent;");
                } else {
                    setText(item);
                    setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-text-fill: white; -fx-padding: 10 12; -fx-border-color: #37474F; -fx-border-width: 0 0 1 0; -fx-cursor: hand;");
                }
            }
        });

        comboPago.setButtonCell(new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item);
                    setStyle("-fx-text-fill: white;");
                }
            }
        });

        PasswordField txtPass = new PasswordField();
        txtPass.setPromptText("Mínimo 8 caracteres");
        txtPass.setStyle(fieldStyle);

        Label lblReglas = new Label("⚠️ La contraseña debe tener al menos 8 caracteres.");
        lblReglas.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-font-size: 11px;");

        Button btnRegistrar = new Button("Completar Registro");
        btnRegistrar.setMaxWidth(Double.MAX_VALUE);
        btnRegistrar.setStyle("-fx-background-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8; -fx-cursor: hand;");

        Button btnRegresar = new Button("⬅ Volver al Login");
        btnRegresar.setMaxWidth(Double.MAX_VALUE);
        btnRegresar.setStyle("-fx-background-color: transparent; -fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-cursor: hand;");

        Label lblFeedback = new Label();
        lblFeedback.setStyle("-fx-text-fill: #E74C3C; -fx-font-weight: bold; -fx-font-size: 12px;");
        lblFeedback.setWrapText(true);

        Label l1 = new Label("Nombre Completo:"); l1.setStyle(labelStyle);
        Label l2 = new Label("Correo Electrónico:"); l2.setStyle(labelStyle);
        Label l3 = new Label("Teléfono:"); l3.setStyle(labelStyle);
        Label l4 = new Label("Método de Pago:"); l4.setStyle(labelStyle);
        Label l5 = new Label("Contraseña:"); l5.setStyle(labelStyle);

        regBox.getChildren().addAll(title, l1, txtNombre, l2, txtEmail, l3, txtTelefono, l4, comboPago, l5, txtPass, lblReglas, btnRegistrar, btnRegresar, lblFeedback);
        rootLayout.setCenter(regBox);

        btnRegistrar.setOnAction(e -> {
            String nombre = txtNombre.getText().trim();
            String email = txtEmail.getText().trim();
            String tel = txtTelefono.getText().trim();
            String pagoFav = comboPago.getValue();
            String pass = txtPass.getText().trim();

            if (nombre.isEmpty() || email.isEmpty() || tel.isEmpty() || pass.isEmpty()) {
                lblFeedback.setText("Todos los campos son obligatorios.");
                return;
            }

            if (!nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$")) {
                lblFeedback.setText("El nombre no puede contener números ni caracteres especiales.");
                return;
            }

            if (!email.matches("^[^@\\s]+@[^@\\s]+\\.com$")) {
                lblFeedback.setText("El correo debe tener el formato: texto@texto.com");
                return;
            }

            if (pass.length() < 8) {
                lblFeedback.setText("La contraseña debe tener mínimo 8 caracteres.");
                return;
            }

            if (GestorDatos.getInstance().buscarUsuarioPorCorreo(email).isPresent()) {
                lblFeedback.setText("Este correo ya está registrado en el sistema.");
                return;
            }

            String nuevoId = "U" + String.format("%03d", GestorDatos.getInstance().getUsuarios().size() + 1);
            Usuario nuevoUsuario = new Usuario(nuevoId, nombre, email, tel, pagoFav, "USUARIO", pass);
            GestorDatos.getInstance().agregarUsuario(nuevoUsuario);
            GestorDatos.getInstance().guardarDatosTxt();

            new LoginView(stage).mostrar();
        });

        btnRegresar.setOnAction(e -> new LoginView(stage).mostrar());

        Scene scene = new Scene(rootLayout, 1000, 650);
        stage.setScene(scene);
    }
}