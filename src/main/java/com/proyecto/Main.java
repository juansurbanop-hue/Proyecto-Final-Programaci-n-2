package com.proyecto;

import com.proyecto.model.usuario.Usuario;
import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.model.ubicacion.Zona;
import com.proyecto.model.ubicacion.Asiento;
import com.proyecto.model.ubicacion.EstadoAsiento;
import com.proyecto.model.ubicacion.Tarifa;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.patron.creacional.singleton.UserSession;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   PLATAFORMA DE GESTIÓN DE EVENTOS     ");
        System.out.println("========================================\n");

        // ── 1. Inicializar GestorDatos ───────────────────────
        GestorDatos gd = GestorDatos.getInstance();

        // ── 2. Crear usuarios de prueba ──────────────────────
        Usuario usuario1 = new Usuario(
                "U001", "Ana García", "ana@mail.com", "3001234567", "TARJETA", "USUARIO"
        );
        Usuario usuario2 = new Usuario(
                "U002", "Pedro Martínez", "pedro@mail.com", "3109876543", "PSE", "USUARIO"
        );
        Usuario usuarioAdmin = new Usuario(
                "U003", "Admin Sistema", "admin@proyecto.com", "3009999999", "TARJETA", "ADMIN"
        );

        gd.agregarUsuario(usuario1);
        gd.agregarUsuario(usuario2);
        gd.agregarUsuario(usuarioAdmin);
        System.out.println("✅ Usuarios creados: " + gd.getUsuarios().size());

        // ── 3. Crear zonas y asientos ────────────────────────
        Zona zonaVIP = new Zona(
                "Z001", "VIP", 12, 350000, new ArrayList<>(), new Tarifa()
        );

        for (int i = 1; i <= 12; i++) {
            Asiento asiento = new Asiento(
                    "Z001-A-" + String.format("%02d", i),
                    "A", i,
                    EstadoAsiento.DISPONIBLE,
                    zonaVIP
            );
            zonaVIP.getConfiguracionAsientos().add(asiento);
        }

        Zona zonaGeneral = new Zona(
                "Z002", "General", 72, 80000, new ArrayList<>(), new Tarifa()
        );

        // ── 4. Crear recinto ─────────────────────────────────
        Recinto estadio = new Recinto(
                "R001", "Estadio Centenario",
                "Av. Centenario #45", "Armenia",
                new ArrayList<>()
        );
        estadio.agregarZona(zonaVIP);
        estadio.agregarZona(zonaGeneral);
        gd.agregarRecinto(estadio);
        System.out.println("✅ Recintos creados: " + gd.getRecintos().size());

        // ── 5. Probar UserSession ────────────────────────────
        UserSession session = UserSession.obtenerInstancia();

        System.out.println("\n--- Login usuario normal ---");
        session.login(usuario1);
        System.out.println("¿Es admin? " + session.esAdministrador());
        session.logout();

        System.out.println("\n--- Login administrador ---");
        session.login(usuarioAdmin);
        System.out.println("¿Es admin? " + session.esAdministrador());
        System.out.println(session.obtenerInformacionSesion());

        System.out.println("========================================");
        System.out.println("   PLATAFORMA INICIALIZADA ✅           ");
        System.out.println("========================================");
    }
}