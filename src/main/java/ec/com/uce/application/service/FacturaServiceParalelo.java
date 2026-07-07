package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaServiceParalelo {

    //instanciacion de clases
    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private ReporteServiceTarea reporteServiceTarea;

    @Inject
    private MailServiceTarea mailServiceTarea;

     @MedirTiempo
    public void guardar(Factura factura){
        //factura.persist(); //se podria omitir pero siempre vamos a usar una capa repository. 
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Factura Service: " + nombreHilo );
        System.out.println("ID: "+Thread.currentThread().threadId());
        this.facturaRepositoryImpl.persist(factura);
        
        //La clase que orquesta los metodos es FacturaService, desde aqui se ejecutan en paralelo

        ExecutorService executorService = Executors.newFixedThreadPool(2); //Se crea un pool de hilos, se le indica cuantos hilos va a tener, en este caso 2 hilos.

        Reporte reporte = new Reporte();
        reporte.setNombre("Reparaciones");
        reporte.setEstado("Urgente");
        reporte.setFechaGeneracion(LocalDate.of(2000, 8, 03));
        this.reporteServiceTarea.setReporte(reporte);
        //Para ejecutar usamos la clase que creamos para ejecutar la tarea
        //ReporteServiceTarea reporteTarea = new ReporteServiceTarea(reporte);
        Future<?> reporteFuture = executorService.submit(reporteServiceTarea);

        Mail mail = new Mail();
        mail.setDestinatario("naye@gmail.com");
        mail.setAsusnto("Solicitud de arriendo");
        mail.setFechaEnvio(LocalDate.of(2025, 8, 6));
        //Para ejecutar usamos la clase que creamos para ejecutar la tarea
        this.mailServiceTarea.setMail(mail);
        Future<?> mailFuture = executorService.submit(mailServiceTarea);

        try {
            reporteFuture.get();
            mailFuture.get();
        } catch (Exception e) {
            
        }
        
        //Cerramos el proceso de ejecución, para indicar que no voy a enviar mas tareas. 
        executorService.shutdown();
        //cuanto tiempo tarde el guardar reporte y guardar mail mediante interceptor

    }

}
