package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ReporteService {

    @Inject 
    private ReporteRepositoryImpl reporteRepositoryImpl;

    @MedirTiempo
    public void guardar(Reporte reporte){

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Reporte Service: " + nombreHilo );
        System.out.println("ID: "+Thread.currentThread().threadId());
        //reporte.persist(); //se podria omitir pero siempre vamos a usar una capa repository. 
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
           
        }
        
        this.reporteRepositoryImpl.persist(reporte);
    }
    @Auditar
    public void guardarListaDeReportes(List<Reporte> lista){
        for(Reporte p : lista){
            this.guardar(p);
        }
        
    }

    public Reporte buscarPorId(Integer id){

        //return Reporte.findById(id);
       return this.reporteRepositoryImpl.findById(id);//Ahora ya usamos el findById para buscarlo por id
    }

}
