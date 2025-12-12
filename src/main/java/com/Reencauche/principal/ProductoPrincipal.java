package com.Reencauche.principal;

import com.Reencauche.model.Producto;

public class ProductoPrincipal {

    public static void main(String[] args) {

        Producto producto = new Producto(1,1,3,5, "Llanta Pirelli", 120,10);

        System.out.println(producto.toString());

    }
}
