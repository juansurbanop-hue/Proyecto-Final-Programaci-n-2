package com.proyecto.view;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.ubicacion.*;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ModificarCompraView {

    private final Stage stage;
    private final Compra compra;

    private static final double COSTO_VIP          = 50000;
    private static final double COSTO_SEGURO        = 15000;
    private static final double COSTO_PARQUEADERO   = 20000;

    public ModificarCompraView(Stage stage, Compra compra) {
        this.stage  = stage;
        this.compra = compra;
    }

    public void mostrar() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        VBox container = new VBox(15);
        container.setAlignment(Pos.CENTER);
        container.setMaxWidth(500);
        container.setPadding(new Insets(30));
        container.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-background-radius: 12;");

        Label titulo = new Label("Modificar Compra: " + compra.getIdCompra());
        titulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label lblInfo = new Label("Evento: " + (compra.getEvento() != null ? compra.getEvento().getNombre() : "N/A"));
        lblInfo.setStyle("-fx-text-fill: #A0A0A0;");

        // Selección de zona
        Label lblZona = new Label("Cambiar zona:");
        lblZona.setStyle("-fx-text-fill: #A0A0A0; -fx-font-weight: bold;");

        ComboBox<Zona> comboZonas = new ComboBox<>();
        comboZonas.setMaxWidth(Double.MAX_VALUE);
        comboZonas.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + "; -fx-text-fill: white;");

        if (compra.getEvento() != null && compra.getEvento().getRecintoAsociado() != null) {
            comboZonas.getItems().addAll(compra.getEvento().getRecintoAsociado().getConjuntoZonas());
        }

        comboZonas.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(Zona z, boolean empty) {
                super.updateItem(z, empty);
                setText(empty || z == null ? null : z.getNombre() + " - $" + String.format("%,.0f", z.getPrecioBase()));
            }
        });
        comboZonas.setButtonCell(new ListCell<>() {
            @Override protected void updateItem(Zona z, boolean empty) {
                super.updateItem(z, empty);
                setText(empty || z == null ? "Selecciona zona..." : z.getNombre() + " - $" + String.format("%,.0f", z.getPrecioBase()));
            }
        });

        // Selección de asiento
        Label lblAsiento = new Label("Cambiar asiento:");
        lblAsiento.setStyle("-fx-text-fill: #A0A0A0; -fx-font-weight: bold;");

        ComboBox<Asiento> comboAsientos = new ComboBox<>();
        comboAsientos.setMaxWidth(Double.MAX_VALUE);
        comboAsientos.setDisable(true);
        comboAsientos.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + "; -fx-text-fill: white;");

        comboZonas.setOnAction(e -> {
            Zona z = comboZonas.getValue();
            comboAsientos.getItems().clear();
            if (z != null) {
                z.getConfiguracionAsientos().stream()
                        .filter(a -> a.getEstado() == EstadoAsiento.DISPONIBLE)
                        .forEach(comboAsientos.getItems()::add);
                comboAsientos.setDisable(comboAsientos.getItems().isEmpty());
            }
        });

        comboAsientos.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(Asiento a, boolean empty) {
                super.updateItem(a, empty);
                setText(empty || a == null ? null : "Asiento " + a.getIdAsiento());
            }
        });
        comboAsientos.setButtonCell(new ListCell<>() {
            @Override protected void updateItem(Asiento a, boolean empty) {
                super.updateItem(a, empty);
                setText(empty || a == null ? "Selecciona asiento..." : "Asiento " + a.getIdAsiento());
            }
        });

        // Servicios adicionales
        Label lblAdicionales = new Label("Servicios adicionales:");
        lblAdicionales.setStyle("-fx-text-fill: #A0A0A0; -fx-font-weight: bold;");

        CheckBox chkVIP         = new CheckBox("Pase VIP (+ $" + String.format("%,.0f", COSTO_VIP) + ")");
        CheckBox chkSeguro      = new CheckBox("Seguro de cancelación (+ $" + String.format("%,.0f", COSTO_SEGURO) + ")");
        CheckBox chkParqueadero = new CheckBox("Parqueadero (+ $" + String.format("%,.0f", COSTO_PARQUEADERO) + ")");

        String chkStyle = "-fx-text-fill: white; -fx-cursor: hand;";
        chkVIP.setStyle(chkStyle); chkSeguro.setStyle(chkStyle); chkParqueadero.setStyle(chkStyle);

        VBox boxServicios = new VBox(8, chkVIP, chkSeguro, chkParqueadero);
        boxServicios.setPadding(new Insets(10));
        boxServicios.setStyle("-fx-background-color: rgba(255,255,255,0.05); -fx-background-radius: 8;");

        // Total dinámico
        Label lblTotal = new Label("Total estimado: $" + String.format("%,.0f", compra.getTotal()));
        lblTotal.setStyle("-fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-font-size: 16px; -fx-font-weight: bold;");

        Runnable actualizarTotal = () -> {
            double base = comboZonas.getValue() != null ? comboZonas.getValue().getPrecioBase() : compra.getTotal();
            double extra = 0;
            if (chkVIP.isSelected())         extra += COSTO_VIP;
            if (chkSeguro.isSelected())      extra += COSTO_SEGURO;
            if (chkParqueadero.isSelected()) extra += COSTO_PARQUEADERO;
            lblTotal.setText("Total estimado: $" + String.format("%,.0f", base + extra));
        };

        comboZonas.setOnAction(e -> {
            Zona z = comboZonas.getValue();
            comboAsientos.getItems().clear();
            if (z != null) {
                z.getConfiguracionAsientos().stream()
                        .filter(a -> a.getEstado() == EstadoAsiento.DISPONIBLE)
                        .forEach(comboAsientos.getItems()::add);
                comboAsientos.setDisable(comboAsientos.getItems().isEmpty());
            }
            actualizarTotal.run();
        });

        chkVIP.setOnAction(e -> actualizarTotal.run());
        chkSeguro.setOnAction(e -> actualizarTotal.run());
        chkParqueadero.setOnAction(e -> actualizarTotal.run());

        // Botones
        Button btnGuardar = new Button("Guardar cambios");
        btnGuardar.setMaxWidth(Double.MAX_VALUE);
        btnGuardar.setStyle("-fx-background-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA
                + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10; -fx-cursor: hand;");

        Button btnCancelar = new Button("Cancelar");
        btnCancelar.setMaxWidth(Double.MAX_VALUE);
        btnCancelar.setStyle("-fx-background-color: transparent; -fx-text-fill: #E74C3C;"
                + " -fx-border-color: #E74C3C; -fx-border-radius: 5; -fx-padding: 8; -fx-cursor: hand;");

        Label lblMsg = new Label();
        lblMsg.setStyle("-fx-font-size: 12px;"); lblMsg.setWrapText(true);

        btnGuardar.setOnAction(e -> {
            // Liberar asiento anterior si había
            if (!compra.getItems().isEmpty() && compra.getItems().get(0).getAsiento() != null) {
                compra.getItems().get(0).getAsiento().cambiarEstadoAsiento(EstadoAsiento.DISPONIBLE);
            }

            // Asignar nuevo asiento si eligió uno
            if (comboAsientos.getValue() != null) {
                Asiento nuevo = comboAsientos.getValue();
                nuevo.cambiarEstadoAsiento(EstadoAsiento.RESERVADO);
                if (!compra.getItems().isEmpty()) {
                    compra.getItems().get(0).setAsiento(nuevo);
                }
            }

            // Recalcular total
            double base = comboZonas.getValue() != null ? comboZonas.getValue().getPrecioBase() : compra.getTotal();
            double extra = 0;
            if (chkVIP.isSelected())         extra += COSTO_VIP;
            if (chkSeguro.isSelected())      extra += COSTO_SEGURO;
            if (chkParqueadero.isSelected()) extra += COSTO_PARQUEADERO;
            compra.setTotal(base + extra);

            GestorDatos.getInstance().guardarDatosTxt();

            lblMsg.setStyle("-fx-text-fill: #2ECC71;");
            lblMsg.setText("Compra modificada correctamente.");

            // Volver a mis tickets tras 1 segundo
            new Thread(() -> {
                try { Thread.sleep(1000); } catch (InterruptedException ex) { Thread.currentThread().interrupt(); }
                javafx.application.Platform.runLater(() -> new MisTicketsView(stage).mostrar());
            }).start();
        });

        btnCancelar.setOnAction(e -> new MisTicketsView(stage).mostrar());

        container.getChildren().addAll(
                titulo, lblInfo, new Separator(),
                lblZona, comboZonas,
                lblAsiento, comboAsientos,
                lblAdicionales, boxServicios,
                lblTotal, btnGuardar, btnCancelar, lblMsg
        );

        root.setCenter(container);
        stage.setScene(new Scene(root, 1000, 700));
    }
}