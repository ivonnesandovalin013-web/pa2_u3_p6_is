package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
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
        private MailService mailService;
        @Inject
        private ReporteService reporteService;

        @Override
        public int run(String... args) throws Exception {
            System.out.println("Prueba de nuevo proyecto");
            Mail mail = new Mail();
            mail.setDestinatario("nayely@gmail.com");
            mail.setAsusnto("Holaaa");
            mail.setFechaEnvio(LocalDate.of(2020, 05, 02));

            this.mailService.guardar(mail);

            Mail mailB = this.mailService.buscarPorId(1);
            System.out.println(mailB.getDestinatario());

            Reporte reporte = new Reporte();
            reporte.setNombre("Reporte_Anomalias");
            reporte.setEstado("Urgente");
            reporte.setFechaGeneracion(LocalDate.of(2025, 10, 1));
            this.reporteService.guardar(reporte);

            Reporte reporteB = this.reporteService.buscarPorId(1);
            System.out.println(reporteB.getNombre());

           return 0;
        }

    }

}
