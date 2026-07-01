package ec.com.uce.application.service;

import ec.com.uce.domain.model.Cliente;
import ec.com.uce.infrastructure.repository.ClienteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ClienteService {

    @Inject
    private ClienteRepositoryImpl clienteRepositoryImpl;

    @MedirTiempo
    public void guardar(Cliente cliente) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Cliente Service: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        System.out.println("Guardando cliente: " + cliente.getNombre() + " " + cliente.getApellido());
        this.clienteRepositoryImpl.persist(cliente);
        System.out.println("Cliente guardado con ID: " + cliente.getId());
    }

    public Cliente buscarPorId(Integer id) {
        return this.clienteRepositoryImpl.findById(id);
    }
}