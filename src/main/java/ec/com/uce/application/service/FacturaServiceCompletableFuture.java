package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.CompletableFuture;

import org.glassfish.jaxb.runtime.v2.schemagen.xmlschema.ComplexExtension;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaServiceCompletableFuture {
    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;
    @MedirTiempo
    public void guardar(Factura factura){
       
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Factura Service: " + nombreHilo );
        System.out.println("ID: "+Thread.currentThread().threadId());

        this.facturaRepositoryImpl.persist(factura);

        Reporte reporte = new Reporte();
        reporte.setNombre("Reparaciones");
        reporte.setEstado("Urgente");
        reporte.setFechaGeneracion(LocalDate.of(2000, 8, 03));

        CompletableFuture<Void> completableReporte = CompletableFuture
            .runAsync(()->this.reporteService.guardar(reporte));
        

        Mail mail = new Mail();
        mail.setDestinatario("naye@gmail.com");
        mail.setAsusnto("Solicitud de arriendo");
        mail.setFechaEnvio(LocalDate.of(2025, 8, 6));

        CompletableFuture<Void> completableMail = CompletableFuture
        .runAsync(()->this.mailService.guardar(mail));

        CompletableFuture.allOf(completableReporte,completableMail).join();
        

    }
}
