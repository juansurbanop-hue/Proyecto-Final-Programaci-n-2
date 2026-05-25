package com.proyecto;

import com.proyecto.model.evento.EventoConcierto;
import com.proyecto.model.ubicacion.Asiento;
import com.proyecto.model.ubicacion.EstadoAsiento;
import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.model.ubicacion.Tarifa;
import com.proyecto.model.ubicacion.Zona;
import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.view.LoginView;
import javafx.application.Application;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Date;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("TicketMaster - Core de Gestión Segura");

        GestorDatos gd = GestorDatos.getInstance();
        gd.cargarDatosTxt();

        if (gd.getUsuarios().isEmpty()) {
            inicializarUsuariosPorDefecto();
            gd.guardarDatosTxt();
        }

        inicializarInfraestructuraSimulada();

        new LoginView(primaryStage).mostrar();
    }

    private void inicializarUsuariosPorDefecto() {
        GestorDatos gd = GestorDatos.getInstance();
        gd.agregarUsuario(new Usuario("U001", "Ana García", "ana@mail.com", "3001234567", "TARJETA", "USUARIO", "clave1234"));
        gd.agregarUsuario(new Usuario("U002", "Pedro Martínez", "pedro@mail.com", "3109876543", "PSE", "USUARIO", "password21"));
        gd.agregarUsuario(new Usuario("U003", "Admin Sistema", "admin@proyecto.com", "3009999999", "TARJETA", "ADMIN", "admin2026"));
    }

    private void inicializarInfraestructuraSimulada() {
        GestorDatos gd = GestorDatos.getInstance();

        // Zona VIP Oriental - 20 asientos
        Zona zonaVIPOriental = new Zona("Z001", "VIP Oriental", 20, 350000, new ArrayList<>(), new Tarifa());
        for (int i = 1; i <= 20; i++) {
            zonaVIPOriental.getConfiguracionAsientos().add(
                new Asiento("VIP-ORI-" + String.format("%02d", i), "A", i, EstadoAsiento.DISPONIBLE, zonaVIPOriental)
            );
        }

        // Zona VIP Occidental - 20 asientos
        Zona zonaVIPOccidental = new Zona("Z002", "VIP Occidental", 20, 350000, new ArrayList<>(), new Tarifa());
        for (int i = 1; i <= 20; i++) {
            zonaVIPOccidental.getConfiguracionAsientos().add(
                new Asiento("VIP-OCC-" + String.format("%02d", i), "A", i, EstadoAsiento.DISPONIBLE, zonaVIPOccidental)
            );
        }

        // Zona Palco Norte - 15 asientos
        Zona zonaPalcoNorte = new Zona("Z003", "Palco Norte", 15, 220000, new ArrayList<>(), new Tarifa());
        for (int i = 1; i <= 15; i++) {
            zonaPalcoNorte.getConfiguracionAsientos().add(
                new Asiento("PAL-NOR-" + String.format("%02d", i), "B", i, EstadoAsiento.DISPONIBLE, zonaPalcoNorte)
            );
        }

        // Zona Palco Sur - 15 asientos
        Zona zonaPalcoSur = new Zona("Z004", "Palco Sur", 15, 220000, new ArrayList<>(), new Tarifa());
        for (int i = 1; i <= 15; i++) {
            zonaPalcoSur.getConfiguracionAsientos().add(
                new Asiento("PAL-SUR-" + String.format("%02d", i), "B", i, EstadoAsiento.DISPONIBLE, zonaPalcoSur)
            );
        }

        // Zona General (sin asientos numerados)
        Zona zonaGeneral = new Zona("Z005", "General", 200, 80000, new ArrayList<>(), new Tarifa());

        Recinto estadio = new Recinto("R001", "Estadio Centenario", "Av. Centenario #45", "Armenia", new ArrayList<>());
        estadio.agregarZona(zonaVIPOriental);
        estadio.agregarZona(zonaVIPOccidental);
        estadio.agregarZona(zonaPalcoNorte);
        estadio.agregarZona(zonaPalcoSur);
        estadio.agregarZona(zonaGeneral);
        gd.agregarRecinto(estadio);

        gd.agregarEvento(new EventoConcierto("E001", "Rock Festival", "Concierto", "Festival de Rock", "Armenia",
                new Date(), "20:00", null, "Sin políticas", estadio, new ArrayList<>(), "Rock", 120, true));

        gd.agregarEvento(new EventoConcierto("E002", "Jazz Night Live", "Concierto", "Noche de Jazz", "Armenia",
                new Date(), "21:00", null, "Sin políticas", estadio, new ArrayList<>(), "Jazz", 90, true));
    }
}
