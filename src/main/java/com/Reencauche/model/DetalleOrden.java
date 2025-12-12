package com.Reencauche.model;

import jakarta.persistence.*;

@Entity
@Table(name = "detalle_orden")

public class DetalleOrden {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_detalle")
    private int idDetalle;

    @Column(name = "id_orden")
    private int idOrden;

    @Column(name = "id_servicio")
    private int idServicio;

    @Column(name = "id_producto")
    private int idProducto;

    @Column(name = "cantidad")
    private int cantidad;

    @Column(name = "precio")
    private float precio;

    @Column(name = "subtotal")
    private float subtotal;

    public DetalleOrden(int idDetalle, int idOrden, int idServicio, int idProducto, int cantidad, float precio, float subtotal) {
        this.idDetalle = idDetalle;
        this.idOrden = idOrden;
        this.idServicio = idServicio;
        this.idProducto = idProducto;
        this.cantidad = cantidad;
        this.precio = precio;
        this.subtotal = subtotal;
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public int getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }

    public int getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public float getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(float subtotal) {
        this.subtotal = subtotal;
    }

    @Override
    public String toString() {
        return "DetalleOrden{" +
                "idDetalle=" + idDetalle +
                ", idOrden=" + idOrden +
                ", idServicio=" + idServicio +
                ", idProducto=" + idProducto +
                ", cantidad=" + cantidad +
                ", precio=" + precio +
                ", subtotal=" + subtotal +
                '}';
    }
}
