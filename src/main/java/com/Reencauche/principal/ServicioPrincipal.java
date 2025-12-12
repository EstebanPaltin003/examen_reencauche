package com.Reencauche.principal;


import com.Reencauche.model.Servicio;

public class ServicioPrincipal {
    public static void main(String[] args){

        Servicio servicio = new Servicio(1, "Cambio de llanta",5.00);

        System.out.println(servicio.toString());
    }
}
