package com.proyecto.view;

import com.proyecto.model.evento.Evento;
import com.proyecto.model.evento.EventoConcierto;
import com.proyecto.model.evento.EventoConferencia;
import com.proyecto.model.evento.EventoTeatro;
import com.proyecto.model.ubicacion.Asiento;
import com.proyecto.model.ubicacion.EstadoAsiento;
import com.proyecto.model.ubicacion.Zona;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class DetalleEventoView {

    private final Stage stage;
    private final Evento evento;

    public DetalleEventoView(Stage stage, Evento evento) {
        this.stage  = stage;
        this.evento = evento;
    }

    public void mostrar() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        ScrollPane scroll = new ScrollPane();
        scroll.setStyle("-fx-background: " + LoginView.COLOR_FONDO_MAIN + "; -fx-background-color: transparent;");
        scroll.setFitToWidth(true);

        VBox contenido = new VBox(20);
        contenido.setPadding(new Insets(40));
        contenido.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");


        Button btnVolver = new Button("← Volver al catálogo");
        btnVolver.setStyle("-fx-background-color: transparent; -fx-text-fill: "
                + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-cursor: hand; -fx-font-size: 13px;");
        btnVolver.setOnAction(e -> new DashboardUsuarioView(stage).mostrar());


        StackPane banner = new StackPane();
        Rectangle bannerRect = new Rectangle(900, 200, Color.web("#37474F"));
        bannerRect.setArcWidth(12); bannerRect.setArcHeight(12);

        VBox bannerTexto = new VBox(8);
        bannerTexto.setAlignment(Pos.CENTER);
        Label lblCat = new Label(evento.getCategoria() != null ? evento.getCategoria().toUpperCase() : "EVENTO");
        lblCat.setStyle("-fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA
                + "; -fx-font-weight: bold; -fx-font-size: 13px;");
        Label lblNombreBanner = new Label(evento.getNombre());
        lblNombreBanner.setStyle("-fx-text-fill: white; -fx-font-size: 26px; -fx-font-weight: bold;");
        bannerTexto.getChildren().addAll(lblCat, lblNombreBanner);
        banner.getChildren().addAll(bannerRect, bannerTexto);


        VBox cardInfo = crearCard();
        Label lblInfoTitulo = new Label("Información General");
        lblInfoTitulo.setStyle("-fx-text-fill: white; -fx-font-size: 17px; -fx-font-weight: bold;");

        GridPane grid = new GridPane();
        grid.setHgap(20); grid.setVgap(10);

        int fila = 0;
        agregarFila(grid, fila++, " Fecha:",   evento.getFecha() != null ? evento.getFecha().toString().substring(0, 10) : "Por definir");
        agregarFila(grid, fila++, " Hora:",    evento.getHora() != null ? evento.getHora() : "Por definir");
        agregarFila(grid, fila++, " Ciudad:",  evento.getCiudad() != null ? evento.getCiudad() : "Por definir");
        agregarFila(grid, fila++, " Recinto:", evento.getRecintoAsociado() != null ? evento.getRecintoAsociado().getNombre() : "Por definir");
        agregarFila(grid, fila++, " Estado:",  evento.getEstado() != null ? evento.getEstado().getDescripcion() : "Sin estado");
        agregarFila(grid, fila++, " Políticas:", evento.getPoliticas() != null ? evento.getPoliticas() : "Sin políticas definidas");


        if (evento instanceof EventoConcierto c) {
            agregarFila(grid, fila++, " Género:",   c.getGeneroMusica() != null ? c.getGeneroMusica() : "N/A");
            agregarFila(grid, fila++, " Artistas:",  String.join(", ", c.getArtistas()));
            agregarFila(grid, fila++, " Duración:",  c.getDuracionMin() + " minutos");
        } else if (evento instanceof EventoConferencia cf) {
            agregarFila(grid, fila++, " Temática:",  cf.getTematica() != null ? cf.getTematica() : "N/A");
            agregarFila(grid, fila++, " Ponentes:",  String.join(", ", cf.getPonentes()));
            agregarFila(grid, fila++, " Modalidad:", cf.getModalidad() != null ? cf.getModalidad() : "N/A");
        } else if (evento instanceof EventoTeatro t) {
            agregarFila(grid, fila++, " Obra:",      t.getObra() != null ? t.getObra() : "N/A");
            agregarFila(grid, fila++, " Director:",  t.getDirector() != null ? t.getDirector() : "N/A");
            agregarFila(grid, fila++, " Duración:",  t.getDuracion() + " minutos");
        }

        cardInfo.getChildren().addAll(lblInfoTitulo, grid);


        VBox cardDesc = crearCard();
        Label lblDescTitulo = new Label("Descripción");
        lblDescTitulo.setStyle("-fx-text-fill: white; -fx-font-size: 17px; -fx-font-weight: bold;");
        Label lblDesc = new Label(evento.getDescripcion() != null ? evento.getDescripcion() : "Sin descripción.");
        lblDesc.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-font-size: 14px;");
        lblDesc.setWrapText(true);
        cardDesc.getChildren().addAll(lblDescTitulo, lblDesc);


        VBox cardZonas = crearCard();
        Label lblZonasTitulo = new Label("Zonas, Precios y Disponibilidad");
        lblZonasTitulo.setStyle("-fx-text-fill: white; -fx-font-size: 17px; -fx-font-weight: bold;");
        cardZonas.getChildren().add(lblZonasTitulo);

        if (evento.getRecintoAsociado() != null) {
            for (Zona zona : evento.getRecintoAsociado().getConjuntoZonas()) {
                long disponibles = zona.getConfiguracionAsientos().stream()
                        .filter(a -> a.getEstado() == EstadoAsiento.DISPONIBLE).count();
                long total       = zona.getConfiguracionAsientos().size();

                HBox filaZona = new HBox(20);
                filaZona.setAlignment(Pos.CENTER_LEFT);
                filaZona.setPadding(new Insets(8, 12, 8, 12));
                filaZona.setStyle("-fx-background-color: rgba(255,255,255,0.05); -fx-background-radius: 8;");

                Label lblZNom    = new Label(zona.getNombre());
                lblZNom.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");
                lblZNom.setPrefWidth(120);

                Label lblZPrecio = new Label("$" + String.format("%,.0f", zona.getPrecioBase()));
                lblZPrecio.setStyle("-fx-text-fill: " + LoginView.COLOR_HIGHLIGHT_NARANJA + "; -fx-font-size: 14px;");
                lblZPrecio.setPrefWidth(110);

                String disponStr = total > 0
                        ? disponibles + " / " + total + " disponibles"
                        : "Entrada general";
                Label lblZDisp = new Label(disponStr);
                String colorDisp = disponibles > 0 ? "#2ECC71" : "#E74C3C";
                lblZDisp.setStyle("-fx-text-fill: " + colorDisp + "; -fx-font-size: 13px;");

                Region r = new Region(); HBox.setHgrow(r, Priority.ALWAYS);

                Button btnReservarZona = new Button("Reservar");
                btnReservarZona.setStyle("-fx-background-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA
                        + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 5 12;");
                btnReservarZona.setOnAction(ev -> new ReservaView(stage, evento).mostrar());

                filaZona.getChildren().addAll(lblZNom, lblZPrecio, lblZDisp, r, btnReservarZona);
                cardZonas.getChildren().add(filaZona);
            }
        } else {
            cardZonas.getChildren().add(new Label("Sin recinto asignado.") {{
                setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + ";");
            }});
        }


        Button btnReservar = new Button("🎟 Comprar Entrada");
        btnReservar.setStyle("-fx-background-color: " + LoginView.COLOR_HIGHLIGHT_NARANJA
                + "; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;"
                + "-fx-padding: 12 30; -fx-cursor: hand; -fx-background-radius: 8;");
        btnReservar.setOnAction(e -> new ReservaView(stage, evento).mostrar());

        HBox btnBox = new HBox(btnReservar);
        btnBox.setAlignment(Pos.CENTER);
        btnBox.setPadding(new Insets(10, 0, 20, 0));

        contenido.getChildren().addAll(btnVolver, banner, cardInfo, cardDesc, cardZonas, btnBox);
        scroll.setContent(contenido);
        root.setCenter(scroll);

        stage.setScene(new Scene(root, 1050, 700));
    }

    private VBox crearCard() {
        VBox card = new VBox(12);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-background-radius: 10;");
        return card;
    }

    private void agregarFila(GridPane grid, int fila, String etiqueta, String valor) {
        Label lbl = new Label(etiqueta);
        lbl.setStyle("-fx-text-fill: " + LoginView.COLOR_TEXTO_SECUNDARIO + "; -fx-font-size: 13px;");
        Label val = new Label(valor);
        val.setStyle("-fx-text-fill: white; -fx-font-size: 13px;");
        val.setWrapText(true);
        grid.add(lbl, 0, fila);
        grid.add(val, 1, fila);
    }
}