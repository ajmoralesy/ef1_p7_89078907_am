package uce.edu.ec.com.evaluacion.infraestructure.interceptor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.hibernate.type.descriptor.java.LocalDateTimeJavaType;

import jakarta.inject.Inject;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import uce.edu.ec.com.evaluacion.domain.model.Auditoria;
import uce.edu.ec.com.evaluacion.domain.repository.AuditoriaRepository;

@Interceptor
@MedirTiempo
public class MedirTiempoInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;

    public Object interceptor (InvocationContext context) throws Exception{
        Long inicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        Long fin = System.currentTimeMillis();
        LocalDateTime fechaHora = LocalDateTime.now();
        System.out.println("Tiempo de ejecucio del metodo "+ context.getMethod().getName()+": "+ (fin-inicio));
        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(context.getMethod().getName());
        auditoria.setFechaHoraEjecucion(fechaHora);
        this.auditoriaRepository.create(auditoria);
        return resultado;
    }

}
