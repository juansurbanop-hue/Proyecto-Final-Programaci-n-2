package com.proyecto.patron.estructural.facade;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.entrada.Entrada;

public class GeneradorTicket {
    private Compra compra;
    private Entrada entrada;

    public GeneradorTicket() {}

    public String generarTicket(Compra c) {
        if (c == null) return null;
        String ticket = "TICKET-" + c.getIdCompra().substring(0, 8).toUpperCase();
        System.out.println("[GeneradorTicket] Ticket generado: " + ticket);
        return ticket;
    }

    public void descargarTicket(String id) {
        System.out.println("[GeneradorTicket] Descargando ticket ID: " + id);
    }
}
