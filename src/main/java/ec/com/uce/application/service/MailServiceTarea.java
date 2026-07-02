package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.inject.Inject;

public class MailServiceTarea implements Runnable{ //Todo lo que se ejecute dentro de esta se ejecute en un hilo especifico.
    
    //@Inject
    private MailService mailService;

    private Mail mail;

    public MailServiceTarea(Mail mail, MailService mailService){
        this.mail = mail;
        this.mailService = mailService;
    }

    @Override
    public void run() { //Es el que va a ejecutar un hilo en especifico
        System.out.println(this.mailService);
        this.mailService.guardar(this.mail);// Lo recomendable, toda la informacion que necesite lo mande a traves del constructor
    } 

}
