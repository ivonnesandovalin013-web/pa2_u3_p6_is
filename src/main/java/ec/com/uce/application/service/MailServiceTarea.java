package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
@Dependent
public class MailServiceTarea implements Runnable{ //Todo lo que se ejecute dentro de esta se ejecute en un hilo especifico.
    
    @Inject
    private MailService mailService;

    private Mail mail;

    

    public void setMail(Mail mail) {
        this.mail = mail;
    }



    @Override
    public void run() { //Es el que va a ejecutar un hilo en especifico
         System.out.println("Nombre del hilo: "+ Thread.currentThread().getName());
        System.out.println(this.mailService);
        this.mailService.guardar(this.mail);// Lo recomendable, toda la informacion que necesite lo mande a traves del constructor
    } 

}
