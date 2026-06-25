package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Factura;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaRepositoryImpl implements PanacheRepositoryBase<Factura, Integer>{ //Implementamos de Panache le indicamos con la clase que vamos a trabajar y el tipo de dato del id

    public Factura buscarPorNumero(String numero){
        return null;
    }

}
