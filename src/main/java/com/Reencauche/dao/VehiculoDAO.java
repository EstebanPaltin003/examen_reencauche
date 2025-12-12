package com.Reencauche.dao;

import com.Reencauche.model.Vehiculo;
import org.hibernate.id.IntegralDataTypeHolder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehiculoDAO extends JpaRepository<Vehiculo, Integer> {
}
