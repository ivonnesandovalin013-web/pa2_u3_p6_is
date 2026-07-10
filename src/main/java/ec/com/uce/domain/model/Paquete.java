package ec.com.uce.domain.model;


import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "paquete")
public class Paquete extends PanacheEntityBase {

    @Id
    @SequenceGenerator(name = "seq_paquete_generator", sequenceName = "seq_paquete", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_paquete_generator")
    @Column(name = "paqu_id")
    private Integer id;
    @Column(name = "paqu_peso")
    private Double peso;
    @Column(name = "paqu_dimensiones")
    private Double dimensiones;
    @Column(name = "paqu_tipo_de_contenido")
    private String tipoContenido;
    @Column(name = "paqu_estado")
    private String estado;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public Double getPeso() {
        return peso;
    }
    public void setPeso(Double peso) {
        this.peso = peso;
    }
    public Double getDimensiones() {
        return dimensiones;
    }
    public void setDimensiones(Double dimensiones) {
        this.dimensiones = dimensiones;
    }
    public String getTipoContenido() {
        return tipoContenido;
    }
    public void setTipoContenido(String tipoContenido) {
        this.tipoContenido = tipoContenido;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    @Override
    public String toString() {
        return "Paquete [id=" + id + ", peso=" + peso + ", dimensiones=" + dimensiones + ", tipoContenido="
                + tipoContenido + ", estado=" + estado + "]";
    }

    

}
