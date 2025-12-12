package com.Reencauche.Model;

import com.Reencauche.model.Factura;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FacturaTest {

    private Factura factura;

    @BeforeEach
    public void setup() {
        factura = new Factura();
    }

    @Test
    public void testFacturaConstructor() {
        assertAll("Validar constructor Factura",
                () -> assertEquals(1, factura.getIdFactura()),
                () -> assertEquals(1001, factura.getNumFactura()),
                () -> assertEquals("2024-01-10", factura.getFecha()),
                () -> assertEquals(5, factura.getIdCliente()),
                () -> assertEquals(2, factura.getIdVendedor()),
                () -> assertEquals(150.75f, factura.getTotal())
        );
    }

    @Test
    public void testFacturaSetters() {
        factura.setIdFactura(2);
        factura.setNumFactura(2002);
        factura.setFecha("2024-02-15");
        factura.setIdCliente(10);
        factura.setIdVendedor(3);
        factura.setTotal(300.50f);

        assertAll("Validar setters Factura",
                () -> assertEquals(2, factura.getIdFactura()),
                () -> assertEquals(2002, factura.getNumFactura()),
                () -> assertEquals("2024-02-15", factura.getFecha()),
                () -> assertEquals(10, factura.getIdCliente()),
                () -> assertEquals(3, factura.getIdVendedor()),
                () -> assertEquals(300.50f, factura.getTotal())
        );
    }

    @Test
    public void testFacturaToString() {
        String str = factura.toString();

        assertAll("Validar toString Factura",
                () -> assertTrue(str.contains("1")),
                () -> assertTrue(str.contains("1001")),
                () -> assertTrue(str.contains("2024-01-10")),
                () -> assertTrue(str.contains("150.75"))
        );
    }
}