package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.FacturaServiceCompletableFuture;
import ec.com.uce.application.service.FacturaServiceParalelo;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.application.service.ReservaService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.domain.model.Reserva;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication{

        @Inject
        private FacturaServiceCompletableFuture completableFuture;

        @Override
        public int run(String... args) throws Exception {

             String nombreHilo = Thread.currentThread().getName();
            System.out.println("nombre del hilo Main: " + nombreHilo );
            System.out.println("ID: "+Thread.currentThread().threadId());
            Factura factura1 = new Factura();
            factura1.setFecha(LocalDate.of(2026, 07, 3));
            factura1.setNumero("0001-004");
            factura1.setRuc("1368978590001");

            this.completableFuture.guardar(factura1);

           return 0;
        }

    }

}
