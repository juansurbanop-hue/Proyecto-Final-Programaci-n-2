package com.proyecto.view;

import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.patron.creacional.singleton.UserSession;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class PerfilView {
    private Stage stage;
    public PerfilView(Stage stage) { this.stage = stage; }

    public void mostrar() {
        Usuario u = UserSession.obtenerInstancia().obtenerUsuarioActual();
        BorderPane root = new BorderPane();
        VBox form = new VBox(15);
        form.setPadding(new Insets(30));

        TextField txtNombre = new TextField(u.getNombre());
        TextField txtCorreo = new TextField(u.getCorreo());
        TextField txtTel = new TextField(u.getTelefono());

        Button btnGuardar = new Button("Guardar Cambios");
        btnGuardar.setOnAction(e -> {
            u.setNombre(txtNombre.getText());
            u.setTelefono(txtTel.getText());
            GestorDatos.getInstance().actualizarUsuario(u);
            GestorDatos.getInstance().guardarDatosTxt();
            new Alert(Alert.AlertType.INFORMATION, "Perfil actualizado").show();
        });

        form.getChildren().addAll(new Label("Nombre:"), txtNombre, new Label("Teléfono:"), txtTel, btnGuardar);
        root.setCenter(form);
        stage.setScene(new Scene(root, 400, 300));
    }
}
