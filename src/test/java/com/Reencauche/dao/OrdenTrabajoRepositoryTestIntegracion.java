package com.Reencauche.dao;


import com.Reencauche.model.OrdenTrabajo;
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
public class OrdenTrabajoRepositoryTestIntegracion {

    @Autowired
    private OrdenTrabajoDAO ordenTrabajoDAO;

    @Test
    public void findAll() {
        List<OrdenTrabajo> ordenTrabajos = ordenTrabajoDAO.findAll();
        assertNotNull(ordenTrabajos);
        ordenTrabajos.forEach(System.out::println);
    }

    @Test
    public void findOne() {
        Optional<OrdenTrabajo> ordenTrabajo = ordenTrabajoDAO.findById(1);
        System.out.println(ordenTrabajo.toString());
    }

    @Test
    public void save(){
        OrdenTrabajo ordenTrabajo = new OrdenTrabajo(1,"25/11/2025",6,2,8,4);
        ordenTrabajo.setEstado(2);
        ordenTrabajo.setIdOrden(4);
    }

    @Test
    public void update(){
        Optional<OrdenTrabajo> ordenTrabajo =ordenTrabajoDAO.findById(1);
        ordenTrabajo.orElse(null).setIdOrden(1);
        ordenTrabajoDAO.save(ordenTrabajo.orElse(null));
    }

    @Test
    public void delete(){ ordenTrabajoDAO.deleteById(1); }

}
