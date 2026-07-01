package ec.com.uce.application.service;

import ec.com.uce.domain.model.Pago;
import ec.com.uce.infrastructure.repository.PagoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class PagoService {

    @Inject
    private PagoRepositoryImpl pagoRepositoryImpl;

    @MedirTiempo
    public void guardar(Pago pago) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Pago Service: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        System.out.println("Guardando pago de $" + pago.getMonto());
        this.pagoRepositoryImpl.persist(pago);
        System.out.println("Pago guardado con ID: " + pago.getId());
    }

    public Pago buscarPorId(Integer id) {
        return this.pagoRepositoryImpl.findById(id);
    }
}
