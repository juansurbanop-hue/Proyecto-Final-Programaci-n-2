package com.proyecto.view;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.entrada.Entrada;
import com.proyecto.model.entrada.EstadoEntrada;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.pago.EstadoPago;
import com.proyecto.model.pago.Pago;
import com.proyecto.model.ubicacion.Asiento;
import com.proyecto.model.ubicacion.EstadoAsiento;
import com.proyecto.model.ubicacion.Zona;
import com.proyecto.patron.estructural.decorator.*;
import com.proyecto.patron.estructural.facade.CompraFacade;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.patron.creacional.singleton.UserSession;
import com.proyecto.patron.comportamental.state.compra.CompraCreadaState;
import com.proyecto.patron.comportamental.strategy.PagoTarjetaStrategy;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.Date;

public class ReservaView {

    private final Stage stage;
    private final Evento evento;

    private static final double COSTO_VIP               = 50000;
    private static final double COSTO_SEGURO             = 15000;
    private static final double COSTO_PARQUEADERO        = 20000;
    private static final double COSTO_MERCHANDISING      = 35000;
    private static final double COSTO_ACCESO_PREFERENCIAL = 25000;

    public ReservaView(Stage stage, Evento evento) {
        this.stage  = stage;
        this.evento = evento;
    }

    public void mostrar() {
        BorderPane rootLayout = new BorderPane();
        rootLayout.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        ScrollPane scroll = new ScrollPane();
        scroll.setStyle("-fx-background: " + LoginView.COLOR_FONDO_MAIN + "; -fx-background-color: transparent;");
        scroll.setFitToWidth(true);

        VBox container = new VBox(15);
        container.setAlignment(Pos.CENTER);
        container.setMaxWidth(520);
        container.setPadding(new Insets(30));
        container.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-background-radius: 12;");

        Label title = new Label("Proceso de Reserva");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_PRINCIPAL + ";");

