package ec.com.uce.application.service;

import ec.com.uce.domain.model.ServicioAdicional;
import ec.com.uce.infrastructure.repository.ServicioAdicionalRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ServicioService {

    @Inject
    private ServicioAdicionalRepositoryImpl servicioRepositoryImpl;

    @MedirTiempo
    public void guardar(ServicioAdicional servicio) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Servicio Service: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        System.out.println("Guardando servicio adicional: " + servicio.getNombre() + " ($" + servicio.getPrecio() + ")");
        this.servicioRepositoryImpl.persist(servicio);
        System.out.println("Servicio guardado con ID: " + servicio.getId());
    }

    public ServicioAdicional buscarPorId(Integer id) {
        return this.servicioRepositoryImpl.findById(id);
    }
}
