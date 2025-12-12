package com.Reencauche.dao;

import com.Reencauche.model.Empleado;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.annotation.Rollback;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
@Rollback(value = false)
public class EmpleadoRepositoryTestIntegracion {

    @Autowired
    private EmpleadoDAO empleadoDAO;

    @Test
    public void findAll() {
        List<Empleado> empleados = empleadoDAO.findAll();
        assertNotNull(empleados);
        System.out.println("Empleados encontrados: " + empleados.size());
    }

    @Test
    public void findOne() {
        Optional<Empleado> empleado = empleadoDAO.findById(1);
        if (empleado.isPresent()) {
            System.out.println("Empleado encontrado: " + empleado.get());
        } else {
            System.out.println("Empleado no encontrado");
        }
    }

    @Test
    public void save() {
        Empleado empleado = new Empleado(3,1,"Rodolfo", "0999999999","correoderodolfo@correo.com","15-12-2025");
        empleado.setIdEmpleado(3);
        empleado.setNombre("Rodolfo");
        empleado.setTelefono("0999999999");
        empleado.setCorreo("correoderodolfo@correo.com");
        empleado.setFechaIngreso("15-12-2025");

        empleadoDAO.save(empleado);
        System.out.println("Empleado guardado: " + empleado);
    }

    @Test
    public void update() {
        Optional<Empleado> optionalEmpleado = empleadoDAO.findById(1);
        if (optionalEmpleado.isPresent()) {
            Empleado empleado = optionalEmpleado.get();
            empleado.setNombre("Empleado Editado");
            empleadoDAO.save(empleado);
            System.out.println("Empleado actualizado: " + empleado);
        } else {
            System.out.println("Empleado a actualizar no encontrado");
        }
    }

    @Test
    public void delete() {
        empleadoDAO.deleteById(1);
        System.out.println("Empleado eliminado con ID 1");
    }
}
