package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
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
        private ReservaService reservaService;

        @Override
        public int run(String... args) throws Exception {

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("nombre del hilo Main: " + nombreHilo );
            System.out.println("ID: "+Thread.currentThread().threadId());
            Reserva reserva = new Reserva();
            reserva.setCodigoReserva("RES-001");
            reserva.setFechaReserva(LocalDate.now().plusDays(5));
            reserva.setFechaCheckIn(LocalDate.now().plusDays(5));
            reserva.setFechaCheckOut(LocalDate.now().plusDays(10));
            reserva.setEstado("PENDIENTE");
            reserva.setMontoTotal(1250.0);

            this.reservaService.guardar(reserva);

           return 0;
        }

    }

}
