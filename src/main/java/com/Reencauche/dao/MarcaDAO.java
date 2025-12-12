package com.Reencauche.dao;

import com.Reencauche.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarcaDAO extends JpaRepository<Marca, Integer> {
}
