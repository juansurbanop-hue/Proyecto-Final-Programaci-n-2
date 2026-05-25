package com.proyecto.model.pago;

import com.proyecto.patron.comportamental.strategy.IEstrategiaPago;
import java.util.Date;

public class Pago {
    private String idPago;
    private double monto;
    private Date fecha;
    private EstadoPago estado;
    private IEstrategiaPago estrategia;

    public Pago() {}

    public Pago(String idPago, double monto, Date fecha, EstadoPago estado, IEstrategiaPago estrategia) {
        this.idPago = idPago;
        this.monto = monto;
        this.fecha = fecha;
        this.estado = estado;
        this.estrategia = estrategia;
    }

    public boolean procesarPago() {
        if (this.estrategia != null) {
            return this.estrategia.pagar(this.monto);
        }
        return false;
    }

    public boolean procesarReembolso() {
        this.estado = EstadoPago.REEMBOLSADO;
        return true;
    }
    public void consultarComprobante() {
    }
    public EstadoPago getEstado() {
        return this.estado;
    }
    public void setEstrategia(IEstrategiaPago e) {
        this.estrategia = e;
    }
    public String getIdPago() {
        return idPago;
    }
    public void setIdPago(String idPago) {
        this.idPago = idPago;
    }
    public double getMonto() {
        return monto;
    }
    public void setMonto(double monto) {
        this.monto = monto;
    }
    public Date getFecha() {
        return fecha;
    }
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    public void setEstado(EstadoPago estado) {
        this.estado = estado;
    }
    public IEstrategiaPago getEstrategia() {
        return estrategia;
    }
}
