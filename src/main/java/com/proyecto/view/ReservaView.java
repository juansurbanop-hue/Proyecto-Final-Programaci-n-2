package com.proyecto.view;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.pago.EstadoPago;
import com.proyecto.model.pago.Pago;
import com.proyecto.model.ubicacion.Asiento;
import com.proyecto.model.ubicacion.EstadoAsiento;
import com.proyecto.model.ubicacion.Zona;
import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.comportamental.state.compra.CompraCreadaState;
import com.proyecto.patron.comportamental.strategy.PagoTarjetaStrategy;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.patron.creacional.singleton.UserSession;
import com.proyecto.patron.estructural.facade.CompraFacade;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.Date;

public class ReservaView {

    private Stage stage;
    private Evento evento;

    // Precios de los decoradores (Servicios adicionales)
    private static final double COSTO_VIP = 50000;
    private static final double COSTO_SEGURO = 15000;
    private static final double COSTO_PARQUEADERO = 20000;

    public ReservaView(Stage stage, Evento evento) {
        this.stage = stage;
        this.evento = evento;
    }

    public void mostrar() {
        BorderPane rootLayout = new BorderPane();
        rootLayout.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        VBox container = new VBox(15);
        container.setAlignment(Pos.CENTER);
        container.setPadding(new Insets(30));
        container.setMaxWidth(500);
        container.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-background-radius: 12; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 15, 0, 0, 0);");

