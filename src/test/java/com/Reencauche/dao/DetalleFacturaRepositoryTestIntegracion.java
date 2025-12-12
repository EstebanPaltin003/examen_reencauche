package com.Reencauche.dao;

import com.Reencauche.model.DetalleFactura;
import com.Reencauche.model.Factura;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import org.springframework.test.annotation.Rollback;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
@Rollback(false)
public class DetalleFacturaRepositoryTestIntegracion {

    @Autowired
    private DetalleFacturaDAO detalleFacturaDAO;

    @Autowired
    private FacturaDAO facturaDAO;

    private Factura crearFacturaBase() {
        Factura factura = new Factura();
        factura.setFecha("2025-01-01");
        factura.setTotal(50.0f);
        factura.setIdOrden(1);
        return facturaDAO.save(factura);
    }

    @Test
    public void testConstructorYGetters() {
        DetalleFactura detalle = new DetalleFactura();
        detalle.setIdFactura(10);
        detalle.setCantidad(2);
        detalle.setPrecio(5.0f);
        detalle.setSubtotal(10.0f);

        assertEquals(10, detalle.getIdFactura());
        assertEquals(2, detalle.getCantidad());
        assertEquals(5.0f, detalle.getPrecio());
        assertEquals(10.0f, detalle.getSubtotal());
    }

    @Test
    public void testSetters() {
        DetalleFactura detalle = new DetalleFactura();

        detalle.setIdFactura(20);
        detalle.setCantidad(3);
        detalle.setPrecio(7.0f);
        detalle.setSubtotal(21.0f);

        assertEquals(20, detalle.getIdFactura());
        assertEquals(3, detalle.getCantidad());
        assertEquals(7.0f, detalle.getPrecio());
        assertEquals(21.0f, detalle.getSubtotal());
    }

    @Test
    public void testSaveAndFind() {
        Factura factura = crearFacturaBase();

        DetalleFactura detalle = new DetalleFactura();
        detalle.setIdFactura(factura.getIdFactura());
        detalle.setCantidad(4);
        detalle.setPrecio(6.0f);
        detalle.setSubtotal(24.0f);

        detalle = detalleFacturaDAO.save(detalle);

        assertNotNull(detalle.getIdDetalle(), "El ID no fue generado");

        Optional<DetalleFactura> encontrado = detalleFacturaDAO.findById(detalle.getIdDetalle());

        assertTrue(encontrado.isPresent(), "El detalle no fue encontrado");
        assertEquals(4, encontrado.get().getCantidad());
    }

    @Test
    public void testUpdate() {
        Factura factura = crearFacturaBase();

        DetalleFactura detalle = new DetalleFactura();
    }

}