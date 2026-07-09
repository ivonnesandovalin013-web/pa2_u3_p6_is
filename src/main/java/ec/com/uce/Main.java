package ec.com.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.EstudianteService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Estudiante2;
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
        private ReporteService reporte;

        @Override
        public int run(String... args) throws Exception {

            List<Reporte> lista = new ArrayList<>();

            for (int i = 0; i < 10; i++) {
                Reporte r1 = new Reporte();

                r1.setNombre("Archivo"+ i);
                r1.setEstado("Urgente"+i);
                r1.setFechaGeneracion(LocalDate.of(2025, 8, 2));
                lista.add(r1);
            }

            this.reporte.guardarListaDeReportes(lista);
            return 0;
        }

    }

}
