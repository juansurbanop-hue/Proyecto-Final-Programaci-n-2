package com.proyecto.view;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.ubicacion.EstadoAsiento;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.patron.creacional.singleton.UserSession;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

public class ReportesView {

    private final Stage stage;
    private final boolean esAdmin;
    private static final SimpleDateFormat SDF = new SimpleDateFormat("dd/MM/yyyy HH:mm");
    private static final SimpleDateFormat SDF_FECHA = new SimpleDateFormat("dd/MM/yyyy");

    public ReportesView(Stage stage, boolean esAdmin) {
        this.stage   = stage;
        this.esAdmin = esAdmin;
    }

    public void mostrar() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        // SIDEBAR
        VBox sidebar = new VBox(25);
        sidebar.setPadding(new Insets(30, 20, 20, 20));
        sidebar.setStyle("-fx-background-color: " + DashboardAdminView.COLOR_BARRA_LATERAL + ";");
        sidebar.setPrefWidth(220);

        Label lblLogo = new Label("TicketMaster");
        lblLogo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: "
                + LoginView.COLOR_HIGHLIGHT_NARANJA + ";");

        Button btnVolver = new Button("← Volver");
        btnVolver.setMaxWidth(Double.MAX_VALUE);
        btnVolver.setStyle("-fx-background-color: transparent; -fx-text-fill: #A0A0A0; -fx-cursor: hand;");
        btnVolver.setOnAction(e -> {
            if (esAdmin) new DashboardAdminView(stage).mostrar();
            else         new MisTicketsView(stage).mostrar();
        });

        sidebar.getChildren().addAll(lblLogo, btnVolver);
        root.setLeft(sidebar);

        // PANEL CENTRAL
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblTitulo = new Label("Generador de Reportes");
        lblTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");


        Label lblTipoLabel = new Label("Tipo de reporte:");
        lblTipoLabel.setStyle("-fx-text-fill: #A0A0A0; -fx-font-weight: bold;");

        ComboBox<String> cmbTipo = new ComboBox<>();
        cmbTipo.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-text-fill: white;");
        cmbTipo.setPrefWidth(320);

        if (esAdmin) {
            cmbTipo.getItems().addAll(
                    "Ventas por periodo",
                    "Ocupación por zona",
                    "Ingresos por servicios adicionales",
                    "Tasa de cancelación",
                    "Top eventos"
            );
        } else {
            cmbTipo.getItems().add("Mis compras");
        }
        cmbTipo.getSelectionModel().selectFirst();

        // RANGO DE FECHAS
        HBox rangoFechas = new HBox(12);
        rangoFechas.setAlignment(Pos.CENTER_LEFT);

        Label lblDesde = new Label("Desde:");
        lblDesde.setStyle("-fx-text-fill: #A0A0A0;");
        DatePicker dpDesde = new DatePicker(LocalDate.now().minusMonths(1));

        Label lblHasta = new Label("Hasta:");
        lblHasta.setStyle("-fx-text-fill: #A0A0A0;");
        DatePicker dpHasta = new DatePicker(LocalDate.now());

        rangoFechas.getChildren().addAll(lblDesde, dpDesde, lblHasta, dpHasta);


        Label lblFormato = new Label("Formato de exportación:");
        lblFormato.setStyle("-fx-text-fill: #A0A0A0; -fx-font-weight: bold;");

        HBox formatoBox = new HBox(15);
        ToggleGroup tgFormato = new ToggleGroup();
        RadioButton rbCSV = new RadioButton("CSV");
        RadioButton rbPDF = new RadioButton("PDF");
        rbCSV.setToggleGroup(tgFormato); rbCSV.setSelected(true);
        rbPDF.setToggleGroup(tgFormato);
        rbCSV.setStyle("-fx-text-fill: white;");
        rbPDF.setStyle("-fx-text-fill: white;");
        formatoBox.getChildren().addAll(rbCSV, rbPDF);


        Label lblPreview = new Label("Vista previa:");
        lblPreview.setStyle("-fx-text-fill: #A0A0A0; -fx-font-weight: bold;");

        TextArea txtPreview = new TextArea();
        txtPreview.setEditable(false);
        txtPreview.setPrefHeight(280);
        txtPreview.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-text-fill: white; -fx-font-family: monospace; -fx-font-size: 12px;");


        HBox botones = new HBox(15);
        Button btnPrevisualizar = new Button(" Previsualizar");
        Button btnExportar      = new Button(" Exportar");

        btnPrevisualizar.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white;"
                + "-fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 16;");
        btnExportar.setStyle("-fx-background-color: #2ECC71; -fx-text-fill: white;"
                + "-fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 8 16;");

        Label lblMsg = new Label();
        lblMsg.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");
        lblMsg.setWrapText(true);

        botones.getChildren().addAll(btnPrevisualizar, btnExportar, lblMsg);


        btnPrevisualizar.setOnAction(e -> {
            String contenido = generarContenido(cmbTipo.getValue(),
                    dpDesde.getValue(), dpHasta.getValue());
            txtPreview.setText(contenido);
        });

        btnExportar.setOnAction(e -> {
            String tipo      = cmbTipo.getValue();
            String contenido = generarContenido(tipo, dpDesde.getValue(), dpHasta.getValue());
            String nombreArchivo = "Reporte_" + tipo.replace(" ", "_")
                    + "_" + new SimpleDateFormat("yyyyMMdd_HHmm").format(new Date());

            if (rbCSV.isSelected()) {
                exportarCSV(nombreArchivo + ".csv", contenido, lblMsg);
            } else {
                exportarPDF(nombreArchivo + ".pdf", tipo, contenido, lblMsg);
            }
        });

        panel.getChildren().addAll(
                lblTitulo,
                lblTipoLabel, cmbTipo,
                rangoFechas,
                lblFormato, formatoBox,
                lblPreview, txtPreview,
                botones
        );

        VBox.setVgrow(txtPreview, Priority.ALWAYS);
        root.setCenter(panel);
        stage.setScene(new Scene(root, 1050, 720));
    }

    // -------------------------------------------------------
    private String generarContenido(String tipo, LocalDate desde, LocalDate hasta) {
        List<Compra> compras = filtrarComprasPorFecha(desde, hasta);
        StringBuilder sb = new StringBuilder();

        switch (tipo) {
            case "Ventas por periodo" -> {
                sb.append("=== REPORTE: VENTAS POR PERIODO ===\n");
                sb.append("Periodo: ").append(desde).append(" al ").append(hasta).append("\n\n");
                sb.append(String.format("%-12s %-20s %-30s %-15s %-12s%n",
                        "Código", "Usuario", "Evento", "Fecha", "Total"));
                sb.append("-".repeat(92)).append("\n");
                double totalGeneral = 0;
                for (Compra c : compras) {
                    sb.append(String.format("%-12s %-20s %-30s %-15s $%-12.0f%n",
                            c.getIdCompra(),
                            c.getUsuario() != null ? c.getUsuario().getNombre() : "N/A",
                            c.getEvento()  != null ? c.getEvento().getNombre()  : "N/A",
                            c.getFecha()   != null ? SDF_FECHA.format(c.getFecha()) : "N/A",
                            c.getTotal()));
                    totalGeneral += c.getTotal();
                }
                sb.append("-".repeat(92)).append("\n");
                sb.append(String.format("TOTAL GENERAL: $%,.0f  |  Compras: %d%n", totalGeneral, compras.size()));
            }
            case "Ocupación por zona" -> {
                sb.append("=== REPORTE: OCUPACIÓN POR ZONA ===\n\n");
                sb.append(String.format("%-20s %-20s %-12s %-12s %-12s%n",
                        "Recinto", "Zona", "Total", "Ocupados", "% Ocup."));
                sb.append("-".repeat(78)).append("\n");
                GestorDatos.getInstance().getRecintos().forEach(r ->
                        r.getConjuntoZonas().forEach(z -> {
                            long total    = z.getConfiguracionAsientos().size();
                            long ocupados = z.getConfiguracionAsientos().stream()
                                    .filter(a -> a.getEstado() != EstadoAsiento.DISPONIBLE).count();
                            double pct    = total > 0 ? (ocupados * 100.0 / total) : 0;
                            sb.append(String.format("%-20s %-20s %-12d %-12d %.1f%%%n",
                                    r.getNombre(), z.getNombre(), total, ocupados, pct));
                        })
                );
            }
            case "Ingresos por servicios adicionales" -> {
                sb.append("=== REPORTE: INGRESOS POR SERVICIOS ADICIONALES ===\n\n");
                double totalAdicionales = compras.stream()
                        .flatMap(c -> c.getAdicionales().stream())
                        .mapToDouble(a -> a.getPrecio())
                        .sum();
                sb.append(String.format("%-40s %-15s%n", "Servicio", "Precio"));
                sb.append("-".repeat(57)).append("\n");
                compras.forEach(c -> c.getAdicionales().forEach(a ->
                        sb.append(String.format("%-40s $%-15.0f%n",
                                a.getDescripcion().length() > 38
                                        ? a.getDescripcion().substring(0, 38) : a.getDescripcion(),
                                a.getPrecio()))
                ));
                sb.append("-".repeat(57)).append("\n");
                sb.append(String.format("TOTAL ADICIONALES: $%,.0f%n", totalAdicionales));
            }
            case "Tasa de cancelación" -> {
                sb.append("=== REPORTE: TASA DE CANCELACIÓN ===\n\n");
                long total      = compras.size();
                long canceladas = compras.stream()
                        .filter(c -> c.getEstado() instanceof
                                com.proyecto.patron.comportamental.state.compra.CompraCanceladaState)
                        .count();
                double tasa = total > 0 ? (canceladas * 100.0 / total) : 0;
                sb.append("Total compras en periodo:    ").append(total).append("\n");
                sb.append("Compras canceladas:          ").append(canceladas).append("\n");
                sb.append(String.format("Tasa de cancelación:         %.2f%%%n", tasa));
                sb.append("\n--- Detalle de cancelaciones ---\n");
                compras.stream()
                        .filter(c -> c.getEstado() instanceof
                                com.proyecto.patron.comportamental.state.compra.CompraCanceladaState)
                        .forEach(c -> sb.append("  • ").append(c.getIdCompra())
                                .append(" | ").append(c.getUsuario() != null
                                        ? c.getUsuario().getNombre() : "N/A")
                                .append(" | $").append(String.format("%,.0f", c.getTotal()))
                                .append("\n"));
            }
            case "Top eventos" -> {
                sb.append("=== REPORTE: TOP EVENTOS ===\n\n");
                sb.append(String.format("%-5s %-30s %-12s %-15s%n",
                        "Pos.", "Evento", "Compras", "Ingresos"));
                sb.append("-".repeat(64)).append("\n");
                Map<String, Long> porEvento = compras.stream()
                        .filter(c -> c.getEvento() != null)
                        .collect(Collectors.groupingBy(
                                c -> c.getEvento().getNombre(), Collectors.counting()));
                Map<String, Double> ingresosPorEvento = compras.stream()
                        .filter(c -> c.getEvento() != null)
                        .collect(Collectors.groupingBy(
                                c -> c.getEvento().getNombre(),
                                Collectors.summingDouble(Compra::getTotal)));
                int[] pos = {1};
                porEvento.entrySet().stream()
                        .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                        .forEach(entry ->
                                sb.append(String.format("%-5d %-30s %-12d $%-15.0f%n",
                                        pos[0]++, entry.getKey(), entry.getValue(),
                                        ingresosPorEvento.getOrDefault(entry.getKey(), 0.0)))
                        );
            }
            case "Mis compras" -> {
                var usuario = UserSession.obtenerInstancia().obtenerUsuarioActual();
                sb.append("=== MIS COMPRAS ===\n");
                if (usuario != null) sb.append("Usuario: ").append(usuario.getNombre()).append("\n");
                sb.append("Periodo: ").append(desde).append(" al ").append(hasta).append("\n\n");
                sb.append(String.format("%-12s %-25s %-15s %-20s %-12s%n",
                        "Código", "Evento", "Fecha", "Estado", "Total"));
                sb.append("-".repeat(86)).append("\n");
                double totalUsuario = 0;
                for (Compra c : compras) {
                    if (usuario == null || !c.getUsuario().getIdUsuario().equals(usuario.getIdUsuario())) continue;
                    sb.append(String.format("%-12s %-25s %-15s %-20s $%-12.0f%n",
                            c.getIdCompra(),
                            c.getEvento() != null ? c.getEvento().getNombre() : "N/A",
                            c.getFecha()  != null ? SDF_FECHA.format(c.getFecha()) : "N/A",
                            c.getEstado() != null ? c.getEstado().getDescripcion() : "N/A",
                            c.getTotal()));
                    totalUsuario += c.getTotal();
                }
                sb.append("-".repeat(86)).append("\n");
                sb.append(String.format("TOTAL: $%,.0f%n", totalUsuario));
            }
        }
        return sb.toString();
    }

    private List<Compra> filtrarComprasPorFecha(LocalDate desde, LocalDate hasta) {
        return GestorDatos.getInstance().getCompras().stream()
                .filter(c -> {
                    if (c.getFecha() == null) return true;
                    LocalDate fechaCompra = c.getFecha().toInstant()
                            .atZone(ZoneId.systemDefault()).toLocalDate();
                    boolean despuesDesde = desde == null || !fechaCompra.isBefore(desde);
                    boolean antesHasta   = hasta == null || !fechaCompra.isAfter(hasta);
                    return despuesDesde && antesHasta;
                })
                .collect(Collectors.toList());
    }

    private void exportarCSV(String nombreArchivo, String contenido, Label lblMsg) {
        try (FileWriter writer = new FileWriter(nombreArchivo)) {
            writer.write(contenido);
            lblMsg.setStyle("-fx-text-fill: #2ECC71; -fx-font-weight: bold;");
            lblMsg.setText("✔ CSV exportado: " + nombreArchivo);
        } catch (IOException ex) {
            lblMsg.setStyle("-fx-text-fill: #E74C3C; -fx-font-weight: bold;");
            lblMsg.setText("Error al exportar CSV: " + ex.getMessage());
        }
    }

    private void exportarPDF(String nombreArchivo, String titulo, String contenido, Label lblMsg) {
        try (PDDocument doc = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            doc.addPage(page);

            try (PDPageContentStream cs = new PDPageContentStream(doc, page)) {
                float margin  = 50;
                float yStart  = page.getMediaBox().getHeight() - margin;
                float leading = 14f;
                float y       = yStart;


                cs.beginText();
                cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 16);
                cs.newLineAtOffset(margin, y);
                cs.showText("Reporte: " + titulo);
                cs.endText();
                y -= 20;


                cs.beginText();
                cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 10);
                cs.newLineAtOffset(margin, y);
                cs.showText("Generado: " + SDF.format(new Date()));
                cs.endText();
                y -= 25;


                cs.moveTo(margin, y);
                cs.lineTo(page.getMediaBox().getWidth() - margin, y);
                cs.stroke();
                y -= 15;


                cs.setFont(new PDType1Font(Standard14Fonts.FontName.COURIER), 9);
                for (String linea : contenido.split("\n")) {
                    if (y < margin + leading) {
                        cs.endText();

                        PDPage nuevaPagina = new PDPage(PDRectangle.A4);
                        doc.addPage(nuevaPagina);

                        break;
                    }
                    cs.beginText();
                    cs.newLineAtOffset(margin, y);

                    String lineaLimpia = linea.replaceAll("[^\\x00-\\x7E]", "?");
                    cs.showText(lineaLimpia);
                    cs.endText();
                    y -= leading;
                }
            }

            doc.save(nombreArchivo);
            lblMsg.setStyle("-fx-text-fill: #2ECC71; -fx-font-weight: bold;");
            lblMsg.setText("✔ PDF exportado: " + nombreArchivo);

        } catch (IOException ex) {
            lblMsg.setStyle("-fx-text-fill: #E74C3C; -fx-font-weight: bold;");
            lblMsg.setText("Error al exportar PDF: " + ex.getMessage());
        }
    }
}