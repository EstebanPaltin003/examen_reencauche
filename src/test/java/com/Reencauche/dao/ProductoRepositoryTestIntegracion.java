package com.Reencauche.dao;

import com.Reencauche.model.Producto;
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

public class ProductoRepositoryTestIntegracion {

    @Autowired
    private ProductoDAO productoDAO;

    @Test
    public void findAll(){
        List<Producto> productos = productoDAO.findAll();
        assertNotNull(productos);
        productos.forEach(System.out::println);
    }

    @Test
    public void findOne() {
        Optional<Producto> producto = productoDAO.findById(1);
        System.out.println(producto.toString());
    }

    @Test
    public void save() {
        Producto producto = new Producto(1,4,9,7,"Pirelli",15,5);
        producto.setIdProducto(5);
        producto.setNombre("Pirelli2");
    }

    @Test
    public void update() {
        Optional<Producto> producto = productoDAO.findById(1);
        producto.orElse(null).setNombre("Producto Editado");
        productoDAO.save(producto.orElse(null));
    }

    @Test
    public void delete() { productoDAO.deleteById(1); }
}
