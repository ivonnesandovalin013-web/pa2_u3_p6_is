package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.domain.model.Paquete;
import ec.com.uce.infrastructure.repository.PaqueteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class PaqueteService {

    @Inject
    private PaqueteRepositoryImpl paqueteRepositoryImpl;

    public void guardar(Paquete paquete){

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Reporte Service: " + nombreHilo );
        System.out.println("ID: "+Thread.currentThread().threadId());

        /*try {
            Thread.sleep(200);
        } catch (Exception e) {
           
        }*/

        this.paqueteRepositoryImpl.persist(paquete);

    }

    @Auditar
    public void guardarListaPaquetes(List<Paquete> lista){
        for(Paquete p : lista){
            this.guardar(p);
        }
    }

    @Auditar
    public void guardarListaPaquetesParalelo(List<Paquete> lista){
        lista.parallelStream().forEach(paqueteRepositoryImpl->{
            this.guardar(paqueteRepositoryImpl);
        });
    }


}
