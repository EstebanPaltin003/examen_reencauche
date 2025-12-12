package com.Reencauche.principal;

import com.Reencauche.model.Vehiculo;

public class VehiculoPrincipal {

    public static void main(String[] args) {

        Vehiculo vehiculo = new Vehiculo(1,6, "PCR-3136", "HAVAL", "M4", 2016);

        System.out.println(vehiculo.toString());

    }
}
