package com.proyecto.view;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.entrada.Entrada;
import com.proyecto.patron.estructural.decorator.IEntradaDecorator;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.text.SimpleDateFormat;

public class CompraDetalleView {

    private final Stage stage;
    private final Compra compra;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public CompraDetalleView(Stage stage, Compra compra) {
        this.stage  = stage;
        this.compra = compra;
    }

    public void mostrar() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        ScrollPane scroll = new ScrollPane();
        scroll.setStyle("-fx-background: " + LoginView.COLOR_FONDO_MAIN + "; -fx-background-color: transparent;");
        scroll.setFitToWidth(true);

        VBox contenido = new VBox(20);
        contenido.setPadding(new Insets(40));
        contenido.setMaxWidth(700);
        contenido.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Button btnVolver = new Button("← Volver a mis tickets");
        btnVolver.setStyle("-fx-background-color: transparent; -fx-text-fill: "
                + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-cursor: hand;");
        btnVolver.setOnAction(e -> new MisTicketsView(stage).mostrar());


        VBox cardHeader = new VBox(10);
        cardHeader.setPadding(new Insets(25));
        cardHeader.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-background-radius: 12;");
        cardHeader.setAlignment(Pos.CENTER);

        Label lblTitulo = new Label("🎟 Comprobante de Compra");
        lblTitulo.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label lblCodigo = new Label("Código: " + compra.getIdCompra());
        lblCodigo.setStyle("-fx-font-size: 18px; -fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA
                + "; -fx-font-weight: bold;");

        String estadoDesc = compra.getEstado() != null ? compra.getEstado().getDescripcion() : "Pendiente";
        Label lblEstado = new Label("Estado: " + estadoDesc);
        lblEstado.setStyle("-fx-font-size: 14px; -fx-text-fill: #2ECC71; -fx-font-weight: bold;");

        cardHeader.getChildren().addAll(lblTitulo, lblCodigo, lblEstado);


        VBox cardEvento = crearCard("Información del Evento");

        String nombreEvento  = compra.getEvento() != null ? compra.getEvento().getNombre() : "N/A";
        String categoriaEvento = compra.getEvento() != null ? compra.getEvento().getCategoria() : "N/A";
        String ciudadEvento  = compra.getEvento() != null ? compra.getEvento().getCiudad() : "N/A";
        String fechaEvento   = compra.getEvento() != null && compra.getEvento().getFecha() != null
                ? compra.getEvento().getFecha().toString().substring(0, 10) : "N/A";
        String recintoEvento = compra.getEvento() != null && compra.getEvento().getRecintoAsociado() != null
                ? compra.getEvento().getRecintoAsociado().getNombre() : "N/A";
        String horaEvento    = compra.getEvento() != null ? compra.getEvento().getHora() : "N/A";

        cardEvento.getChildren().addAll(
                fila(" Evento:",    nombreEvento),
                fila(" Categoría:", categoriaEvento),
                fila(" Ciudad:",    ciudadEvento),
                fila(" Recinto:",   recintoEvento),
                fila(" Fecha:",     fechaEvento),
                fila(" Hora:",      horaEvento)
        );


        VBox cardCompra = crearCard("Datos de la Compra");

        String usuario   = compra.getUsuario() != null ? compra.getUsuario().getNombre() : "N/A";
        String correo    = compra.getUsuario() != null ? compra.getUsuario().getCorreo()  : "N/A";
        String fechaComp = compra.getFecha() != null ? DATE_FORMAT.format(compra.getFecha()) : "N/A";

        cardCompra.getChildren().addAll(
                fila(" Usuario:",        usuario),
                fila(" Correo:",         correo),
                fila(" Fecha compra:",   fechaComp),
                fila(" Total pagado:",   "$" + String.format("%,.0f", compra.getTotal()))
        );


        VBox cardEntradas = crearCard("Entradas Adquiridas");
        if (compra.getItems().isEmpty()) {
            Label sinEnt = new Label("Sin entradas registradas.");
            sinEnt.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + ";");
            cardEntradas.getChildren().add(sinEnt);
        } else {
            for (Entrada entrada : compra.getItems()) {
                HBox filaEnt = new HBox(15);
                filaEnt.setPadding(new Insets(8, 12, 8, 12));
                filaEnt.setStyle("-fx-background-color: rgba(255,255,255,0.05); -fx-background-radius: 6;");

                Label lblIdEnt = new Label(" " + entrada.getIdEntrada());
                lblIdEnt.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");

                String zonaNom = entrada.getZona() != null ? entrada.getZona().getNombre() : "N/A";
                Label lblZona = new Label("Zona: " + zonaNom);
                lblZona.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + ";");

                String asientoStr = entrada.getAsiento() != null ? entrada.getAsiento().getIdAsiento() : "General";
                Label lblAsiento = new Label("Asiento: " + asientoStr);
                lblAsiento.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + ";");

