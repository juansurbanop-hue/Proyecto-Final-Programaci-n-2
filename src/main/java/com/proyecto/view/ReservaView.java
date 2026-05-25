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
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.Date;
import java.util.List;

public class ReservaView {

    private Stage stage;
    private Evento evento;

    private static final double COSTO_VIP = 50000;
    private static final double COSTO_SEGURO = 15000;
    private static final double COSTO_PARQUEADERO = 20000;

    // Colores de zonas
    private static final String COLOR_VIP      = "#F39C12";
    private static final String COLOR_PALCO    = "#8E44AD";
    private static final String COLOR_GENERAL  = "#27AE60";
    private static final String COLOR_OCUPADO  = "#E74C3C";
    private static final String COLOR_SELECTED = "#3498DB";
    private static final String COLOR_BTN_BASE = "#2C3E50";

    // Estado de selección
    private Zona zonaSeleccionada = null;
    private Asiento asientoSeleccionado = null;

    // Referencias a componentes que se actualizan
    private Label lblResumen;
    private Label lblTotal;
    private Button btnConfirmar;
    private VBox panelDetalleZona;

    public ReservaView(Stage stage, Evento evento) {
        this.stage = stage;
        this.evento = evento;
    }

    public void mostrar() {
        // Layout principal: mapa a la izquierda, panel de compra a la derecha
        BorderPane rootLayout = new BorderPane();
        rootLayout.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        // ── ENCABEZADO ──────────────────────────────────────────────
        VBox header = new VBox(4);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(20, 30, 15, 30));
        header.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-border-color: rgba(255,255,255,0.08); -fx-border-width: 0 0 1 0;");

