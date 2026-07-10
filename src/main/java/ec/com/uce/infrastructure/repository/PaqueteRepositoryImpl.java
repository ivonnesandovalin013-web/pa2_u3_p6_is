package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Paquete;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class PaqueteRepositoryImpl implements PanacheRepositoryBase<Paquete, Integer>{

}
