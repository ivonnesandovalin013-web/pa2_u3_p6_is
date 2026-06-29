package ec.com.uce.domain.model;

import java.time.LocalDate;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "mail" )
public class Mail extends PanacheEntityBase {
    @Id
    @SequenceGenerator(name = "seq_mail_generator", sequenceName = "seq_mail", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_mail_generator")
    @Column(name = "mail_id")
    private Integer id;
    @Column(name = "mail_destinatario")
    private String destinatario;
    @Column(name = "mail_asunto")
    private String asusnto;
    @Column(name = "mail_fecha_envio")
    private LocalDate fechaEnvio;

    
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getDestinatario() {
        return destinatario;
    }
    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }
    public String getAsusnto() {
        return asusnto;
    }
    public void setAsusnto(String asusnto) {
        this.asusnto = asusnto;
    }
    public LocalDate getFechaEnvio() {
        return fechaEnvio;
    }
    public void setFechaEnvio(LocalDate fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    

}
