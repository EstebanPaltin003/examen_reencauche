package com.Reencauche.dao;

import com.Reencauche.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteDAO extends JpaRepository<Cliente, Integer> {

    static Optional<Cliente> findByID(int i) {

        return null;
    }
}