        Label title = new Label("🎟  Selección de Entradas");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_PRINCIPAL + ";");

        Label lblEvento = new Label("🎉 " + evento.getNombre() + "  ·  🏟 " + evento.getRecintoAsociado().getNombre());
        lblEvento.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-font-size: 13px;");

        header.getChildren().addAll(title, lblEvento);
        rootLayout.setTop(header);

        // ── COLUMNA IZQUIERDA: MAPA DE ZONAS ────────────────────────
        ScrollPane scrollMapa = construirMapaZonas();
        scrollMapa.setPrefWidth(620);

        // ── COLUMNA DERECHA: PANEL DE COMPRA ────────────────────────
        VBox panelCompra = construirPanelCompra();
        panelCompra.setPrefWidth(360);

        HBox cuerpo = new HBox(0, scrollMapa, panelCompra);
        HBox.setHgrow(scrollMapa, Priority.ALWAYS);
        rootLayout.setCenter(cuerpo);

        Scene scene = new Scene(rootLayout, 1000, 750);
        stage.setScene(scene);
    }

    // ═══════════════════════════════════════════════════════════════
    //  MAPA DE ZONAS
    // ═══════════════════════════════════════════════════════════════
    private ScrollPane construirMapaZonas() {
        VBox contenedor = new VBox(20);
        contenedor.setPadding(new Insets(25));
        contenedor.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblTitulo = new Label("Selecciona una zona:");
        lblTitulo.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        lblTitulo.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_PRINCIPAL + ";");

        contenedor.getChildren().add(lblTitulo);

        List<Zona> zonas = evento.getRecintoAsociado().getConjuntoZonas();
        for (Zona zona : zonas) {
            VBox tarjetaZona = construirTarjetaZona(zona);
            contenedor.getChildren().add(tarjetaZona);
        }

        // Leyenda
        HBox leyenda = new HBox(20);
        leyenda.setAlignment(Pos.CENTER_LEFT);
        leyenda.setPadding(new Insets(10, 0, 0, 0));
        leyenda.getChildren().addAll(
            itemLeyenda(COLOR_SELECTED, "Disponible"),
            itemLeyenda(COLOR_OCUPADO,  "Ocupado"),
            itemLeyenda(COLOR_SELECTED, "Seleccionado")
        );
        contenedor.getChildren().add(leyenda);

        // Panel detalle zona (asientos)
        panelDetalleZona = new VBox(10);
        panelDetalleZona.setPadding(new Insets(10, 0, 0, 0));
        contenedor.getChildren().add(panelDetalleZona);

        ScrollPane scroll = new ScrollPane(contenedor);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: " + LoginView.COLOR_FONDO_MAIN + "; -fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");
        return scroll;
    }

    private VBox construirTarjetaZona(Zona zona) {
        String colorZona = colorDeZona(zona.getNombre());

        VBox tarjeta = new VBox(10);
        tarjeta.setPadding(new Insets(14));
        tarjeta.setCursor(javafx.scene.Cursor.HAND);
        tarjeta.setStyle(estiloTarjetaZona(colorZona, false));

        // Encabezado de zona
        HBox cabecera = new HBox();
        cabecera.setAlignment(Pos.CENTER_LEFT);
        cabecera.setSpacing(10);

        Label lblNombre = new Label(zona.getNombre());
        lblNombre.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        lblNombre.setStyle("-fx-text-fill: white;");

        long disponibles = zona.getConfiguracionAsientos().stream()
                .filter(a -> a.getEstado() == EstadoAsiento.DISPONIBLE).count();
        int total = zona.getConfiguracionAsientos().size();

        Label lblPrecio = new Label("$" + String.format("%,.0f", zona.getPrecioBase()));
        lblPrecio.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        lblPrecio.setStyle("-fx-text-fill: " + colorZona + "; -fx-background-color: rgba(0,0,0,0.35); -fx-background-radius: 4; -fx-padding: 2 8 2 8;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        String infoAsientos = total == 0 ? "Entrada General" : disponibles + " / " + total + " disponibles";
        Label lblInfo = new Label(infoAsientos);
        lblInfo.setStyle("-fx-text-fill: rgba(255,255,255,0.75); -fx-font-size: 12px;");

        cabecera.getChildren().addAll(lblNombre, spacer, lblInfo, lblPrecio);

        // Mini-mapa de asientos (previsualización compacta)
        FlowPane miniMapa = construirMiniMapaAsientos(zona, colorZona);

        tarjeta.getChildren().addAll(cabecera, miniMapa);

        // Click en la tarjeta → desplegar mapa completo de asientos
        tarjeta.setOnMouseClicked(e -> seleccionarZona(zona, tarjeta, colorZona));

        return tarjeta;
    }

    private FlowPane construirMiniMapaAsientos(Zona zona, String colorZona) {
        FlowPane mapa = new FlowPane(5, 5);
        mapa.setPrefWrapLength(540);

        if (zona.getConfiguracionAsientos().isEmpty()) {
            Label lbl = new Label("⚡ Zona de entrada libre — no requiere asiento numerado");
            lbl.setStyle("-fx-text-fill: rgba(255,255,255,0.6); -fx-font-size: 11px; -fx-font-style: italic;");
            mapa.getChildren().add(lbl);
        } else {
            for (Asiento a : zona.getConfiguracionAsientos()) {
                Label btn = new Label(String.format("%02d", a.getNumero()));
                btn.setMinSize(28, 22);
                btn.setAlignment(Pos.CENTER);
                btn.setStyle(estiloAsientoMini(a, colorZona));
            }
            // Solo mostrar los primeros 40 en el mini-mapa
            int mostrar = Math.min(zona.getConfiguracionAsientos().size(), 40);
            for (int i = 0; i < mostrar; i++) {
                Asiento a = zona.getConfiguracionAsientos().get(i);
                Label btn = new Label(String.format("%02d", a.getNumero()));
                btn.setMinSize(28, 22);
                btn.setAlignment(Pos.CENTER);
                btn.setStyle(estiloAsientoMini(a, colorZona));
                mapa.getChildren().add(btn);
            }
            if (zona.getConfiguracionAsientos().size() > 40) {
                Label mas = new Label("+" + (zona.getConfiguracionAsientos().size() - 40) + " más");
                mas.setStyle("-fx-text-fill: rgba(255,255,255,0.5); -fx-font-size: 11px;");
                mapa.getChildren().add(mas);
            }
        }
        return mapa;
    }

    // ── Panel de asientos interactivo (se muestra al seleccionar zona) ──
    private void seleccionarZona(Zona zona, VBox tarjetaClickeada, String colorZona) {
        // Limpiar selección anterior de asiento
        asientoSeleccionado = null;
        zonaSeleccionada = zona;

        // Actualizar resumen
        actualizarResumen();

        // Construir panel de asientos detallado
        panelDetalleZona.getChildren().clear();

        if (zona.getConfiguracionAsientos().isEmpty()) {
            // Entrada general
            Label lbl = new Label("✅ Has seleccionado la zona " + zona.getNombre() + " (entrada general).");
            lbl.setStyle("-fx-text-fill: #2ECC71; -fx-font-size: 13px; -fx-font-weight: bold;");
            panelDetalleZona.getChildren().add(lbl);
            btnConfirmar.setDisable(false);
            return;
        }

        Label lblSel = new Label("Selecciona tu asiento en " + zona.getNombre() + ":");
        lblSel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        lblSel.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_PRINCIPAL + ";");

        // Escenario / escena (decorativo)
        Label escenario = new Label("▬▬▬▬  ESCENARIO / CAMPO  ▬▬▬▬");
        escenario.setMaxWidth(Double.MAX_VALUE);
        escenario.setAlignment(Pos.CENTER);
        escenario.setStyle("-fx-background-color: rgba(255,255,255,0.08); -fx-text-fill: rgba(255,255,255,0.4); -fx-font-size: 11px; -fx-padding: 6; -fx-background-radius: 4;");

        // Grid de asientos
        FlowPane grid = new FlowPane(8, 8);
        grid.setPrefWrapLength(560);
        grid.setPadding(new Insets(10));

        Button[] botonesAsientos = new Button[zona.getConfiguracionAsientos().size()];
        int idx = 0;
        for (Asiento asiento : zona.getConfiguracionAsientos()) {
            Button btnAsiento = new Button(String.format("%02d", asiento.getNumero()));
            btnAsiento.setMinSize(42, 36);
            btnAsiento.setMaxSize(42, 36);
            btnAsiento.setFont(Font.font("Arial", FontWeight.BOLD, 11));

            boolean ocupado = asiento.getEstado() != EstadoAsiento.DISPONIBLE;
            btnAsiento.setStyle(estiloAsientoBtn(ocupado, false, colorZona));
            btnAsiento.setDisable(ocupado);
            btnAsiento.setCursor(ocupado ? javafx.scene.Cursor.DEFAULT : javafx.scene.Cursor.HAND);

            // Tooltip
            Tooltip tip = new Tooltip(
                zona.getNombre() + " · Asiento " + asiento.getIdAsiento() +
                (ocupado ? "\n🚫 No disponible" : "\n✅ Disponible")
            );
            btnAsiento.setTooltip(tip);

            final int fIdx = idx;
            btnAsiento.setOnAction(e -> {
                // Desmarcar todos
                for (Button b : botonesAsientos) {
                    if (b != null) {
                        Asiento a = zona.getConfiguracionAsientos().get(indexOfButton(botonesAsientos, b));
                        boolean ocu = a.getEstado() != EstadoAsiento.DISPONIBLE;
                        b.setStyle(estiloAsientoBtn(ocu, false, colorZona));
                    }
                }
                // Marcar seleccionado
                btnAsiento.setStyle(estiloAsientoBtn(false, true, colorZona));
                asientoSeleccionado = asiento;
                actualizarResumen();
                btnConfirmar.setDisable(false);
            });

            botonesAsientos[idx] = btnAsiento;
            grid.getChildren().add(btnAsiento);
            idx++;
        }

        panelDetalleZona.getChildren().addAll(lblSel, escenario, grid);
        btnConfirmar.setDisable(true); // requiere asiento
    }

    private int indexOfButton(Button[] arr, Button b) {
        for (int i = 0; i < arr.length; i++) if (arr[i] == b) return i;
        return 0;
    }

    // ═══════════════════════════════════════════════════════════════
    //  PANEL DERECHO: COMPRA
    // ═══════════════════════════════════════════════════════════════
    private VBox construirPanelCompra() {
        VBox panel = new VBox(14);
        panel.setPadding(new Insets(25, 20, 25, 20));
        panel.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-border-color: rgba(255,255,255,0.08); -fx-border-width: 0 0 0 1;");

        Label titulo = new Label("Tu Compra");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        titulo.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_PRINCIPAL + ";");

        // Resumen de selección
        lblResumen = new Label("⚠ Selecciona una zona y asiento");
        lblResumen.setWrapText(true);
        lblResumen.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-font-size: 13px;");

        Separator sep1 = new Separator();
        sep1.setStyle("-fx-background-color: rgba(255,255,255,0.1);");

        // Servicios adicionales
        Label lblAdicionales = new Label("Servicios adicionales:");
        lblAdicionales.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-font-weight: bold; -fx-font-size: 13px;");

        String chkStyle = "-fx-text-fill: white; -fx-cursor: hand; -fx-font-size: 12px;";
        CheckBox chkVIP = new CheckBox("Pase VIP  (+$" + String.format("%,.0f", COSTO_VIP) + ")");
        chkVIP.setStyle(chkStyle);
        CheckBox chkSeguro = new CheckBox("Seguro cancelación  (+$" + String.format("%,.0f", COSTO_SEGURO) + ")");
        chkSeguro.setStyle(chkStyle);
        CheckBox chkParqueadero = new CheckBox("Parqueadero prepagado  (+$" + String.format("%,.0f", COSTO_PARQUEADERO) + ")");
        chkParqueadero.setStyle(chkStyle);

        VBox boxAdicionales = new VBox(8, chkVIP, chkSeguro, chkParqueadero);
        boxAdicionales.setPadding(new Insets(8));
        boxAdicionales.setStyle("-fx-background-color: rgba(255,255,255,0.04); -fx-background-radius: 6;");

        Separator sep2 = new Separator();
        sep2.setStyle("-fx-background-color: rgba(255,255,255,0.1);");

        // Total
        lblTotal = new Label("Total: —");
        lblTotal.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        lblTotal.setStyle("-fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA + ";");

        // Botones
        btnConfirmar = new Button("✔ Confirmar y Pagar");
        btnConfirmar.setMaxWidth(Double.MAX_VALUE);
        btnConfirmar.setDisable(true);
        btnConfirmar.setStyle("-fx-background-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 12; -fx-cursor: hand; -fx-background-radius: 6; -fx-font-size: 14px;");

        Button btnCancelar = new Button("✖ Cancelar");
        btnCancelar.setMaxWidth(Double.MAX_VALUE);
        btnCancelar.setStyle("-fx-background-color: transparent; -fx-text-fill: #E74C3C; -fx-border-color: #E74C3C; -fx-border-radius: 5; -fx-padding: 8; -fx-cursor: hand;");

        Label lblFeedback = new Label();
        lblFeedback.setWrapText(true);
        lblFeedback.setStyle("-fx-text-fill: #E74C3C; -fx-font-size: 12px;");

        // Listeners adicionales → actualizar total
        Runnable refTotal = () -> actualizarTotalConAdicionales(chkVIP, chkSeguro, chkParqueadero);
        chkVIP.setOnAction(e -> refTotal.run());
        chkSeguro.setOnAction(e -> refTotal.run());
        chkParqueadero.setOnAction(e -> refTotal.run());

        // Confirmar compra
        btnConfirmar.setOnAction(e -> procesarCompra(chkVIP, chkSeguro, chkParqueadero, lblFeedback));
        btnCancelar.setOnAction(e -> new DashboardUsuarioView(stage).mostrar());

        panel.getChildren().addAll(
            titulo, lblResumen, sep1,
            lblAdicionales, boxAdicionales, sep2,
            lblTotal, btnConfirmar, btnCancelar, lblFeedback
        );
        return panel;
    }

    // ═══════════════════════════════════════════════════════════════
    //  LÓGICA DE NEGOCIO
    // ═══════════════════════════════════════════════════════════════
    private void actualizarResumen() {
        if (zonaSeleccionada == null) {
            lblResumen.setText("⚠ Selecciona una zona y asiento");
            lblTotal.setText("Total: —");
            return;
        }
        String txt = "🗺 Zona: " + zonaSeleccionada.getNombre();
        if (asientoSeleccionado != null) {
            txt += "\n💺 Asiento: " + asientoSeleccionado.getIdAsiento();
        } else if (!zonaSeleccionada.getConfiguracionAsientos().isEmpty()) {
            txt += "\n💺 Asiento: (por seleccionar)";
        } else {
            txt += "\n⚡ Entrada general";
        }
        lblResumen.setText(txt);
        lblTotal.setText("Total: $" + String.format("%,.0f", zonaSeleccionada.getPrecioBase()));
    }

    private void actualizarTotalConAdicionales(CheckBox chkVIP, CheckBox chkSeguro, CheckBox chkParqueadero) {
        if (zonaSeleccionada == null) return;
        double total = zonaSeleccionada.getPrecioBase();
        if (chkVIP.isSelected()) total += COSTO_VIP;
        if (chkSeguro.isSelected()) total += COSTO_SEGURO;
        if (chkParqueadero.isSelected()) total += COSTO_PARQUEADERO;
        lblTotal.setText("Total: $" + String.format("%,.0f", total));
    }

    private void procesarCompra(CheckBox chkVIP, CheckBox chkSeguro, CheckBox chkParqueadero, Label lblFeedback) {
        if (zonaSeleccionada == null) {
            lblFeedback.setText("Por favor, selecciona una zona.");
            return;
        }
        if (!zonaSeleccionada.getConfiguracionAsientos().isEmpty() && asientoSeleccionado == null) {
            lblFeedback.setText("Esta zona requiere seleccionar un asiento numerado.");
            return;
        }
        try {
            Usuario usuarioActual = UserSession.obtenerInstancia().obtenerUsuarioActual();

            double precioFinal = zonaSeleccionada.getPrecioBase();
            if (chkVIP.isSelected()) precioFinal += COSTO_VIP;
            if (chkSeguro.isSelected()) precioFinal += COSTO_SEGURO;
            if (chkParqueadero.isSelected()) precioFinal += COSTO_PARQUEADERO;

            int totalCompras = GestorDatos.getInstance().getCompras().size();
            String idCompra = "C" + String.format("%03d", totalCompras + 1);
            String idPago   = "P" + String.format("%03d", totalCompras + 1);

            PagoTarjetaStrategy estrategia = new PagoTarjetaStrategy("4111222233334444", "123", "12/28", "VISA");
            Pago nuevoPago   = new Pago(idPago, precioFinal, new Date(), EstadoPago.PENDIENTE, estrategia);
            Compra nuevaCompra = new Compra(idCompra, usuarioActual, evento, new Date(), new CompraCreadaState(), nuevoPago);
            nuevaCompra.setTotal(precioFinal);

            if (asientoSeleccionado != null) {
                asientoSeleccionado.reservarAsiento();
            }

            CompraFacade facade = new CompraFacade();
            boolean exito = facade.finalizarCompra(nuevaCompra);

            if (exito) {
                GestorDatos.getInstance().agregarCompra(nuevaCompra);
                GestorDatos.getInstance().guardarDatosTxt();

                String resumen = "Entrada para '" + evento.getNombre() + "' adquirida.\n" +
                    "Zona: " + zonaSeleccionada.getNombre() +
                    (asientoSeleccionado != null ? "\nAsiento: " + asientoSeleccionado.getIdAsiento() : "") +
                    "\nCódigo: " + idCompra;

                if (chkVIP.isSelected() || chkSeguro.isSelected() || chkParqueadero.isSelected()) {
                    resumen += "\n\nAdicionales:\n";
                    if (chkVIP.isSelected())          resumen += "• Pase VIP\n";
                    if (chkSeguro.isSelected())       resumen += "• Seguro de Cancelación\n";
                    if (chkParqueadero.isSelected())  resumen += "• Parqueadero\n";
                }

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("¡Reserva Exitosa!");
                alert.setHeaderText("¡Pago Aprobado!");
                alert.setContentText(resumen);
                alert.showAndWait();
                new MisTicketsView(stage).mostrar();
            } else {
                lblFeedback.setText("La pasarela de pago rechazó la transacción.");
                if (asientoSeleccionado != null) asientoSeleccionado.liberarAsiento();
            }
        } catch (Exception ex) {
            lblFeedback.setText("Ocurrió un error inesperado.");
            ex.printStackTrace();
        }
    }

    // ═══════════════════════════════════════════════════════════════
    //  UTILIDADES DE ESTILO
    // ═══════════════════════════════════════════════════════════════
    private String colorDeZona(String nombre) {
        String n = nombre.toUpperCase();
        if (n.contains("VIP"))    return COLOR_VIP;
        if (n.contains("PALCO")) return COLOR_PALCO;
        return COLOR_GENERAL;
    }

    private String estiloTarjetaZona(String colorZona, boolean seleccionada) {
        return "-fx-background-color: " + LoginView.COLOR_TARJETA + "; " +
               "-fx-background-radius: 10; " +
               "-fx-border-color: " + colorZona + "; " +
               "-fx-border-width: 1.5; " +
               "-fx-border-radius: 10; " +
               "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.4), 8, 0, 0, 2);";
    }

    private String estiloAsientoMini(Asiento a, String colorZona) {
        boolean ocupado = a.getEstado() != EstadoAsiento.DISPONIBLE;
        String bg = ocupado ? COLOR_OCUPADO : colorZona;
        return "-fx-background-color: " + bg + "; -fx-text-fill: white; " +
               "-fx-background-radius: 3; -fx-font-size: 10px; -fx-font-weight: bold; -fx-padding: 2 4 2 4;";
    }

    private String estiloAsientoBtn(boolean ocupado, boolean seleccionado, String colorZona) {
        String bg;
        if (seleccionado)    bg = COLOR_SELECTED;
        else if (ocupado)    bg = COLOR_OCUPADO;
        else                 bg = colorZona;
        return "-fx-background-color: " + bg + "; -fx-text-fill: white; " +
               "-fx-background-radius: 5; -fx-font-weight: bold; " +
               "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 4, 0, 0, 1);";
    }

    private HBox itemLeyenda(String color, String texto) {
        javafx.scene.shape.Rectangle rect = new javafx.scene.shape.Rectangle(14, 14);
        rect.setFill(javafx.scene.paint.Color.web(color));
        rect.setArcWidth(4);
        rect.setArcHeight(4);
        Label lbl = new Label(texto);
        lbl.setStyle("-fx-text-fill: rgba(255,255,255,0.6); -fx-font-size: 11px;");
        HBox box = new HBox(6, rect, lbl);
        box.setAlignment(Pos.CENTER_LEFT);
        return box;
    }
}
