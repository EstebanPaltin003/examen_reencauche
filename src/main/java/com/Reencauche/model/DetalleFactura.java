package com.Reencauche.model;

import jakarta.persistence.*;

//@Entity
@Table(name = "detalle_factura")

public class DetalleFactura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_factura")
    private int idDetalleFactura;

    @Column(name = "id_factura")
    private int idFactura;

    //@Column(name = "id_servicio")
    //private int idServicio;

    @Column(name = "cantidad")
    private int cantidad;

    @Column(name = "precio")
    private float precio;

    @Column(name = "subtotal")
    private float subtotal;

    /* RELACION ManyToOne con FACTURA
    @ManyToOne
    @JoinColumn(name = "id_factura")
    private Factura factura;*/

    /*RELACION ManyToOne con LLANTA
    @ManyToOne
    @JoinColumn(name = "id_llanta")
    private Llanta llanta;*/

    // CONSTRUCTOR
    public DetalleFactura(int idDetalle, int idFactura, int idServicio, int cantidad, float subtotal) {
        //this.idDetalle = idDetalle;
        this.idFactura = idFactura;
        //this.idServicio = idServicio;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
        //this.factura = factura;
        //this.llanta = llanta;
    }

    public DetalleFactura() {

    }

    //GETTERS AND SETTERS


    public int getIdDetalle() {
        return idDetalleFactura;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalleFactura = idDetalle;
    }

    public int getIdFactura() {
        return idFactura;
    }

    public void setIdFactura(int idFactura) {
        this.idFactura = idFactura;
    }

    //public int getIdServicio() {
    //    return idServicio;
    //}

    // public void setIdServicio(int idServicio) {
    //    this.idServicio = idServicio;
    //}

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public float getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(float subtotal) {
        this.subtotal = subtotal;
    }

    /*public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }


    public Llanta getLlanta() {
        return llanta;
    }

    public void setLlanta(Llanta llanta) {
        this.llanta = llanta;
    }*/

    @Override
    public String toString() {
        return "DetalleFactura{" +
                //"idDetalle=" + idDetalle +
                ", idFactura=" + idFactura +
                //", idServicio=" + idServicio +
                ", cantidad=" + cantidad +
                ", subtotal=" + subtotal +
                //", factura=" + factura +
                //", llanta=" + llanta +
                '}';
    }

    public void setFactura(Factura factura) {
    }

    public void setDescripcion(String cambioDeLlanta) {
    }

    public void setPrecio(float v) {
    }

    public String getDescripcion() {
        return "";
    }

    public float getPrecio() {
        return 15;
    }


}
