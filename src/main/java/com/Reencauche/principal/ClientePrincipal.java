package com.Reencauche.principal;

import com.Reencauche.model.Cliente;

public class ClientePrincipal {

    public static void main(String[] args){

        Cliente cliente = new Cliente("1728391728","María","López","0998001001","mlopez1@gmail.com");

        System.out.println(cliente.toString());
    }
}
