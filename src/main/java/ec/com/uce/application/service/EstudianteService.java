package ec.com.uce.application.service;

import ec.com.uce.domain.model.Estudiante2;
import ec.com.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;

    @Archivo
    public void guardar(Estudiante2 estudiante){
        this.estudianteRepository.crear(estudiante);
    }
    @Auditar
    public Estudiante2 buscar(Integer id){
        return this.estudianteRepository.buscar(id);
    }
    @Auditar
    public void actualizar(Estudiante2 estudiante){
        this.estudianteRepository.actualizar(estudiante);
    }
    @Auditar
    public void eliminar(Integer id){
        this.estudianteRepository.eliminar(id);
    }


}
