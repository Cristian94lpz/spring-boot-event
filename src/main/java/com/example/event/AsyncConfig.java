package com.example.event;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

@Configuration
//@EnableAsync
public class AsyncConfig {

    /*
        @EnableAsync habilita el procesamiento asincrono en toda la aplicacion. Permite
        que Spring detecte y ejecute los metodos anotados con @Async en subprocesos independientes.
        Por defecto, Spring utiliza un ejecutor simple con un solo subproceso.
        Se puede configurar un grupo de subprocesos personalizados y especificarlo
        explicitamente para los oyentes de eventos asincronos

        Para garantizar que se utilice el ejecutor personalizado, los oyentes con metodos
        @Async deben especificar el ejecutor explicitamente

        @Async("eventTaskExecutor")
        @EventListener
     */
    /*
    @Bean(name = "eventTaskExecutor")
    public Executor taskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(2);//numero de subprocesos que se mantienen activos
        executor.setMaxPoolSize(5);//numero maximo de subprocesos que puede crear el grupo
        executor.setQueueCapacity(500);//las tareas que no se pueden ejecutar inmediatamente se almacenan en una cola
        executor.setThreadNamePrefix("ExecutorCustom-");
        executor.initialize();//Inicializa el grupo de hilos y lo prepara para su uso (todavia no esta completamente listo para usar)
        return executor;
    }*/


}
