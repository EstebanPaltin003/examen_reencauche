package com.Reencauche.model;

import jakarta.persistence.*;

@Entity
@Table(name = "orden_trabajo")

public class OrdenTrabajo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_orden")
    private int idOrden;

    @Column(name = "id_empleado")
    private int idEmpleado;

    @Column(name = "id_vehiculo")
    private int idVehiculo;

    @Column(name = "fecha")
    private String fecha;

    //@Column(name = "id_cliente")
    //private int idCliente;

    //@Column(name = "id_obrero")
    //private int idObrero;

    //@Column(name = "id_servicio")
    //private int idServicio;

    //@Column(name = "id_llanta")
    //private int idLlanta;

    @Column(name = "estado")
    private int estado;

    @Column(name = "observacion")
    private String observacion;

    //CONSTRUCTOR
    public OrdenTrabajo(int idOrden, String fecha, int idCliente, int idObrero, int idServicio, int idLlanta, int estado, String observaciones) {
        this.idOrden = idOrden;
        this.fecha = fecha;
        //this.idCliente = idCliente;
        //this.idObrero = idObrero;
        //this.idServicio = idServicio;
        //this.idLlanta = idLlanta;
        //this.estado = estado;
        //this.observaciones = observaciones;
    }

    public OrdenTrabajo(int idOrden, String date, int idCliente, int idObrero, int idServicio, int idLlanta) {
    }

    //GETTERS AND SETTERS
    public int getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    //public int getIdCliente() {
    //    return idCliente;
    //}

    //public void setIdCliente(int idCliente) {
    //    this.idCliente = idCliente;
    //}

    //public int getIdObrero() {
    //    return idObrero;
    //}

    //public void setIdObrero(int idObrero) {
    //   this.idObrero = idObrero;
    //}

    //public int getIdServicio() {
    //    return idServicio;
    //}

    //public void setIdServicio(int idServicio) {
    //    this.idServicio = idServicio;
    //}

    //public int getIdLlanta() {
    //    return idLlanta;
    //}

    //public void setIdLlanta(int idLlanta) {
    //    this.idLlanta = idLlanta;
    //}

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    //public String getObservaciones() {
    //    return observaciones;
    //}

    public void setObservaciones(String observaciones) {
        this.observacion = observaciones;
    }

    //TOSTRING
    @Override
    public String toString() {
        return "OrdenTrabajo{" +
                "idOrden=" + idOrden +
                ", fecha=" + fecha +
                //", idCliente=" + idCliente +
                //", idObrero=" + idObrero +
                //", idServicio=" + idServicio +
                //", idLlanta=" + idLlanta +
                ", estado=" + estado +
                //", observaciones='" + observaciones + '\'' +
                '}';
    }

    public void setIdObrero(int i) {

    }

    public int getIdObrero() {
        return 0;
    }

    public int getIdCliente() {
        return 0;
    }

    public int getIdServicio() {
        return 0;
    }

    public int getIdLlanta() {
        return 0;
    }

    public int getObservaciones() {
        return 0;
    }

    public int setIdCliente(int i) {
        return 0;
    }

    public int setIdServicio(int i) {
        return 0;
    }

    public int setIdLlanta(int i) {
        return 0;
    }
}
