package com.Reencauche.model;

import jakarta.persistence.*;

@Entity
@Table(name = "producto")

public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_producto")
    private int idProducto;

    @Column(name = "id_categoria")
    private int idCategoria;

    @Column(name = "id_marca")
    private int idMarca;

    @Column(name = "id_rin")
    private int idRin;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "precio")
    private  float precio;

    @Column(name = "stock")
    private int stock;

    public Producto(int idProducto, int idCategoria, int idMarca, int idRin, String nombre, float precio, int stock) {
        this.idProducto = idProducto;
        this.idCategoria = idCategoria;
        this.idMarca = idMarca;
        this.idRin = idRin;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public int getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(int idMarca) {
        this.idMarca = idMarca;
    }

    public int getIdRin() {
        return idRin;
    }

    public void setIdRin(int idRin) {
        this.idRin = idRin;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "idProducto=" + idProducto +
                ", idCategoria=" + idCategoria +
                ", idMarca=" + idMarca +
                ", idRin=" + idRin +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                '}';
    }
}
