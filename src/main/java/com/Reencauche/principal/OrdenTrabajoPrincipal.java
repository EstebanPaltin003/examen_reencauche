package com.Reencauche.principal;

import com.Reencauche.model.OrdenTrabajo;

public class OrdenTrabajoPrincipal {

    public static void main(String[] args){

        OrdenTrabajo ordenTrabajo = new OrdenTrabajo(1,"2025-01-01", 1, 1, 1,1);

        System.out.println(ordenTrabajo.toString());
    }
}
