package com.proyecto.view;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.ubicacion.EstadoAsiento;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

public class MetricasAdminView {

    private final Stage stage;

    public MetricasAdminView(Stage stage) {
        this.stage = stage;
    }

    public void mostrar() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        // SIDEBAR
        VBox sidebar = new VBox(25);
        sidebar.setPadding(new Insets(30, 20, 20, 20));
        sidebar.setStyle("-fx-background-color: " + DashboardAdminView.COLOR_BARRA_LATERAL + ";");
        sidebar.setPrefWidth(220);

        Label lblLogo = new Label("TicketMaster Admin");
        lblLogo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #E74C3C;");

        Button btnVolver = new Button("← Panel Principal");
        btnVolver.setMaxWidth(Double.MAX_VALUE);
        btnVolver.setStyle("-fx-background-color: transparent; -fx-text-fill: #A0A0A0; -fx-cursor: hand;");
        btnVolver.setOnAction(e -> new DashboardAdminView(stage).mostrar());

        sidebar.getChildren().addAll(lblLogo, btnVolver);
        root.setLeft(sidebar);

        // CONTENIDO
        ScrollPane scroll = new ScrollPane();
        scroll.setStyle("-fx-background: " + LoginView.COLOR_FONDO_MAIN + "; -fx-background-color: transparent;");
        scroll.setFitToWidth(true);

        VBox contenido = new VBox(25);
        contenido.setPadding(new Insets(30));
        contenido.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        Label lblTitulo = new Label("Panel de Métricas");
        lblTitulo.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: white;");

        // Tarjetas KPI
        HBox kpis = construirKPIs();

        // Gráfico de barras: Ingresos por evento
        BarChart<String, Number> barChart = construirBarChart();

        // Gráfico de pie: Ocupación por zona
        PieChart pieChart = construirPieChart();

        // Gráfico de líneas: Compras por día
        LineChart<String, Number> lineChart = construirLineChart();

        // Gráficos en grilla
        HBox graficaFila1 = new HBox(20, barChart, pieChart);
        HBox.setHgrow(barChart, Priority.ALWAYS);
        HBox.setHgrow(pieChart, Priority.ALWAYS);

        contenido.getChildren().addAll(lblTitulo, kpis, graficaFila1, lineChart);
        scroll.setContent(contenido);
        root.setCenter(scroll);

