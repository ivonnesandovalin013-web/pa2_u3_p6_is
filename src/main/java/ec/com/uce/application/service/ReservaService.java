package ec.com.uce.application.service;

import java.time.LocalDate;

import ec.com.uce.domain.model.Cliente;
import ec.com.uce.domain.model.Habitacion;
import ec.com.uce.domain.model.Pago;
import ec.com.uce.domain.model.Reserva;
import ec.com.uce.domain.model.ServicioAdicional;
import ec.com.uce.infrastructure.repository.ReservaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ReservaService {

    @Inject
    private ReservaRepositoryImpl reservaRepositoryImpl;

    @Inject
    private HabitacionService habitacionService;

    @Inject
    private ClienteService clienteService;

    @Inject
    private PagoService pagoService;

    @Inject
    private ServicioService servicioService;

    @MedirTiempo
    public void guardar(Reserva reserva) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Reserva Service: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        this.reservaRepositoryImpl.persist(reserva);
        System.out.println("1. Reserva guardada con ID: " + reserva.getId());

        Habitacion habitacion = new Habitacion();
        habitacion.setNumeroHabitacion("301");
        habitacion.setTipo("Suite");
        habitacion.setPrecioPorNoche(250.0);
        habitacion.setEstado("RESERVADA");
        this.habitacionService.guardar(habitacion);

        Cliente cliente = new Cliente();
        cliente.setNombre("María");
        cliente.setApellido("González");
        cliente.setEmail("maria@gmail.com");
        cliente.setTelefono("600123456");
        this.clienteService.guardar(cliente);

        Pago pago = new Pago();
        pago.setMonto(375.0); 
        pago.setFechaPago(LocalDate.now());
        pago.setMetodoPago("TARJETA");
        this.pagoService.guardar(pago);

        ServicioAdicional servicio1 = new ServicioAdicional();
        servicio1.setNombre("SPA");
        servicio1.setPrecio(80.0);
        this.servicioService.guardar(servicio1);

        ServicioAdicional servicio2 = new ServicioAdicional();
        servicio2.setNombre("Restaurante");
        servicio2.setPrecio(120.0);
        this.servicioService.guardar(servicio2);

        ServicioAdicional servicio3 = new ServicioAdicional();
        servicio3.setNombre("Lavandería");
        servicio3.setPrecio(45.0);
        this.servicioService.guardar(servicio3);

        reserva.setEstado("CONFIRMADA");
        this.reservaRepositoryImpl.persist(reserva);
        System.out.println("Reserva confirmada");
    }

    
    public Reserva buscarPorId(Integer id) {
        return this.reservaRepositoryImpl.findById(id);
    }
}
