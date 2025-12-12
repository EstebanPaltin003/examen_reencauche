package com.Reencauche.dao;

import com.Reencauche.model.DetalleOrden;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.annotation.Rollback;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;

//@Entity
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
@Rollback

public class DetalleOrdenRepositoryTestIntegracion {

    @Autowired
    private DetalleOrdenDAO detalleOrdenDAO;

    @Test
    public void findAll(){
        List<DetalleOrden> detalleOrdenes = detalleOrdenDAO.findAll();
        assertNotNull(detalleOrdenes);
        detalleOrdenes.forEach(System.out::println);
    }

    @Test
    public void findOne() {
        Optional<DetalleOrden> detalleOrden = detalleOrdenDAO.findById(1);
        System.out.println(detalleOrden.toString());
    }

    @Test
    public void save() {
        DetalleOrden detalleOrden = new DetalleOrden(1,4,3,1,5,140,160);
        detalleOrden.setIdOrden(2);
        detalleOrden.setCantidad(8);

        DetalleOrden guardado = detalleOrdenDAO.save(detalleOrden);
        assertNotNull(guardado);
    }

    @Test
    public void update() {
        Optional<DetalleOrden> detalleOrden = detalleOrdenDAO.findById(1);
        detalleOrden.orElse(null).setCantidad(8);
        detalleOrdenDAO.save(detalleOrden.orElse(null));
    }

    @Test
    public void delete() { detalleOrdenDAO.deleteById(1); }
}
