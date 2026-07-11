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

    //@MedirTiempo
    public void guardar(Reporte reporte){

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Reporte Service: " + nombreHilo );
        System.out.println("ID: "+Thread.currentThread().threadId());
        //reporte.persist(); //se podria omitir pero siempre vamos a usar una capa repository. 
        /*try {
            Thread.sleep(2000);
        } catch (Exception e) {
           
        }*/
        
        this.reporteRepositoryImpl.persist(reporte);
    }
    @Auditar
    public void guardarListaDeReportes(List<Reporte> lista){
        for(Reporte p : lista){
            this.guardar(p);
        }
        
    }

    @Auditar
    public void guardarListaDeReportesParalelo(List<Reporte> lista){

        /*for(Reporte rep: lista){
            //programo lo que quiero hacer con este item de la lista
        }*/

        lista.parallelStream().forEach(reporte ->{
            //Aqui programo toda la logica que quiero que se aplique a cada iten de la lista
            this.guardar(reporte);
        });
    }

    public Reporte buscarPorId(Integer id){

        //return Reporte.findById(id);
       return this.reporteRepositoryImpl.findById(id);//Ahora ya usamos el findById para buscarlo por id
    }

}
