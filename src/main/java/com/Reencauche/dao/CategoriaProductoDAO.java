package com.Reencauche.dao;

import com.Reencauche.model.CategoriaProducto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaProductoDAO extends JpaRepository<CategoriaProducto, Integer> {
}
