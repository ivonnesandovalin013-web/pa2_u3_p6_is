package ec.com.uce.application.service;

import ec.com.uce.domain.model.Habitacion;
import ec.com.uce.infrastructure.repository.HabitacionRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class HabitacionService {

    @Inject
    private HabitacionRepositoryImpl habitacionRepositoryImpl;

    @MedirTiempo
    public void guardar(Habitacion habitacion) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Habitacion Service: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        System.out.println("Guardando habitación: " + habitacion.getNumeroHabitacion());
        this.habitacionRepositoryImpl.persist(habitacion);
        System.out.println("Habitación guardada con ID: " + habitacion.getId());
    }

    public Habitacion buscarPorId(Integer id) {
        return this.habitacionRepositoryImpl.findById(id);
    }
}
