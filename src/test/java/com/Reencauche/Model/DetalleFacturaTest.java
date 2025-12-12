package com.Reencauche.Model;

import com.Reencauche.model.DetalleFactura;
import com.Reencauche.model.Factura;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DetalleFacturaTest {

    private DetalleFactura detalle;
    private Factura factura;

    @BeforeEach
    public void setup() {
        // Asumo que Factura tiene setters: setIdFactura(Integer), setIdOrden(Integer), setFecha(String), setTotal(float)
        factura = new Factura();
        factura.setIdFactura(1);
        factura.setIdOrden(1);
        factura.setFecha("2025-01-11");
        factura.setTotal(112.0f);

        detalle = new DetalleFactura();
        detalle.setIdDetalle(1);
        detalle.setFactura(factura);               // Asume: DetalleFactura tiene atributo Factura factura con getter/setter
        detalle.setDescripcion("Cambio de llanta");
        detalle.setCantidad(2);
        detalle.setPrecio(15.0f);
        detalle.setSubtotal(30.0f);
    }

    @Test
    public void testDetalleConstructor() {
        DetalleFactura df = new DetalleFactura();
        df.setIdDetalle(1);
        df.setDescripcion("Cambio de aceite");
        df.setCantidad(1);
        df.setPrecio(10.0f);
        df.setSubtotal(10.0f);

        assertAll("Validar constructor DetalleFactura",
                () -> assertEquals(1, df.getIdDetalle()),
                () -> assertEquals("Cambio de aceite", df.getDescripcion()),
                () -> assertEquals(1, df.getCantidad()),
                () -> assertEquals(10.0f, df.getSubtotal())
        );
    }

    @Test
    public void testSetters() {
        // Modificamos el detalle creado en setup
        detalle.setIdDetalle(2);
        detalle.setDescripcion("Alineación");    // CORRECCIÓN: setDescripcion en lugar de setIdDetalle con String
        detalle.setCantidad(3);
        detalle.setPrecio(8.0f);
        detalle.setSubtotal(24.0f);

        assertAll("Validar setters DetalleFactura",
                () -> assertEquals(2, detalle.getIdDetalle()),
                () -> assertEquals("Alineación", detalle.getDescripcion()),
                () -> assertEquals(3, detalle.getCantidad()),
                () -> assertEquals(24.0f, detalle.getSubtotal())
        );
    }

    @Test
    public void testToString() {
        String str = detalle.toString();

        assertAll("Validar toString DetalleFactura",
                () -> assertTrue(str.contains("1")),                    // idDetalle
                () -> assertTrue(str.contains("Cambio de llanta")),    // descripcion
                () -> assertTrue(str.contains("2")),                    // cantidad
                () -> assertTrue(str.contains("30.0"))                  // subtotal/texto
        );
    }
}
