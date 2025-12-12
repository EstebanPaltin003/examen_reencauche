package com.Reencauche.dao;

import com.Reencauche.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicioDAO extends JpaRepository<Servicio, Integer> {
}
