package com.Reencauche.dao;

import com.Reencauche.model.Marca;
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

public class MarcaRepositoryTestIntegracion {

    @Autowired
    private MarcaDAO marcaDAO;

    @Test
    public void findAll(){
        List<Marca> marcas = marcaDAO.findAll();
        assertNotNull(marcas);
        marcas.forEach(System.out::println);
    }

    @Test
    public void findOne() {
        Optional<Marca> marca = marcaDAO.findById(1);
        System.out.println(marca.toString());
    }

    @Test
    public void save() {
        Marca marca = new Marca(4,"ACME");
        marca.setIdMarca(2);
        marca.setNombre("ACME2");
    }

    @Test
    public void update() {
        Optional<Marca> marca = marcaDAO.findById(1);
        marca.orElse(null).setNombre("ACME2");
        marcaDAO.save(marca.orElse(null));
    }

    @Test
    public void delete() { marcaDAO.deleteById(1); }
}
