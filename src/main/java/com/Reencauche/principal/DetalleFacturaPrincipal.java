package com.Reencauche.principal;

import com.Reencauche.model.DetalleFactura;
import com.Reencauche.model.Factura;

public class DetalleFacturaPrincipal {

    public static void main(String[] args){

        DetalleFactura detalleFactura = new DetalleFactura(1,0,1,1,30.00f);

        System.out.println(detalleFactura.toString());
    }

}
