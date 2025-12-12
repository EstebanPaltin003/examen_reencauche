package com.Reencauche.Model;

import com.Reencauche.model.OrdenTrabajo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OrdenTrabajoTest {

    private OrdenTrabajo orden;

    @BeforeEach
    public void setup() {
        orden = new OrdenTrabajo(1, "2024-03-10", 5, 3, 2, 10, 1, "Sin observaciones");
    }

    @Test
    public void testOrdenTrabajoConstructor() {
        assertAll("Validar constructor OrdenTrabajo",
                () -> assertEquals(1, orden.getIdOrden()),
                () -> assertEquals("2024-03-10", orden.getFecha()),
                () -> assertEquals(5, orden.getIdCliente()),
                () -> assertEquals(3, orden.getIdObrero()),
                () -> assertEquals(2, orden.getIdServicio()),
                () -> assertEquals(10, orden.getIdLlanta()),
                () -> assertEquals(1, orden.getEstado()),
                () -> assertEquals("Sin observaciones", orden.getObservaciones())
        );
    }

    @Test
    public void testOrdenTrabajoSetters() {
        orden.setIdOrden(2);
        orden.setFecha("2024-05-01");
        orden.setIdCliente(7);
        orden.setIdObrero(4);
        orden.setIdServicio(3);
        orden.setIdLlanta(12);
        orden.setEstado(2);
        orden.setObservaciones("Requiere revisión");

        assertAll("Validar setters OrdenTrabajo",
                () -> assertEquals(2, orden.getIdOrden()),
                () -> assertEquals("2024-05-01", orden.getFecha()),
                () -> assertEquals(7, orden.getIdCliente()),
                () -> assertEquals(4, orden.getIdObrero()),
                () -> assertEquals(3, orden.getIdServicio()),
                () -> assertEquals(12, orden.getIdLlanta()),
                () -> assertEquals(2, orden.getEstado()),
                () -> assertEquals("Requiere revisión", orden.getObservaciones())
        );
    }

    @Test
    public void testOrdenTrabajoToString() {
        String str = orden.toString();

        assertAll("Validar toString OrdenTrabajo",
                () -> assertTrue(str.contains("1")),
                () -> assertTrue(str.contains("2024-03-10")),
                () -> assertTrue(str.contains("5")),
                () -> assertTrue(str.contains("Sin observaciones"))
        );
    }
}