package com.proyecto.model.compra;

import com.proyecto.model.entrada.Entrada;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.pago.Pago;
import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.comportamental.state.compra.IEstadoCompra;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase Compra - Representa una compra de entradas para un evento.
 * Implementa el patrón State para gestionar los diferentes estados de una compra.
 */
public class Compra {
    private String idCompra;
    private Usuario usuario;
    private Evento evento;
    private List<Entrada> entradas;
    private Pago pago;
    private double total;
    private double subtotal;
    private double descuento;
    private double impuestos;
    private IEstadoCompra estado;
    private LocalDateTime fechaCompra;

    public Compra() {
        this.entradas = new ArrayList<>();
        this.fechaCompra = LocalDateTime.now();
        this.descuento = 0;
        this.impuestos = 0;
    }

    public Compra(String idCompra, Usuario usuario, Evento evento, Pago pago, double total) {
        this();
        this.idCompra = idCompra;
        this.usuario = usuario;
        this.evento = evento;
        this.pago = pago;
        this.total = total;
        this.subtotal = total;
    }

    // ============= GETTERS Y SETTERS =============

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
        return new ArrayList<>(entradas);
    }
    public void setEntradas(List<Entrada> entradas) {
        this.entradas = new ArrayList<>(entradas);
        recalcularTotal();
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

    public double getSubtotal() {
        return subtotal;
    }

    public double getDescuento() {
        return descuento;
    }
    public void setDescuento(double descuento) {
        this.descuento = descuento;
        recalcularTotal();
    }

    public double getImpuestos() {
        return impuestos;
    }

    public IEstadoCompra getEstado() {
        return estado;
    }
    public void setEstado(IEstadoCompra estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaCompra() {
        return fechaCompra;
    }

    // ============= MÉTODOS DE ENTRADAS =============

    public void addEntrada(Entrada entrada) {
        if (entrada != null && !entradas.contains(entrada)) {
            this.entradas.add(entrada);
            recalcularTotal();
        }
    }

    public void removeEntrada(Entrada entrada) {
        if (this.entradas.remove(entrada)) {
            recalcularTotal();
        }
    }

    public int getCantidadEntradas() {
        return entradas.size();
    }

    // ============= CÁLCULOS =============

    private void recalcularTotal() {
        if (entradas.isEmpty()) {
            this.subtotal = 0;
            this.impuestos = 0;
            this.total = 0;
            return;
        }

        this.subtotal = entradas.stream()
                .mapToDouble(Entrada::getPrecioBaseCalculado)
                .sum();

        double montoDescuento = this.subtotal * (descuento / 100.0);
        this.impuestos = (this.subtotal - montoDescuento) * 0.19;
        this.total = this.subtotal - montoDescuento + this.impuestos;
    }

    public double getPrecioPromedio() {
        if (entradas.isEmpty()) return 0;
        return subtotal / entradas.size();
    }

    @Override
    public String toString() {
        return "Compra{" +
                "idCompra='" + idCompra + '\'' +
                ", usuario=" + (usuario != null ? usuario.getNombreCompleto() : "N/A") +
                ", evento=" + (evento != null ? evento.getNombre() : "N/A") +
                ", entradas=" + entradas.size() +
                ", total=" + total +
                ", estado=" + (estado != null ? estado.getClass().getSimpleName() : "N/A") +
                '}';
    }
}