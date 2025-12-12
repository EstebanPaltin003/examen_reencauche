package com.Reencauche.dao;

import com.Reencauche.model.DetalleFactura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetalleFacturaDAO extends JpaRepository <DetalleFactura, Integer> {
}
