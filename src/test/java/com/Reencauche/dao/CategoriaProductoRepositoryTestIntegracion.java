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
public class CategoriaProductoRepositoryTestIntegracion {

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
        categoria.setNombre("Categoria Test");

        categoriaProductoDAO.save(categoria);
    }

    @Test
    public void update() {
        Optional<CategoriaProducto> categoriaOpt = categoriaProductoDAO.findById(1);

        if (categoriaOpt.isPresent()) {
            CategoriaProducto categoria = categoriaOpt.get();
            categoria.setNombre("Categoria Actualizada");

            categoriaProductoDAO.save(categoria);
        } else {
            System.out.println("No existe la categoria con ID 1");
        }
    }

    @Test
    public void delete() {

        // Crear categoría temporal
        CategoriaProducto categoria = new CategoriaProducto();
        categoria.setNombre("Categoria Temporal");
        categoria = categoriaProductoDAO.save(categoria);

        // Validar que se generó ID
        assertNotNull(categoria.getIdCategoria(),
                "No se generó un ID. Revisa la entidad o la tabla.");

        // Eliminar la categoría recién creada
        categoriaProductoDAO.deleteById(categoria.getIdCategoria());

        // Verificar que ya no exista
        Optional<CategoriaProducto> deleted =
                categoriaProductoDAO.findById(categoria.getIdCategoria());

        assertTrue(deleted.isEmpty(),
                "La categoría no fue eliminada correctamente.");
    }

}
