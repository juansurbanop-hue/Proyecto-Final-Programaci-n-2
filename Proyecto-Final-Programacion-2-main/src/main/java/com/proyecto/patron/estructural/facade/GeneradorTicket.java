package com.proyecto.patron.estructural.facade;

import com.proyecto.model.compra.Compra;

public class GeneradorTicket {

    public GeneradorTicket() {}

    public String generarTicket(Compra c) {
        if (c == null || c.getIdCompra() == null) return null;

        String id = c.getIdCompra();
        String sufijo = id.length() > 8 ? id.substring(0, 8) : id;

        String ticket = "TICKET-" + sufijo.toUpperCase();
        System.out.println("[GeneradorTicket] Ticket generado: " + ticket);
        return ticket;
    }

    public void descargarTicket(String id) {
        System.out.println("[GeneradorTicket] Descargando ticket ID: " + id);
    }
}
