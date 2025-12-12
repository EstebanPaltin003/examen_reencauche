package com.Reencauche.dao;

import com.Reencauche.model.DetalleOrden;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.annotation.Rollback;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
@Rollback

public class DetalleOrdenTestIntegracion {

    @Autowired
    private DetalleOrdenDAO detalleOrdenDAO;

    private DetalleOrden detalleOrden(){
        DetalleOrden detalleOrden = new DetalleOrden(1,4,5,9,4,20,80);
        detalleOrden.setCantidad(5);
        detalleOrden.setIdDetalle(6);
        detalleOrden.setCantidad(4);
        return detalleOrdenDAO.save(detalleOrden);
    }

    @Test
    public void testConstructorYGetters() {
        DetalleOrden detalle = new DetalleOrden(1,4,6,8,4,25,100);
        detalle.setCantidad(2);
        detalle.setIdOrden(1);
        detalle.setPrecio(1);

        assertEquals(1, detalle.getIdDetalle());
        assertEquals(1, detalle.getIdOrden());
        assertEquals(1, detalle.getPrecio());
    }

    @Test
    public void testSetters() {
        DetalleOrden detalle = new DetalleOrden(1,2,5,8,9,45,120);

        detalle.setPrecio(20);
        detalle.setIdOrden(4);
        detalle.setCantidad(5);
        detalle.setIdDetalle(4);
        detalle.setSubtotal(120);

        assertEquals(20, detalle.getPrecio());
        assertEquals(4, detalle.getIdOrden());
        assertEquals(5, detalle.getCantidad());
        assertEquals(4, detalle.getIdDetalle());
        assertEquals(120, detalle.getSubtotal());
    }

    @Test
    public void testSaveAndFind() {
        DetalleOrden detalle = new DetalleOrden(1, 4,5,8,9,45,120);

        detalle.setIdOrden(6);
        detalle.setSubtotal(150);
        detalle.setCantidad(5);

        detalle = detalleOrdenDAO.save(detalle);

        assertNotNull(detalle.getIdDetalle(), "ID no generado");

        Optional<DetalleOrden> encontrado = detalleOrdenDAO.findById(detalle.getIdDetalle());
        assertEquals(4, encontrado.get().getCantidad());
    }

    @Test
    public void testUpdate() {
        DetalleOrden detalleOrden = new DetalleOrden(1,6,5,8,9,45,120);
    }


}
