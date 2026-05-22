package com.proyecto.model.compra;

import com.proyecto.model.entrada.Entrada;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.pago.Pago;
import com.proyecto.model.usuario.Usuario;
import java.util.ArrayList;
import java.util.List;

public class Compra {
    private String idCompra;
    private Usuario usuario;
    private Evento evento;
    private List<Entrada> entradas = new ArrayList<>();
    private Pago pago;
    private double total;

    public Compra() {}

    public Compra(String idCompra, Usuario usuario, Evento evento, Pago pago, double total) {
        this.idCompra = idCompra;
        this.usuario = usuario;
        this.evento = evento;
        this.pago = pago;
        this.total = total;
    }

    public String getIdCompra() {
        return idCompra;
    }
    public void setIdCompra(String idCompra) {
        this.idCompra = idCompra;
    }

    public Usuario getUsuario() {
        return usuario;
    }
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Evento getEvento() {
        return evento;
    }
    public void setEvento(Evento evento) {
        this.evento = evento;
    }

    public List<Entrada> getEntradas() {
        return entradas;
    }
    public void setEntradas(List<Entrada> entradas) {
        this.entradas = entradas;
    }

    public Pago getPago() {
        return pago;
    }
    public void setPago(Pago pago) {
        this.pago = pago;
    }

    public double getTotal() {
        return total;
    }
    public void setTotal(double total) {
        this.total = total;
    }

    public void addEntrada(Entrada entrada) {
        this.entradas.add(entrada);
    }
}
