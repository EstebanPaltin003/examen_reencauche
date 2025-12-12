package com.Reencauche.model;

import jakarta.persistence.*;

@Entity
@Table(name = "factura")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_factura")
    private int idFactura;

    //@Column(name = "num_factura")
    //private int numFactura;

    @Column(name = "fecha")
    private String fecha;

    //@Column(name = "id_cliente")
    //private int idCliente;

    //@Column(name = "id_vendedor")
    //private int idVendedor;

    @Column(name = "total")
    private float total;
    private int idOrden;

    //CONSTRUCTOR
    public Factura() {
        this.idFactura = idFactura;
        //this.numFactura = numFactura;
        this.fecha = fecha;
        //this.idCliente = idCliente;
        //this.idVendedor = idVendedor;
        this.total = total;
    }

    //GETTERS AND SETTERS
    public int getIdFactura() {
        return idFactura;
    }

    public void setIdFactura(int idFactura) {
        this.idFactura = idFactura;
    }

    //public int getNumFactura() {
    //    return numFactura;
    //}

    //public void setNumFactura(int numFactura) {
    //    this.numFactura = numFactura;
    //}

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    //public int getIdCliente() {
    //   return idCliente;
    //}

    //public void setIdCliente(int idCliente) {
    //   this.idCliente = idCliente;
    //}

    //public int getIdVendedor() {
    //    return idVendedor;
    //}

    //public void setIdVendedor(int idVendedor) {
    //   this.idVendedor = idVendedor;
    //}

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    //TOSTRING


    @Override
    public String toString() {
        return "Factura{" +
                "idFactura=" + idFactura +
                //", numFactura=" + numFactura +
                ", fecha=" + fecha +
                //", idCliente=" + idCliente +
                //", idVendedor=" + idVendedor +
                ", total=" + total +
                '}';
    }

    public void setNumFactura(int i) {
    }

    public void setIdCliente(int i) {
    }

    public void setIdVendedor(int i) {
    }

    public int getNumFactura() {
        return 0;
    }

    public int getIdCliente() {
        return 0;
    }

    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }

    public int getIdOrden() {
        return idOrden;
    }

    public int getIdVendedor() {

        return 0;
    }
}
