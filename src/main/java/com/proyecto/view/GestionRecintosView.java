package com.proyecto.view;

import com.proyecto.model.ubicacion.*;

import com.proyecto.patron.creacional.singleton.GestorDatos;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class GestionRecintosView {

    private final Stage stage;
    private TableView<Recinto> tablaRecintos;
    private TableView<Zona> tablaZonas;
    private TableView<Asiento> tablaAsientos;
    private Recinto recintoSeleccionado;
    private Zona zonaSeleccionada;

    public GestionRecintosView(Stage stage) {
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

        // CONTENIDO PRINCIPAL — 3 columnas
        HBox contenido = new HBox(20);
        contenido.setPadding(new Insets(30));
        contenido.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + ";");

        VBox panelRecintos = construirPanelRecintos();
        VBox panelZonas    = construirPanelZonas();
        VBox panelAsientos = construirPanelAsientos();

        HBox.setHgrow(panelRecintos, Priority.ALWAYS);
        HBox.setHgrow(panelZonas,    Priority.ALWAYS);
        HBox.setHgrow(panelAsientos, Priority.ALWAYS);

        contenido.getChildren().addAll(panelRecintos, panelZonas, panelAsientos);
        root.setCenter(contenido);

        stage.setScene(new Scene(root, 1200, 700));
    }

    // =========================================================
    // PANEL RECINTOS
    // =========================================================
    private VBox construirPanelRecintos() {
        VBox panel = new VBox(10);
        panel.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-background-radius: 10;");
        panel.setPadding(new Insets(15));

        Label titulo = new Label("Recintos");
        titulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: white;");

        tablaRecintos = new TableView<>();
        tablaRecintos.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + "; -fx-control-inner-background: " + LoginView.COLOR_FONDO_MAIN + ";");
        tablaRecintos.setPrefHeight(300);

        TableColumn<Recinto, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getIdRecinto()));
        colId.setPrefWidth(60);

        TableColumn<Recinto, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombre()));
        colNombre.setPrefWidth(120);

        TableColumn<Recinto, String> colCiudad = new TableColumn<>("Ciudad");
        colCiudad.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCiudad()));
        colCiudad.setPrefWidth(90);

        tablaRecintos.getColumns().addAll(colId, colNombre, colCiudad);
        tablaRecintos.getItems().addAll(GestorDatos.getInstance().getRecintos());

        tablaRecintos.setRowFactory(tv -> {
            TableRow<Recinto> row = new TableRow<>();
            row.setStyle("-fx-text-background-color: white;");
            return row;
        });

        tablaRecintos.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            recintoSeleccionado = sel;
            if (sel != null) refrescarZonas(sel);
        });

        // Formulario agregar recinto
        TextField txtNombre   = new TextField(); txtNombre.setPromptText("Nombre recinto");
        TextField txtDireccion = new TextField(); txtDireccion.setPromptText("Dirección");
        TextField txtCiudad   = new TextField(); txtCiudad.setPromptText("Ciudad");

        String fieldStyle = "-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + "; -fx-text-fill: white; -fx-prompt-text-fill: #888;";
        txtNombre.setStyle(fieldStyle); txtDireccion.setStyle(fieldStyle); txtCiudad.setStyle(fieldStyle);

        Button btnAgregar = new Button("+ Agregar Recinto");
        btnAgregar.setMaxWidth(Double.MAX_VALUE);
        btnAgregar.setStyle("-fx-background-color: #2ECC71; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");

        Button btnEliminar = new Button("Eliminar seleccionado");
        btnEliminar.setMaxWidth(Double.MAX_VALUE);
        btnEliminar.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white; -fx-cursor: hand;");

        Label lblMsg = new Label();
        lblMsg.setStyle("-fx-text-fill: #2ECC71; -fx-font-size: 11px;");
        lblMsg.setWrapText(true);

        btnAgregar.setOnAction(e -> {
            String nom = txtNombre.getText().trim();
            String dir = txtDireccion.getText().trim();
            String ciu = txtCiudad.getText().trim();
            if (nom.isEmpty() || ciu.isEmpty()) { lblMsg.setStyle("-fx-text-fill: #E74C3C;"); lblMsg.setText("Nombre y ciudad son obligatorios."); return; }
            String id = "R" + String.format("%03d", GestorDatos.getInstance().getRecintos().size() + 1);
            Recinto r = new Recinto(id, nom, dir, ciu, new java.util.ArrayList<>());
            GestorDatos.getInstance().agregarRecinto(r);
            tablaRecintos.getItems().add(r);
            txtNombre.clear(); txtDireccion.clear(); txtCiudad.clear();
            lblMsg.setStyle("-fx-text-fill: #2ECC71;");
            lblMsg.setText("Recinto '" + nom + "' creado.");
        });

        btnEliminar.setOnAction(e -> {
            Recinto sel = tablaRecintos.getSelectionModel().getSelectedItem();
            if (sel == null) { lblMsg.setStyle("-fx-text-fill: #E74C3C;"); lblMsg.setText("Selecciona un recinto."); return; }
            GestorDatos.getInstance().getRecintos().remove(sel);
            tablaRecintos.getItems().remove(sel);
            tablaZonas.getItems().clear();
            tablaAsientos.getItems().clear();
            lblMsg.setStyle("-fx-text-fill: #2ECC71;");
            lblMsg.setText("Recinto eliminado.");
        });

        VBox.setVgrow(tablaRecintos, Priority.ALWAYS);
        panel.getChildren().addAll(titulo, tablaRecintos, txtNombre, txtDireccion, txtCiudad, btnAgregar, btnEliminar, lblMsg);
        return panel;
    }

    // =========================================================
    // PANEL ZONAS
    // =========================================================
    private VBox construirPanelZonas() {
        VBox panel = new VBox(10);
        panel.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-background-radius: 10;");
        panel.setPadding(new Insets(15));

        Label titulo = new Label("Zonas del recinto");
        titulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: white;");

        tablaZonas = new TableView<>();
        tablaZonas.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + "; -fx-control-inner-background: " + LoginView.COLOR_FONDO_MAIN + ";");
        tablaZonas.setPrefHeight(300);

        TableColumn<Zona, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getIdZona()));
        colId.setPrefWidth(70);

        TableColumn<Zona, String> colNom = new TableColumn<>("Nombre");
        colNom.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombre()));
        colNom.setPrefWidth(90);

        TableColumn<Zona, String> colCap = new TableColumn<>("Cap.");
        colCap.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getCapacidad())));
        colCap.setPrefWidth(50);

        TableColumn<Zona, String> colPrecio = new TableColumn<>("Precio");
        colPrecio.setCellValueFactory(d -> new SimpleStringProperty("$" + String.format("%,.0f", d.getValue().getPrecioBase())));
        colPrecio.setPrefWidth(80);

        tablaZonas.getColumns().addAll(colId, colNom, colCap, colPrecio);

        tablaZonas.setRowFactory(tv -> {
            TableRow<Zona> row = new TableRow<>();
            row.setStyle("-fx-text-background-color: white;");
            return row;
        });

        tablaZonas.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            zonaSeleccionada = sel;
            if (sel != null) refrescarAsientos(sel);
        });

        String fieldStyle = "-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + "; -fx-text-fill: white; -fx-prompt-text-fill: #888;";
        TextField txtNombreZona  = new TextField(); txtNombreZona.setPromptText("Nombre zona (ej. VIP)"); txtNombreZona.setStyle(fieldStyle);
        TextField txtCapacidad   = new TextField(); txtCapacidad.setPromptText("Capacidad"); txtCapacidad.setStyle(fieldStyle);
        TextField txtPrecio      = new TextField(); txtPrecio.setPromptText("Precio base"); txtPrecio.setStyle(fieldStyle);

        Button btnAgregarZona = new Button("+ Agregar Zona");
        btnAgregarZona.setMaxWidth(Double.MAX_VALUE);
        btnAgregarZona.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");

        Button btnEliminarZona = new Button("Eliminar zona");
        btnEliminarZona.setMaxWidth(Double.MAX_VALUE);
        btnEliminarZona.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white; -fx-cursor: hand;");

        Label lblMsg = new Label();
        lblMsg.setStyle("-fx-font-size: 11px;"); lblMsg.setWrapText(true);

        btnAgregarZona.setOnAction(e -> {
            if (recintoSeleccionado == null) { lblMsg.setStyle("-fx-text-fill: #E74C3C;"); lblMsg.setText("Selecciona un recinto primero."); return; }
            String nom = txtNombreZona.getText().trim();
            String capStr = txtCapacidad.getText().trim();
            String precStr = txtPrecio.getText().trim();
            if (nom.isEmpty() || capStr.isEmpty() || precStr.isEmpty()) { lblMsg.setStyle("-fx-text-fill: #E74C3C;"); lblMsg.setText("Todos los campos son obligatorios."); return; }
            try {
                int cap = Integer.parseInt(capStr);
                double precio = Double.parseDouble(precStr);
                String id = recintoSeleccionado.getIdRecinto() + "-Z" + (recintoSeleccionado.getConjuntoZonas().size() + 1);
                Zona z = new Zona(id, nom, cap, precio, new java.util.ArrayList<>(), new Tarifa());
                recintoSeleccionado.agregarZona(z);
                tablaZonas.getItems().add(z);
                txtNombreZona.clear(); txtCapacidad.clear(); txtPrecio.clear();
                lblMsg.setStyle("-fx-text-fill: #2ECC71;"); lblMsg.setText("Zona '" + nom + "' agregada.");
            } catch (NumberFormatException ex) { lblMsg.setStyle("-fx-text-fill: #E74C3C;"); lblMsg.setText("Capacidad y precio deben ser números."); }
        });

        btnEliminarZona.setOnAction(e -> {
            Zona sel = tablaZonas.getSelectionModel().getSelectedItem();
            if (sel == null || recintoSeleccionado == null) { lblMsg.setStyle("-fx-text-fill: #E74C3C;"); lblMsg.setText("Selecciona una zona."); return; }
            recintoSeleccionado.eliminarZona(sel.getIdZona());
            tablaZonas.getItems().remove(sel);
            tablaAsientos.getItems().clear();
            lblMsg.setStyle("-fx-text-fill: #2ECC71;"); lblMsg.setText("Zona eliminada.");
        });

        VBox.setVgrow(tablaZonas, Priority.ALWAYS);
        panel.getChildren().addAll(titulo, tablaZonas, txtNombreZona, txtCapacidad, txtPrecio, btnAgregarZona, btnEliminarZona, lblMsg);
        return panel;
    }

    // =========================================================
    // PANEL ASIENTOS
    // =========================================================
    private VBox construirPanelAsientos() {
        VBox panel = new VBox(10);
        panel.setStyle("-fx-background-color: " + LoginView.COLOR_TARJETA + "; -fx-background-radius: 10;");
        panel.setPadding(new Insets(15));

        Label titulo = new Label("Asientos de la zona");
        titulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: white;");

        tablaAsientos = new TableView<>();
        tablaAsientos.setStyle("-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + "; -fx-control-inner-background: " + LoginView.COLOR_FONDO_MAIN + ";");
        tablaAsientos.setPrefHeight(300);

        TableColumn<Asiento, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getIdAsiento()));
        colId.setPrefWidth(90);

        TableColumn<Asiento, String> colFila = new TableColumn<>("Fila");
        colFila.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getFila()));
        colFila.setPrefWidth(50);

        TableColumn<Asiento, String> colNum = new TableColumn<>("Num.");
        colNum.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getNumero())));
        colNum.setPrefWidth(50);

        TableColumn<Asiento, String> colEst = new TableColumn<>("Estado");
        colEst.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEstado().name()));
        colEst.setPrefWidth(90);

        tablaAsientos.getColumns().addAll(colId, colFila, colNum, colEst);

        tablaAsientos.setRowFactory(tv -> {
            TableRow<Asiento> row = new TableRow<>();
            row.setStyle("-fx-text-background-color: white;");
            return row;
        });

        String fieldStyle = "-fx-background-color: " + LoginView.COLOR_FONDO_MAIN + "; -fx-text-fill: white; -fx-prompt-text-fill: #888;";
        TextField txtFila = new TextField(); txtFila.setPromptText("Fila (ej. A)"); txtFila.setStyle(fieldStyle);
        TextField txtNum  = new TextField(); txtNum.setPromptText("Número"); txtNum.setStyle(fieldStyle);

        Button btnAgregar  = new Button("+ Agregar Asiento");
        btnAgregar.setMaxWidth(Double.MAX_VALUE);
        btnAgregar.setStyle("-fx-background-color: #9B59B6; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");

        Button btnHabilitar = new Button("Habilitar");
        Button btnBloquear  = new Button("Bloquear");
        Button btnLiberar   = new Button("Liberar");

        String btnEstStyle = "-fx-text-fill: white; -fx-cursor: hand; -fx-font-size: 11px; -fx-padding: 5 8;";
        btnHabilitar.setStyle("-fx-background-color: #2ECC71;" + btnEstStyle);
        btnBloquear.setStyle("-fx-background-color: #E67E22;" + btnEstStyle);
        btnLiberar.setStyle("-fx-background-color: #3498DB;" + btnEstStyle);

        HBox btnEstados = new HBox(6, btnHabilitar, btnBloquear, btnLiberar);

        Label lblMsg = new Label();
        lblMsg.setStyle("-fx-font-size: 11px;"); lblMsg.setWrapText(true);

        btnAgregar.setOnAction(e -> {
            if (zonaSeleccionada == null) { lblMsg.setStyle("-fx-text-fill: #E74C3C;"); lblMsg.setText("Selecciona una zona primero."); return; }
            String fila = txtFila.getText().trim();
            String numStr = txtNum.getText().trim();
            if (fila.isEmpty() || numStr.isEmpty()) { lblMsg.setStyle("-fx-text-fill: #E74C3C;"); lblMsg.setText("Fila y número son obligatorios."); return; }
            try {
                int num = Integer.parseInt(numStr);
                String id = zonaSeleccionada.getIdZona() + "-" + fila + "-" + String.format("%02d", num);
                Asiento a = new Asiento(id, fila, num, EstadoAsiento.DISPONIBLE, zonaSeleccionada);
                zonaSeleccionada.getConfiguracionAsientos().add(a);
                tablaAsientos.getItems().add(a);
                txtFila.clear(); txtNum.clear();
                lblMsg.setStyle("-fx-text-fill: #2ECC71;"); lblMsg.setText("Asiento " + id + " agregado.");
            } catch (NumberFormatException ex) { lblMsg.setStyle("-fx-text-fill: #E74C3C;"); lblMsg.setText("El número debe ser entero."); }
        });

        btnHabilitar.setOnAction(e -> cambiarEstadoAsiento(tablaAsientos, EstadoAsiento.DISPONIBLE, lblMsg, "habilitado"));
        btnBloquear.setOnAction(e  -> cambiarEstadoAsiento(tablaAsientos, EstadoAsiento.BLOQUEADO,  lblMsg, "bloqueado"));
        btnLiberar.setOnAction(e   -> cambiarEstadoAsiento(tablaAsientos, EstadoAsiento.DISPONIBLE, lblMsg, "liberado"));

        VBox.setVgrow(tablaAsientos, Priority.ALWAYS);
        panel.getChildren().addAll(titulo, tablaAsientos, txtFila, txtNum, btnAgregar, btnEstados, lblMsg);
        return panel;
    }

    private void cambiarEstadoAsiento(TableView<Asiento> tabla, EstadoAsiento nuevoEstado, Label lblMsg, String accion) {
        Asiento sel = tabla.getSelectionModel().getSelectedItem();
        if (sel == null) { lblMsg.setStyle("-fx-text-fill: #E74C3C;"); lblMsg.setText("Selecciona un asiento."); return; }
        sel.cambiarEstadoAsiento(nuevoEstado);
        tabla.refresh();
        lblMsg.setStyle("-fx-text-fill: #2ECC71;");
        lblMsg.setText("Asiento " + sel.getIdAsiento() + " " + accion + ".");
    }

    private void refrescarZonas(Recinto r) {
        tablaZonas.getItems().setAll(r.getConjuntoZonas());
        tablaAsientos.getItems().clear();
    }

    private void refrescarAsientos(Zona z) {
        tablaAsientos.getItems().setAll(z.getConfiguracionAsientos());
    }
}