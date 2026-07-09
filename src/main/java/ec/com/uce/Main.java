package ec.com.uce;


import ec.com.uce.application.service.EstudianteService;

import ec.com.uce.domain.model.Estudiante2;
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
        private EstudianteService estudianteService;


        @Override
        public int run(String... args) throws Exception {

         Estudiante2 estudiante2 = new Estudiante2();

         estudiante2.setNombre("Ivonne Sandovalin");
         estudiante2.setEdad(24);
         this.estudianteService.guardar(estudiante2);

         Estudiante2 estudiante3 = new Estudiante2();

         estudiante3.setNombre("Naye Sandovalin");
         estudiante3.setEdad(23);
         this.estudianteService.guardar(estudiante3);

         //Actualizar

         Estudiante2 buscarEstudiante = this.estudianteService.buscar(2);

         if(buscarEstudiante!= null){
            buscarEstudiante.setEdad(20);
            this.estudianteService.actualizar(buscarEstudiante);
         }

         //eliminar
            this.estudianteService.eliminar(1);
           return 0;
        }

    }

}
