package com.Reencauche.dao;

import com.Reencauche.model.DetalleOrden;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetalleOrdenDAO extends JpaRepository<DetalleOrden, Integer> {
}
