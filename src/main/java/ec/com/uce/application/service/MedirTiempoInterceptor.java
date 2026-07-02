package ec.com.uce.application.service;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@MedirTiempo
public class MedirTiempoInterceptor {

    @AroundInvoke
    public Object medir(InvocationContext context)throws Exception{
        String nombre = context.getMethod().getName();

        long inicio = System.currentTimeMillis();
        System.out.println("Iniciando Metodo: " + nombre);
        
        Object resultado = context.proceed();

        long fin = System.currentTimeMillis();

        long tiempo = fin - inicio;

        System.out.println("El tiempo de ejecucion es: " +nombre +" "+ tiempo + "ms");

        return resultado;
    }

}
