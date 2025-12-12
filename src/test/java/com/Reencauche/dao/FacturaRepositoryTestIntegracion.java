package com.Reencauche.dao;

import com.Reencauche.model.Factura;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.annotation.Rollback;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
@Rollback(value = false)
public class FacturaRepositoryTestIntegracion {

    @Autowired
    private FacturaDAO facturaDAO;

    @Test
    public void findAll() {
        List<Factura> facturas = facturaDAO.findAll();
        assertNotNull(facturas);
        facturas.forEach(System.out::println);
    }

    @Test
    public void findOne() {
        Optional<Factura> factura = facturaDAO.findById(1);
        System.out.println(factura.toString());
    }

    @Test
    public void save(){
        Factura factura = new Factura();
        factura.setIdFactura(12);
        factura.setTotal(175);
    }

    @Test
    public void update(){
        Optional<Factura> factura = facturaDAO.findById(1);
        factura.orElse(null).setIdFactura(4);
        facturaDAO.save(factura.orElse(null));
    }

    @Test
    public void delete(){ facturaDAO.deleteById(1); }



}
