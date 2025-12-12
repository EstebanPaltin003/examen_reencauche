package com.Reencauche.dao;

import com.Reencauche.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoDAO extends JpaRepository <Empleado, Integer> {
}
