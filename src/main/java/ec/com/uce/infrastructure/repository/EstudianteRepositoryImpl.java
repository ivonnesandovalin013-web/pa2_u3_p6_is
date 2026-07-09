package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Estudiante2;
import ec.com.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class EstudianteRepositoryImpl implements EstudianteRepository{

    @Inject
    private EntityManager em;

    @Override
    public void crear(Estudiante2 estudiante) {
        this.em.persist(estudiante);
    }

    @Override
    public Estudiante2 buscar(Integer id) {
        return this.em.find(Estudiante2.class, id);
    }

    @Override
    public void actualizar(Estudiante2 estudiante) {
        this.em.merge(estudiante);
    }

    @Override
    public void eliminar(Integer id) {

        Estudiante2 estuBuscar = this.em.find(Estudiante2.class, id);

        if(estuBuscar!= null){
            this.em.remove(id);
        }else{
            System.out.println("Estudiante no encontrado");
        }
    }

}
