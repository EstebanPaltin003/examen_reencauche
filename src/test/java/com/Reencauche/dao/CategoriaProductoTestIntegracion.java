package com.Reencauche.dao;

import com.Reencauche.model.CategoriaProducto;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.annotation.Rollback;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
@Rollback(value = false)
public class CategoriaProductoTestIntegracion {

    @Autowired
    private CategoriaProductoDAO categoriaProductoDAO;

    @Test
    public void findAll() {
        List<CategoriaProducto> categorias = categoriaProductoDAO.findAll();
        categorias.forEach(System.out::println);
    }

    @Test
    public void findOne() {
        Optional<CategoriaProducto> categoria = categoriaProductoDAO.findById(1);
        System.out.println(categoria.orElse(null));
    }

    @Test
    public void save() {
        CategoriaProducto categoria = new CategoriaProducto();
        categoria.setNombre("Categoría de Prueba");
        categoriaProductoDAO.save(categoria);
    }

    @Test
    public void update() {
        Optional<CategoriaProducto> categoria = categoriaProductoDAO.findById(1);

        if (categoria.isPresent()) {
            categoria.get().setNombre("Categoría Actualizada");
            categoriaProductoDAO.save(categoria.get());
        } else {
            System.out.println("No existe la categoría con ID 1");
        }
    }
    @Test
    public void delete() {

        // Crear una categoría temporal para asegurar que existe un ID válido
        CategoriaProducto categoria = new CategoriaProducto();
        categoria.setNombre("Categoria Temporal Delete");
        categoria = categoriaProductoDAO.save(categoria);

        // Validar que el ID se generó
        assertNotNull(categoria.getIdCategoria(), "No se generó el ID");

        Integer id = categoria.getIdCategoria();

        // Borrar por ID real
        categoriaProductoDAO.deleteById(id);

        // Verificar que fue eliminado
        Optional<CategoriaProducto> resultado = categoriaProductoDAO.findById(id);
        assertTrue(resultado.isEmpty(), "La categoría no fue eliminada");
    }

}
