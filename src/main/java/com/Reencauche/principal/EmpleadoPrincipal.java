package com.Reencauche.principal;


import com.Reencauche.model.Empleado;

public class EmpleadoPrincipal {

    public static void main(String[] args){

        Empleado empleado = new Empleado(1, 1,"Carlos Muñoz","099111111","carlos@taller.com","2023-01-10");

        System.out.println(empleado.toString());
    }
}
