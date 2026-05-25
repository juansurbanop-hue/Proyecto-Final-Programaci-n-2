package com.proyecto.model.compra;

import com.proyecto.model.entrada.Entrada;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.pago.Pago;
import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.comportamental.state.compra.IEstadoCompra;
import com.proyecto.patron.estructural.decorator.IEntradaDecorator;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Compra {
    private String idCompra;
    private Usuario usuario;
    private Evento evento;
    private Date fecha;
    private double total;
    private IEstadoCompra estado;
    private List<Entrada> items = new ArrayList<>();
    private List<IEntradaDecorator> adicionales = new ArrayList<>();
    private Pago pago;

    public Compra() {}

    public Compra(String idCompra, Usuario usuario, Evento evento, Date fecha, IEstadoCompra estado, Pago pago) {
        this.idCompra = idCompra;
        this.usuario = usuario;
        this.evento = evento;
        this.fecha = fecha;
        this.estado = estado;
        this.pago = pago;
        this.total = 0.0;
    }

    public void crearCompra() {
        if (this.estado != null) {
        }
    }

    public void modificarCompra() {
    }

    public void cancelarCompra() {
        if (this.estado != null) {
            this.estado.cancelar(this);
        }
    }

    public double calcularTotal() {
        double sumaTotal = 0.0;
        for (Entrada entrada : items) {
            sumaTotal += entrada.getPrecio();
        }

        for (IEntradaDecorator adicional : adicionales) {
            sumaTotal += adicional.getPrecio();
        }

        this.total = sumaTotal;
        return this.total;
    }

    public void cambiarEstado(IEstadoCompra e) {
        this.estado = e;
    }
    public IEstadoCompra getEstado() {
        return this.estado;
    }
    public void setEstado(IEstadoCompra e) {
        this.estado = e;
    }
    public List<Entrada> getItems() {
        return this.items;
    }
    public List<IEntradaDecorator> getAdicionales() {
        return this.adicionales;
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
    public Date getFecha() {
        return fecha;
    }
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    public double getTotal() {
        return total;
    }
    public void setTotal(double total) {
        this.total = total;
    }
    public Pago getPago() {
        return pago;
    }
    public void setPago(Pago pago) {
        this.pago = pago;
    }
    public void addItem(Entrada entrada) {
        this.items.add(entrada);
    }
    public void addAdicional(IEntradaDecorator servicio) {
        this.adicionales.add(servicio);
    }
}