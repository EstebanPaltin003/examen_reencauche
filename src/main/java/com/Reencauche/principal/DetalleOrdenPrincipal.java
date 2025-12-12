package com.Reencauche.principal;

import com.Reencauche.model.DetalleFactura;

public class DetalleOrdenPrincipal {

    public static void main(String[] args) {

        DetalleFactura detalleFactura = new DetalleFactura(1,01,02,4,100);

        System.out.println(detalleFactura.toString());
    }
}
