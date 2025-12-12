package com.Reencauche.Model;

import com.Reencauche.model.Empleado;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoTest {

    private Empleado empleado;

    @BeforeEach
    public void setup() {
        empleado = new Empleado(
                1,
                1,
                "Carlos Muñoz",
                "099111111",
                "carlos@taller.com",
                "2023-01-10"
        );
    }

    @Test
    public void testEmpleadoNotNull() {
        assertNotNull(empleado);
    }

    @Test
    public void testGetters() {
        assertEquals(1, empleado.getIdEmpleado());
        assertEquals(1, empleado.getIdRol());
        assertEquals("Carlos Muñoz", empleado.getNombre());
        assertEquals("099111111", empleado.getTelefono());
        assertEquals("carlos@taller.com", empleado.getCorreo());
        assertEquals("2023-01-10", empleado.getFechaIngreso());
    }

    @Test
    public void testSetters() {
        empleado.setNombre("Juan Pérez");
        empleado.setTelefono("099222222");

        assertEquals("Juan Pérez", empleado.getNombre());
        assertEquals("099222222", empleado.getTelefono());
    }

    @Test
    public void testToString() {
        String texto = empleado.toString();
        assertTrue(texto.contains("Carlos Muñoz"));
        assertTrue(texto.contains("099111111"));
        assertTrue(texto.contains("2023-01-10"));
    }
}
