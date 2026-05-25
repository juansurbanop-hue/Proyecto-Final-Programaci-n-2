module com.proyecto {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.apache.pdfbox;



    exports com.proyecto;
    exports com.proyecto.model.compra;
    exports com.proyecto.model.entrada;
    exports com.proyecto.model.evento;
    exports com.proyecto.model.incidencia;
    exports com.proyecto.model.pago;
    exports com.proyecto.model.ubicacion;
    exports com.proyecto.model.usuario;

    exports com.proyecto.patron.comportamental.observer;
    exports com.proyecto.patron.comportamental.state.compra;
    exports com.proyecto.patron.comportamental.state.evento;
    exports com.proyecto.patron.comportamental.strategy;
    exports com.proyecto.patron.creacional.builder;
    exports com.proyecto.patron.creacional.factory;
    exports com.proyecto.patron.creacional.singleton;
    exports com.proyecto.patron.estructural.decorator;
    exports com.proyecto.patron.estructural.facade;
    exports com.proyecto.patron.estructural.proxy;

    opens com.proyecto to javafx.fxml;
    opens com.proyecto.model.compra to javafx.fxml;
    opens com.proyecto.model.entrada to javafx.fxml;
    opens com.proyecto.model.evento to javafx.fxml;
    opens com.proyecto.model.incidencia to javafx.fxml;
    opens com.proyecto.model.pago to javafx.fxml;
    opens com.proyecto.model.ubicacion to javafx.fxml;
    opens com.proyecto.model.usuario to javafx.fxml;

    opens com.proyecto.patron.comportamental.observer to javafx.fxml;
    opens com.proyecto.patron.comportamental.state.compra to javafx.fxml;
    opens com.proyecto.patron.comportamental.state.evento to javafx.fxml;
    opens com.proyecto.patron.comportamental.strategy to javafx.fxml;
    opens com.proyecto.patron.creacional.builder to javafx.fxml;
    opens com.proyecto.patron.creacional.factory to javafx.fxml;
    opens com.proyecto.patron.creacional.singleton to javafx.fxml;
    opens com.proyecto.patron.estructural.decorator to javafx.fxml;
    opens com.proyecto.patron.estructural.facade to javafx.fxml;
    opens com.proyecto.patron.estructural.proxy to javafx.fxml;
}