                Label lblPrecio = new Label("$" + String.format("%,.0f", entrada.getPrecio()));
                lblPrecio.setStyle("-fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-font-weight: bold;");

                Label lblEstadoEnt = new Label(entrada.getEstado() != null ? entrada.getEstado().name() : "ACTIVA");
                lblEstadoEnt.setStyle("-fx-text-fill: #2ECC71; -fx-font-size: 11px; -fx-font-weight: bold;");

                Region r = new Region(); HBox.setHgrow(r, Priority.ALWAYS);
                filaEnt.getChildren().addAll(lblIdEnt, lblZona, lblAsiento, r, lblPrecio, lblEstadoEnt);
                cardEntradas.getChildren().add(filaEnt);
            }
        }


        VBox cardAdicionales = crearCard("Servicios Adicionales");
        if (compra.getAdicionales().isEmpty()) {
            Label sinAd = new Label("Sin servicios adicionales.");
            sinAd.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + ";");
            cardAdicionales.getChildren().add(sinAd);
        } else {
            for (IEntradaDecorator ad : compra.getAdicionales()) {
                HBox filaAd = new HBox(15);
                filaAd.setPadding(new Insets(6, 12, 6, 12));
                filaAd.setStyle("-fx-background-color: rgba(255,255,255,0.05); -fx-background-radius: 6;");

                Label lblDesc = new Label("✔ " + ad.getDescripcion());
                lblDesc.setStyle("-fx-text-fill: white;");
                Region r = new Region(); HBox.setHgrow(r, Priority.ALWAYS);
                Label lblPrAd = new Label("$" + String.format("%,.0f", ad.getPrecio()));
                lblPrAd.setStyle("-fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-font-weight: bold;");

                filaAd.getChildren().addAll(lblDesc, r, lblPrAd);
                cardAdicionales.getChildren().add(filaAd);
            }
        }


        HBox totalBox = new HBox();
        totalBox.setPadding(new Insets(15, 20, 15, 20));
        totalBox.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-background-radius: 10;");
        Label lblTotalLabel = new Label("TOTAL PAGADO");
        lblTotalLabel.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO
                + "; -fx-font-size: 14px; -fx-font-weight: bold;");
        Region r = new Region(); HBox.setHgrow(r, Priority.ALWAYS);
        Label lblTotalVal = new Label("$" + String.format("%,.0f", compra.getTotal()));
        lblTotalVal.setStyle("-fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA
                + "; -fx-font-size: 22px; -fx-font-weight: bold;");
        totalBox.getChildren().addAll(lblTotalLabel, r, lblTotalVal);


        Button btnCerrar = new Button("Volver");
        btnCerrar.setMaxWidth(Double.MAX_VALUE);
        btnCerrar.setStyle("-fx-background-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA
                + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10; -fx-cursor: hand; -fx-background-radius: 8;");
        btnCerrar.setOnAction(e -> new MisTicketsView(stage).mostrar());

        contenido.getChildren().addAll(
                btnVolver, cardHeader, cardEvento, cardCompra,
                cardEntradas, cardAdicionales, totalBox, btnCerrar
        );

        scroll.setContent(contenido);
        root.setCenter(scroll);
        stage.setScene(new Scene(root, 1050, 700));
    }

    private VBox crearCard(String titulo) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-background-radius: 10;");
        Label lbl = new Label(titulo);
        lbl.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");
        card.getChildren().add(lbl);
        return card;
    }

    private HBox fila(String etiqueta, String valor) {
        HBox h = new HBox(10);
        Label lEt = new Label(etiqueta);
        lEt.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-font-size: 13px;");
        lEt.setPrefWidth(150);
        Label lVal = new Label(valor);
        lVal.setStyle("-fx-text-fill: white; -fx-font-size: 13px;");
        lVal.setWrapText(true);
        h.getChildren().addAll(lEt, lVal);
        return h;
    }
}