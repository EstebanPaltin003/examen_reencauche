package com.Reencauche.principal;

import com.Reencauche.model.CategoriaProducto;

public class CategoriaProductoPrincipal {

    public static void main(String[] args) {

        CategoriaProducto categoriaProducto = new CategoriaProducto(1, "Llantas");

        System.out.println(categoriaProducto.toString());
    }
}