        stage.setScene(new Scene(root, 1100, 720));
    }

    // -------------------------------------------------------
    private HBox construirKPIs() {
        List<Compra> compras  = GestorDatos.getInstance().getCompras();
        List<Evento> eventos  = GestorDatos.getInstance().getEventos();

        double totalIngresos  = compras.stream().mapToDouble(Compra::getTotal).sum();
        long   totalCompras   = compras.size();
        long   canceladas     = compras.stream().filter(c -> c.getEstado() instanceof
                com.proyecto.patron.comportamental.state.compra.CompraCanceladaState).count();
        double tasaCancelacion = totalCompras > 0 ? (canceladas * 100.0 / totalCompras) : 0;

        // Top evento
        String topEvento = compras.stream()
                .filter(c -> c.getEvento() != null)
                .collect(Collectors.groupingBy(c -> c.getEvento().getNombre(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Sin datos");

        HBox kpis = new HBox(16);
        kpis.getChildren().addAll(
                crearKPI("Ingresos Totales", "$" + String.format("%,.0f", totalIngresos), "#2ECC71"),
                crearKPI("Total Compras", String.valueOf(totalCompras), "#3498DB"),
                crearKPI("Cancelaciones", String.valueOf(canceladas), "#E74C3C"),
                crearKPI("Tasa Cancelación", String.format("%.1f%%", tasaCancelacion), "#F39C12"),
                crearKPI("Top Evento", topEvento, "#9B59B6")
        );
        return kpis;
    }

    private VBox crearKPI(String titulo, String valor, String color) {
        VBox card = new VBox(6);
        card.setPadding(new Insets(15));
        card.setPrefWidth(180);
        card.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA
                + "; -fx-background-radius: 10;"
                + "-fx-border-color: " + color + "; -fx-border-width: 0 0 0 4; -fx-border-radius: 10;");

        Label lTitulo = new Label(titulo);
        lTitulo.setStyle("-fx-text-fill: #A0A0A0; -fx-font-size: 12px;");

        Label lValor = new Label(valor);
        lValor.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");
        lValor.setWrapText(true);

        card.getChildren().addAll(lTitulo, lValor);
        return card;
    }

    // -------------------------------------------------------
    private BarChart<String, Number> construirBarChart() {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Evento");
        xAxis.setTickLabelFill(javafx.scene.paint.Color.WHITE);

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Ingresos ($)");
        yAxis.setTickLabelFill(javafx.scene.paint.Color.WHITE);

        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
        chart.setTitle("Ingresos por Evento");
        chart.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-text-fill: white;");
        chart.setPrefHeight(300);
        chart.setLegendVisible(false);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Ingresos");

        Map<String, Double> ingresosPorEvento = GestorDatos.getInstance().getCompras().stream()
                .filter(c -> c.getEvento() != null)
                .collect(Collectors.groupingBy(
                        c -> c.getEvento().getNombre(),
                        Collectors.summingDouble(Compra::getTotal)
                ));

        ingresosPorEvento.forEach((evento, total) ->
                series.getData().add(new XYChart.Data<>(evento, total))
        );

        if (ingresosPorEvento.isEmpty()) {
            series.getData().add(new XYChart.Data<>("Sin datos", 0));
        }

        chart.getData().add(series);
        return chart;
    }

    // -------------------------------------------------------
    private PieChart construirPieChart() {
        PieChart chart = new PieChart();
        chart.setTitle("Ocupación por Zona");
        chart.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + ";");
        chart.setPrefHeight(300);

        GestorDatos.getInstance().getRecintos().forEach(r ->
                r.getConjuntoZonas().forEach(z -> {
                    long vendidos = z.getConfiguracionAsientos().stream()
                            .filter(a -> a.getEstado() == EstadoAsiento.VENDIDO
                                    || a.getEstado() == EstadoAsiento.RESERVADO)
                            .count();
                    long total = z.getConfiguracionAsientos().size();
                    if (total > 0) {
                        chart.getData().add(new PieChart.Data(
                                z.getNombre() + " (" + vendidos + "/" + total + ")", vendidos > 0 ? vendidos : 0.01
                        ));
                    }
                })
        );

        if (chart.getData().isEmpty()) {
            chart.getData().add(new PieChart.Data("Sin datos", 1));
        }

        return chart;
    }

    // -------------------------------------------------------
    private LineChart<String, Number> construirLineChart() {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Fecha");
        xAxis.setTickLabelFill(javafx.scene.paint.Color.WHITE);

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Compras");
        yAxis.setTickLabelFill(javafx.scene.paint.Color.WHITE);

        LineChart<String, Number> chart = new LineChart<>(xAxis, yAxis);
        chart.setTitle("Compras por Día");
        chart.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + ";");
        chart.setPrefHeight(280);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Compras");

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM");
        Map<String, Long> comprasPorDia = GestorDatos.getInstance().getCompras().stream()
                .filter(c -> c.getFecha() != null)
                .collect(Collectors.groupingBy(
                        c -> sdf.format(c.getFecha()),
                        TreeMap::new,
                        Collectors.counting()
                ));

        comprasPorDia.forEach((fecha, count) ->
                series.getData().add(new XYChart.Data<>(fecha, count))
        );

        if (comprasPorDia.isEmpty()) {
            series.getData().add(new XYChart.Data<>("Hoy", 0));
        }

        chart.getData().add(series);
        return chart;
    }
}
