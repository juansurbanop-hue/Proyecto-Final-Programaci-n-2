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

        // Inicializar datos
        GestorDatos gd = GestorDatos.getInstance();
        gd.cargarDatosTxt();

        if (gd.getUsuarios().isEmpty()) {
            inicializarUsuariosPorDefecto();
            gd.guardarDatosTxt();
        }

        inicializarInfraestructuraSimulada();

        // Lanzar la primera vista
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
        Zona zonaVIP = new Zona("Z001", "VIP", 12, 350000, new ArrayList<>(), new Tarifa());
        for (int i = 1; i <= 12; i++) {
            zonaVIP.getConfiguracionAsientos().add(new Asiento("Z001-A-" + String.format("%02d", i), "A", i, EstadoAsiento.DISPONIBLE, zonaVIP));
        }
        Zona zonaGeneral = new Zona("Z002", "General", 72, 80000, new ArrayList<>(), new Tarifa());

        Recinto estadio = new Recinto("R001", "Estadio Centenario", "Av. Centenario #45", "Armenia", new ArrayList<>());
        estadio.agregarZona(zonaVIP);
        estadio.agregarZona(zonaGeneral);
        gd.agregarRecinto(estadio);
<<<<<<< HEAD
        System.out.println(" Recintos creados: " + gd.getRecintos().size());
=======
>>>>>>> niiki

        gd.agregarEvento(new EventoConcierto("E001", "Rock Festival", "Concierto", "Festival de Rock", "Armenia",
                new Date(), "20:00", null, "Sin políticas", estadio, new ArrayList<>(), "Rock", 120, true));

        gd.agregarEvento(new EventoConcierto("E002", "Jazz Night Live", "Concierto", "Noche de Jazz", "Armenia",
                new Date(), "21:00", null, "Sin políticas", estadio, new ArrayList<>(), "Jazz", 90, true));
    }
}