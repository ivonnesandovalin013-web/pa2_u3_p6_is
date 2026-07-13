package ec.com.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.PaqueteService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Paquete;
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

    public static class App implements QuarkusApplication {

        @Inject
        private PaqueteService paqueteService;

        @Override
        public int run(String... args) throws Exception {

            List<Paquete> lista = new ArrayList<>();

            for (int i = 0; i < 500000; i++) {
                Paquete p1 = new Paquete();

                p1.setPeso(20.1 + i);
                p1.setDimensiones(15.2 + i);
                p1.setTipoContenido("Fragil "+ i);
                p1.setEstado("En transito "+i);
                lista.add(p1);
            }

            //this.paqueteService.guardarListaPaquetes(lista);
            this.paqueteService.guardarListaPaquetesParalelo(lista);
            return 0;
        }

    }

}
