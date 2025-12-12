package com.Reencauche.Model;

import com.Reencauche.model.Servicio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ServicioTest {

    private Servicio servicio;

    @BeforeEach
    public void setup() {
        servicio = new Servicio(1, "Alineación", 25.50);
    }

    @Test
    public void testServicioConstructor() {
        assertAll("Validar constructor Servicio",
                () -> assertEquals(1, servicio.getIdServicio()),
                () -> assertEquals("Alineación", servicio.getNombre()),
                () -> assertEquals(25.50, servicio.getPrecio())
        );
    }

    @Test
    public void testServicioSetters() {
        servicio.setIdServicio(2);
        servicio.setNombre("Balanceo");
        servicio.setPrecio(18.75);

        assertAll("Validar setters Servicio",
                () -> assertEquals(2, servicio.getIdServicio()),
                () -> assertEquals("Balanceo", servicio.getNombre()),
                () -> assertEquals(18.75, servicio.getPrecio())
        );
    }

    @Test
    public void testServicioToString() {
        String str = servicio.toString();

        assertAll("Validar toString Servicio",
                () -> assertTrue(str.contains("1")),
                () -> assertTrue(str.contains("Alineación")),
                () -> assertTrue(str.contains("25.5"))
        );
    }
}