        Label lblEventoInfo = new Label(
                " Evento: " + evento.getNombre()
                        + "\n Lugar: " + (evento.getRecintoAsociado() != null
                        ? evento.getRecintoAsociado().getNombre() : "Por definir")
                        + "\n Ciudad: " + (evento.getCiudad() != null ? evento.getCiudad() : "N/A")
                        + "\n Fecha: " + (evento.getFecha() != null
                        ? evento.getFecha().toString().substring(0, 10) : "N/A"));
        lblEventoInfo.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO
                + "; -fx-font-size: 13px; -fx-line-spacing: 4;");

        String fieldStyle = "-fx-background-color: " + LoginView.COLOR_FONDO_MAIN
                + "; -fx-text-fill: white; -fx-font-size: 13px; -fx-cursor: hand;";
        String labelStyle = "-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-font-weight: bold;";


        Label lblZona = new Label("1. Selecciona la Zona:");
        lblZona.setStyle(labelStyle);

        ComboBox<Zona> comboZonas = new ComboBox<>();
        comboZonas.setMaxWidth(Double.MAX_VALUE);
        comboZonas.setStyle(fieldStyle);
        if (evento.getRecintoAsociado() != null) {
            comboZonas.getItems().addAll(evento.getRecintoAsociado().getConjuntoZonas());
        }

        comboZonas.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(Zona item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null
                        : item.getNombre() + " - $" + String.format("%,.0f", item.getPrecioBase()));
                if (!empty) setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-text-fill: white;");
            }
        });
        comboZonas.setButtonCell(new ListCell<>() {
            @Override protected void updateItem(Zona item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "Selecciona zona..."
                        : item.getNombre() + " - $" + String.format("%,.0f", item.getPrecioBase()));
            }
        });


        Label lblAsiento = new Label("2. Selecciona tu Asiento:");
        lblAsiento.setStyle(labelStyle);

        ComboBox<Asiento> comboAsientos = new ComboBox<>();
        comboAsientos.setMaxWidth(Double.MAX_VALUE);
        comboAsientos.setStyle(fieldStyle);
        comboAsientos.setDisable(true);

        comboAsientos.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(Asiento item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : "Asiento: " + item.getIdAsiento());
                if (!empty) setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-text-fill: white;");
            }
        });
        comboAsientos.setButtonCell(new ListCell<>() {
            @Override protected void updateItem(Asiento item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "Selecciona asiento..." : "Asiento: " + item.getIdAsiento());
            }
        });


        Label lblAdicionales = new Label("3. Servicios Adicionales (Opcional):");
        lblAdicionales.setStyle(labelStyle);

        CheckBox chkVIP = new CheckBox(
                "Pase VIP Exclusivo (+ $" + String.format("%,.0f", COSTO_VIP) + ")");
        CheckBox chkSeguro = new CheckBox(
                "Seguro de Cancelación (+ $" + String.format("%,.0f", COSTO_SEGURO) + ")");
        CheckBox chkParqueadero = new CheckBox(
                "Parqueadero Prepagado (+ $" + String.format("%,.0f", COSTO_PARQUEADERO) + ")");
        CheckBox chkMerchandising = new CheckBox(
                "Pack Merchandising (+ $" + String.format("%,.0f", COSTO_MERCHANDISING) + ")");
        CheckBox chkAccesoPreferencial = new CheckBox(
                "Acceso Preferencial (+ $" + String.format("%,.0f", COSTO_ACCESO_PREFERENCIAL) + ")");

        String chkStyle = "-fx-text-fill: white; -fx-cursor: hand;";
        chkVIP.setStyle(chkStyle);
        chkSeguro.setStyle(chkStyle);
        chkParqueadero.setStyle(chkStyle);
        chkMerchandising.setStyle(chkStyle);
        chkAccesoPreferencial.setStyle(chkStyle);

        VBox boxAdicionales = new VBox(8,
                chkVIP, chkSeguro, chkParqueadero, chkMerchandising, chkAccesoPreferencial);
        boxAdicionales.setPadding(new Insets(10));
        boxAdicionales.setStyle("-fx-background-color: rgba(255,255,255,0.05); -fx-background-radius: 8;");


        Label lblTotal = new Label("Total a Pagar: $0");
        lblTotal.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        lblTotal.setStyle("-fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-padding: 10 0 10 0;");

        Runnable actualizarTotal = () -> {
            double total = comboZonas.getValue() != null ? comboZonas.getValue().getPrecioBase() : 0;
            if (chkVIP.isSelected())               total += COSTO_VIP;
            if (chkSeguro.isSelected())            total += COSTO_SEGURO;
            if (chkParqueadero.isSelected())       total += COSTO_PARQUEADERO;
            if (chkMerchandising.isSelected())     total += COSTO_MERCHANDISING;
            if (chkAccesoPreferencial.isSelected()) total += COSTO_ACCESO_PREFERENCIAL;
            lblTotal.setText("Total a Pagar: $" + String.format("%,.0f", total));
        };

        comboZonas.setOnAction(e -> {
            Zona zonaSeleccionada = comboZonas.getValue();
            comboAsientos.getItems().clear();
            if (zonaSeleccionada != null) {
                boolean tieneAsientos = false;
                for (Asiento a : zonaSeleccionada.getConfiguracionAsientos()) {
                    if (a.getEstado() == EstadoAsiento.DISPONIBLE) {
                        comboAsientos.getItems().add(a);
                        tieneAsientos = true;
                    }
                }
                comboAsientos.setDisable(!tieneAsientos);
                lblAsiento.setText(tieneAsientos
                        ? "2. Selecciona tu Asiento:"
                        : "2. Entrada General (Sin asientos numerados):");
            }
            actualizarTotal.run();
        });

        chkVIP.setOnAction(e               -> actualizarTotal.run());
        chkSeguro.setOnAction(e            -> actualizarTotal.run());
        chkParqueadero.setOnAction(e       -> actualizarTotal.run());
        chkMerchandising.setOnAction(e     -> actualizarTotal.run());
        chkAccesoPreferencial.setOnAction(e -> actualizarTotal.run());


        Button btnConfirmar = new Button("Confirmar y Pagar");
        btnConfirmar.setMaxWidth(Double.MAX_VALUE);
        btnConfirmar.setStyle("-fx-background-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA
                + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10; -fx-cursor: hand;");

        Button btnCancelar = new Button("Cancelar Transacción");
        btnCancelar.setMaxWidth(Double.MAX_VALUE);
        btnCancelar.setStyle("-fx-background-color: transparent; -fx-text-fill: #E74C3C;"
                + "-fx-border-color: #E74C3C; -fx-border-radius: 5; -fx-padding: 8; -fx-cursor: hand;");

        Label lblFeedback = new Label();
        lblFeedback.setStyle("-fx-text-fill: #E74C3C; -fx-font-weight: bold; -fx-font-size: 12px;");
        lblFeedback.setWrapText(true);

        // --- CONFIRMAR COMPRA ---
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
                var usuarioActual = UserSession.obtenerInstancia().obtenerUsuarioActual();

                double precioFinal = zona.getPrecioBase();
                if (chkVIP.isSelected())               precioFinal += COSTO_VIP;
                if (chkSeguro.isSelected())            precioFinal += COSTO_SEGURO;
                if (chkParqueadero.isSelected())       precioFinal += COSTO_PARQUEADERO;
                if (chkMerchandising.isSelected())     precioFinal += COSTO_MERCHANDISING;
                if (chkAccesoPreferencial.isSelected()) precioFinal += COSTO_ACCESO_PREFERENCIAL;

                int totalCompras = GestorDatos.getInstance().getCompras().size();
                String idCompra = "C" + String.format("%03d", totalCompras + 1);
                String idPago   = "P" + String.format("%03d", totalCompras + 1);
                String idEntrada = "E" + String.format("%03d", totalCompras + 1);

                PagoTarjetaStrategy estrategia = new PagoTarjetaStrategy("4111222233334444", "123", "12/28", "VISA");
                Pago nuevoPago = new Pago(idPago, precioFinal, new Date(), EstadoPago.PENDIENTE, estrategia);

                Compra nuevaCompra = new Compra(idCompra, usuarioActual, evento,
                        new Date(), new CompraCreadaState(), nuevoPago);
                nuevaCompra.setTotal(precioFinal);

                // Crear entrada
                Asiento asientoElegido = comboAsientos.getValue();
                Entrada entrada = new Entrada(idEntrada, zona, asientoElegido,
                        nuevaCompra, zona.getPrecioBase(), EstadoEntrada.ACTIVA);
                nuevaCompra.addItem(entrada);

                // Aplicar decorators según servicios elegidos (RF-009)
                IEntradaDecorator decorada = entrada;
                StringBuilder resumenAdicionales = new StringBuilder();

                if (chkVIP.isSelected()) {
                    decorada = new VIPDecorator(decorada, COSTO_VIP, zona.getNombre() + " VIP");
                    nuevaCompra.addAdicional(decorada);
                    resumenAdicionales.append("• Pase VIP Exclusivo\n");
                }
                if (chkSeguro.isSelected()) {
                    decorada = new SeguroDecorator(decorada, COSTO_SEGURO, "Cancelación total", "Seguros Colombia");
                    nuevaCompra.addAdicional(decorada);
                    resumenAdicionales.append("• Seguro de Cancelación\n");
                }
                if (chkParqueadero.isSelected()) {
                    decorada = new ParqueaderoDecorator(decorada, COSTO_PARQUEADERO, "N/A", "Carro");
                    nuevaCompra.addAdicional(decorada);
                    resumenAdicionales.append("• Parqueadero Prepagado\n");
                }
                if (chkMerchandising.isSelected()) {
                    decorada = new MerchandisingDecorator(decorada, COSTO_MERCHANDISING, "Pack oficial del evento", 1);
                    nuevaCompra.addAdicional(decorada);
                    resumenAdicionales.append("• Pack Merchandising\n");
                }
                if (chkAccesoPreferencial.isSelected()) {
                    decorada = new AccesoPreferencialDecorator(decorada, COSTO_ACCESO_PREFERENCIAL);
                    nuevaCompra.addAdicional(decorada);
                    resumenAdicionales.append("• Acceso Preferencial\n");
                }

                if (asientoElegido != null) {
                    asientoElegido.reservarAsiento();
                }

                CompraFacade facade = new CompraFacade();
                boolean exitosa = facade.finalizarCompra(nuevaCompra);

                if (exitosa) {
                    GestorDatos.getInstance().agregarCompra(nuevaCompra);
                    GestorDatos.getInstance().guardarDatosTxt();

                    String resumen = "Tu entrada para '" + evento.getNombre()
                            + "' ha sido adquirida.\nCódigo: " + idCompra;
                    if (resumenAdicionales.length() > 0) {
                        resumen += "\n\nAdicionales incluidos:\n" + resumenAdicionales;
                    }
                    resumen += "\n\nTotal pagado: $" + String.format("%,.0f", precioFinal);

                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("¡Reserva Exitosa!");
                    alert.setHeaderText("¡Pago Aprobado y Ticket Generado!");
                    alert.setContentText(resumen);
                    alert.showAndWait();

                    new MisTicketsView(stage).mostrar();
                } else {
                    lblFeedback.setText("Error: La pasarela de pago rechazó la transacción.");
                    if (asientoElegido != null) asientoElegido.liberarAsiento();
                }

            } catch (Exception ex) {
                lblFeedback.setText("Ocurrió un problema inesperado al procesar tu pago.");
                ex.printStackTrace();
            }
        });

        btnCancelar.setOnAction(e -> new DashboardUsuarioView(stage).mostrar());

        container.getChildren().addAll(
                title, lblEventoInfo, new Separator(),
                lblZona, comboZonas,
                lblAsiento, comboAsientos,
                lblAdicionales, boxAdicionales,
                lblTotal, btnConfirmar, btnCancelar, lblFeedback
        );

        StackPane centrado = new StackPane(container);
        centrado.setPadding(new Insets(20));
        centrado.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        scroll.setContent(centrado);
        rootLayout.setCenter(scroll);

        stage.setScene(new Scene(rootLayout, 1000, 750));
    }
}