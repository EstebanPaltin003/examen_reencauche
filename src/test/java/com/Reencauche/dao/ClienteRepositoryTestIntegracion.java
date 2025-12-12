package com.Reencauche.dao;

import com.Reencauche.model.Cliente;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import org.springframework.test.annotation.Rollback;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
@Rollback(value = false)
public class ClienteRepositoryTestIntegracion {

    @Autowired
    private ClienteDAO clienteDAO;

    @Test
    public void findAll() {
        List<Cliente> clientes = clienteDAO.findAll();
        clientes.forEach(System.out::println);
    }

    @Test
    public void findOne() {
        Optional<Cliente> cliente = clienteDAO.findById(1);
        System.out.println(cliente.orElse(null));
    }

    @Test
    public void save() {
        Cliente cliente = new Cliente();
        cliente.setNombre("Cliente Prueba");
       // cliente.setApellido("Apellido Prueba");
        cliente.setTelefono("0999999999");
        cliente.setCorreo("cliente@test.com");

        clienteDAO.save(cliente);
    }

    @Test
    public void update() {
        Optional<Cliente> clienteOpt = clienteDAO.findById(1);

        if (clienteOpt.isPresent()) {
            Cliente cliente = clienteOpt.get();
            cliente.setNombre("Cliente Actualizado");
            clienteDAO.save(cliente);
        } else {
            System.out.println("No existe el cliente con ID 1");
        }
    }

    @Test
    public void delete() {
        // Crear un cliente para asegurar que existe un ID válido
        Cliente cliente = new Cliente();
        cliente.setNombre("Cliente Temporal Delete");
       // cliente.setApellido("Apellido Temporal");
        cliente.setTelefono("0888888888");
        cliente.setCorreo("temp@correo.com");

        cliente = clienteDAO.save(cliente);

        // Validar que el ID se generó
        assertNotNull(cliente.getIdCliente(), "No se generó el ID");

        Integer id = cliente.getIdCliente();

        // Borrar por ese ID
        clienteDAO.deleteById(id);

        // Verificar que fue eliminado
        Optional<Cliente> eliminado = clienteDAO.findById(id);
        assertTrue(eliminado.isEmpty(), "El cliente no fue eliminado");
    }
}
