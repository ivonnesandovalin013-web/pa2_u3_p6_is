package ec.com.uce.domain.repository;

import ec.com.uce.domain.model.Estudiante2;

public interface EstudianteRepository {

    public void crear(Estudiante2 estudiante);
    public Estudiante2 buscar(Integer id);
    public void actualizar(Estudiante2 estudiante);
    public void eliminar(Integer id);


}
