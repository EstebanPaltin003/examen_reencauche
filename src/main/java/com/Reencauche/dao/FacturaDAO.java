package com.Reencauche.dao;

import com.Reencauche.model.Factura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacturaDAO extends JpaRepository<Factura, Integer> {
}