        Label title = new Label("Proceso de Reserva Segura");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_PRINCIPAL + ";");

        Label lblEventoInfo = new Label("🎉 Evento: " + evento.getNombre() + "\n🏢 Lugar: " + evento.getRecintoAsociado().getNombre());
        lblEventoInfo.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-font-size: 14px; -fx-line-spacing: 5;");
        lblEventoInfo.setAlignment(Pos.CENTER);

        String fieldStyle = "-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + "; -fx-text-fill: white; -fx-font-size: 13px; -fx-cursor: hand;";
        String labelStyle = "-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-font-weight: bold;";

        // --- 1. SELECCIÓN DE ZONA ---
        Label lblZona = new Label("1. Selecciona la Zona:");
        lblZona.setStyle(labelStyle);

        ComboBox<Zona> comboZonas = new ComboBox<>();
        comboZonas.setMaxWidth(Double.MAX_VALUE);
        comboZonas.setStyle(fieldStyle);
        comboZonas.getItems().addAll(evento.getRecintoAsociado().getConjuntoZonas());

        comboZonas.setCellFactory(lv -> new ListCell<Zona>() {
            @Override
            protected void updateItem(Zona item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getNombre() + " - $" + String.format("%,.0f", item.getPrecioBase()));
                    setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-text-fill: white;");
                }
            }
        });
        comboZonas.setButtonCell(new ListCell<Zona>() {
            @Override
            protected void updateItem(Zona item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getNombre() + " - $" + String.format("%,.0f", item.getPrecioBase()));
                }
            }
        });

        // --- 2. SELECCIÓN DE ASIENTO ---
        Label lblAsiento = new Label("2. Selecciona tu Asiento:");
        lblAsiento.setStyle(labelStyle);

        ComboBox<Asiento> comboAsientos = new ComboBox<>();
        comboAsientos.setMaxWidth(Double.MAX_VALUE);
        comboAsientos.setStyle(fieldStyle);
        comboAsientos.setDisable(true);

        comboAsientos.setCellFactory(lv -> new ListCell<Asiento>() {
            @Override
            protected void updateItem(Asiento item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText("Asiento: " + item.getIdAsiento());
                    setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-text-fill: white;");
                }
            }
        });
        comboAsientos.setButtonCell(new ListCell<Asiento>() {
            @Override
            protected void updateItem(Asiento item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText("Asiento: " + item.getIdAsiento());
                }
            }
        });

        // --- 3. SERVICIOS ADICIONALES (RF-009) PATRÓN DECORATOR ---
        Label lblAdicionales = new Label("3. Servicios Adicionales (Opcional):");
        lblAdicionales.setStyle(labelStyle);

        CheckBox chkVIP = new CheckBox("Pase VIP Exclusivo (+ $" + String.format("%,.0f", COSTO_VIP) + ")");
        chkVIP.setStyle("-fx-text-fill: white; -fx-cursor: hand;");

        CheckBox chkSeguro = new CheckBox("Seguro de Cancelación (+ $" + String.format("%,.0f", COSTO_SEGURO) + ")");
        chkSeguro.setStyle("-fx-text-fill: white; -fx-cursor: hand;");

        CheckBox chkParqueadero = new CheckBox("Parqueadero Prepagado (+ $" + String.format("%,.0f", COSTO_PARQUEADERO) + ")");
        chkParqueadero.setStyle("-fx-text-fill: white; -fx-cursor: hand;");

        VBox boxAdicionales = new VBox(8, chkVIP, chkSeguro, chkParqueadero);
        boxAdicionales.setPadding(new Insets(10));
        boxAdicionales.setStyle("-fx-background-color: rgba(255, 255, 255, 0.05); -fx-background-radius: 8;");

        // --- TOTAL DINÁMICO ---
        Label lblTotal = new Label("Total a Pagar: $0");
        lblTotal.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        lblTotal.setStyle("-fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-padding: 10 0 10 0;");

        // Lógica para actualizar el precio en tiempo real
        Runnable actualizarTotal = () -> {
            double total = 0;
            if (comboZonas.getValue() != null) {
                total += comboZonas.getValue().getPrecioBase();
            }
            if (chkVIP.isSelected()) total += COSTO_VIP;
            if (chkSeguro.isSelected()) total += COSTO_SEGURO;
            if (chkParqueadero.isSelected()) total += COSTO_PARQUEADERO;

            lblTotal.setText("Total a Pagar: $" + String.format("%,.0f", total));
        };

        // Listeners para los componentes interactivos
        comboZonas.setOnAction(e -> {
            Zona zonaSeleccionada = comboZonas.getValue();
            if (zonaSeleccionada != null) {
                comboAsientos.getItems().clear();
                boolean tieneAsientos = false;

                for (Asiento asiento : zonaSeleccionada.getConfiguracionAsientos()) {
                    if (asiento.getEstado() == EstadoAsiento.DISPONIBLE) {
                        comboAsientos.getItems().add(asiento);
                        tieneAsientos = true;
                    }
                }

                if (tieneAsientos) {
                    comboAsientos.setDisable(false);
                    lblAsiento.setText("2. Selecciona tu Asiento:");
                } else {
                    comboAsientos.setDisable(true);
                    lblAsiento.setText("2. Entrada General (Sin asientos numerados):");
                }
                actualizarTotal.run();
            }
        });

        chkVIP.setOnAction(e -> actualizarTotal.run());
        chkSeguro.setOnAction(e -> actualizarTotal.run());
        chkParqueadero.setOnAction(e -> actualizarTotal.run());

        // --- BOTONES DE ACCIÓN ---
        Button btnConfirmar = new Button("Confirmar y Pagar");
        btnConfirmar.setMaxWidth(Double.MAX_VALUE);
        btnConfirmar.setStyle("-fx-background-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10; -fx-cursor: hand;");

        Button btnCancelar = new Button("Cancelar Transacción");
        btnCancelar.setMaxWidth(Double.MAX_VALUE);
        btnCancelar.setStyle("-fx-background-color: transparent; -fx-text-fill: #E74C3C; -fx-border-color: #E74C3C; -fx-border-radius: 5; -fx-padding: 8; -fx-cursor: hand;");

        Label lblFeedback = new Label();
        lblFeedback.setStyle("-fx-text-fill: #E74C3C; -fx-font-weight: bold; -fx-font-size: 12px;");

        container.getChildren().addAll(
                title, lblEventoInfo, new Separator(),
                lblZona, comboZonas,
                lblAsiento, comboAsientos,
                lblAdicionales, boxAdicionales,
                lblTotal, btnConfirmar, btnCancelar, lblFeedback
        );
        rootLayout.setCenter(container);

        // --- ACCIÓN: PROCESAR COMPRA ---
        btnConfirmar.setOnAction(e -> {
            Zona zona = comboZonas.getValue();
            if (zona == null) {
                lblFeedback.setText("Por favor, selecciona una zona para continuar.");
                return;
            }

            if (!comboAsientos.isDisable() && comboAsientos.getValue() == null) {
                lblFeedback.setText("Esta zona requiere selección de un asiento numerado.");
                return;
            }

            try {
                Usuario usuarioActual = UserSession.obtenerInstancia().obtenerUsuarioActual();

                // Calculamos el precio final incluyendo los Decorators seleccionados
                double precioFinal = zona.getPrecioBase();
                if (chkVIP.isSelected()) precioFinal += COSTO_VIP;
                if (chkSeguro.isSelected()) precioFinal += COSTO_SEGURO;
                if (chkParqueadero.isSelected()) precioFinal += COSTO_PARQUEADERO;

                int totalCompras = GestorDatos.getInstance().getCompras().size();
                String idCompra = "C" + String.format("%03d", totalCompras + 1);
                String idPago = "P" + String.format("%03d", totalCompras + 1);

                PagoTarjetaStrategy estrategiaTarjeta = new PagoTarjetaStrategy("4111222233334444", "123", "12/28", "VISA");
                Pago nuevoPago = new Pago(idPago, precioFinal, new Date(), EstadoPago.PENDIENTE, estrategiaTarjeta);
                Compra nuevaCompra = new Compra(idCompra, usuarioActual, evento, new Date(), new CompraCreadaState(), nuevoPago);
                nuevaCompra.setTotal(precioFinal);

                if (comboAsientos.getValue() != null) {
                    Asiento asientoElegido = comboAsientos.getValue();
                    asientoElegido.reservarAsiento();
                }

                CompraFacade facade = new CompraFacade();
                boolean compraExitosa = facade.finalizarCompra(nuevaCompra);

                if (compraExitosa) {
                    GestorDatos.getInstance().agregarCompra(nuevaCompra);
                    GestorDatos.getInstance().guardarDatosTxt();

                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("¡Reserva Exitosa!");
                    alert.setHeaderText("¡Pago Aprobado y Ticket Generado!");

                    // Mostramos el resumen de los adicionales en la alerta
                    String resumen = "Tu entrada para '" + evento.getNombre() + "' ha sido adquirida.\n\nCódigo: " + idCompra;
                    if (chkVIP.isSelected() || chkSeguro.isSelected() || chkParqueadero.isSelected()) {
                        resumen += "\n\nAdicionales incluidos:\n";
                        if (chkVIP.isSelected()) resumen += "• Pase VIP Exclusivo\n";
                        if (chkSeguro.isSelected()) resumen += "• Seguro de Cancelación\n";
                        if (chkParqueadero.isSelected()) resumen += "• Parqueadero Prepagado\n";
                    }

                    alert.setContentText(resumen);
                    alert.showAndWait();

                    new MisTicketsView(stage).mostrar();
                } else {
                    lblFeedback.setText("Error: La pasarela de pago ha rechazado la transacción.");
                    if (comboAsientos.getValue() != null) {
                        comboAsientos.getValue().liberarAsiento();
                    }
                }

            } catch (Exception ex) {
                lblFeedback.setText("Ocurrió un problema inesperado al procesar tu pago.");
                ex.printStackTrace();
            }
        });

        btnCancelar.setOnAction(e -> new DashboardUsuarioView(stage).mostrar());

        Scene scene = new Scene(rootLayout, 1000, 750); // Aumenté el alto a 750 para que quepa todo bien
        stage.setScene(scene);
    }
}