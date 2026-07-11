package ec.com.uce.application.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

import ec.com.uce.domain.model.Auditoria;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
public class AuditarInterceptor {
    @Inject
    private AuditoriaService auditoriaService;

    @AroundInvoke
    public Object medir(InvocationContext context)throws Exception{

        LocalDateTime fechaHoraInicio = LocalDateTime.now();
        long tiempoInicio = System.currentTimeMillis();

        Object resultado;
        try {
            
            resultado = context.proceed(); 
        } finally {
            
            long tiempoFin = System.currentTimeMillis();
            long tiempoEjecucionMs = tiempoFin - tiempoInicio;

            
            String nombreMetodo = context.getMethod().getName(); 
            
            
            Object[] parametros = context.getParameters();
            String argumentosTexto = Arrays.toString(parametros);
            
            
            if (argumentosTexto.length() > 255) {
                argumentosTexto = argumentosTexto.substring(0, 252) + "...";
                }
            
            Auditoria auditoria = new Auditoria();
            auditoria.setNombreMetodo(nombreMetodo);
            auditoria.setArgumentos(argumentosTexto);
            auditoria.setFechaHoraEjecucion(fechaHoraInicio);
            auditoria.setTiempoEjecucionMs(tiempoEjecucionMs);

            this.auditoriaService.guardar(auditoria);
    }
    return resultado;
    }

}
