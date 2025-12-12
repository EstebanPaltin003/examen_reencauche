package com.Reencauche.Model;

import com.Reencauche.model.Cliente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ClienteTest {

    private Cliente cliente;

    @BeforeEach
    public void setup() {
        cliente = new Cliente(
                "1100110011",
                "Juan",
                "Herrera",
                "099888111",
                "juan@mail.com");
    }
    @Test
    public void testClienteConstructor(){

        assertAll("Validar datos del cliente con constructor",
                () -> assertEquals("1100110011", cliente.getCedula()),
                () -> assertEquals("Juan", cliente.getNombre()),
               // () -> assertEquals("Herrera", cliente.getApellido()),
                () -> assertEquals("099888111", cliente.getTelefono()),
                () -> assertEquals("juan@mail.com", cliente.getCorreo())
        );
    }
    @Test
    public void testClienteSetters(){

        cliente.setCedula("1100220022");
        cliente.setNombre("Pedro");
       // cliente.setApellido("García");
        cliente.setTelefono("099888222");
        cliente.setCorreo("pedro@mail.com");

        assertAll("Validar datos del cliente con setters",
                () -> assertEquals("1100220022", cliente.getCedula()),
                () -> assertEquals("Pedro", cliente.getNombre()),
               // () -> assertEquals("García", cliente.getApellido()),
                () -> assertEquals("099888222", cliente.getTelefono()),
                () -> assertEquals("pedro@mail.com", cliente.getCorreo())
        );
    }
    @Test
    public void testClienteToString(){

        String str = cliente.toString();
        assertAll("Validar datos del cliente en toString",
                () -> assertTrue(str.contains("1100110011")),
                () -> assertTrue(str.contains("Juan")),
                //() -> assertTrue(str.contains("Herrera")),
                () -> assertTrue(str.contains("099888111")),
                () -> assertTrue(str.contains("juan@mail.com"))
        );
    }
}
