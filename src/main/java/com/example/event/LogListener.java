package com.example.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class LogListener {

    /*
        Podemos agregar logica condicional para gestionar un tipo especifico de evento
        @EventListener(condition = "#event.emisor.startsWith('C')")
        Utilizamos # para indicar que lo siguiente es una secuencia de codigo

        Si usamos @Async habilitamos la ejecucion asincrona del metodo, el metodo se ejecutara
        con el executor personalizado si lo hay, sino utilizara el por defecto, el nombre del hilo
        por defecto es 'task-'
     */
    //@EventListener
    //@Async
    @EventListener(condition = "#event.emisor.startsWith('C')")
    public void logEvent(CorreoEnviadoEvent event){
      log.info("El correo fue enviado de {} a {}",event.getEmisor(),event.getReceptor());
    }
}
