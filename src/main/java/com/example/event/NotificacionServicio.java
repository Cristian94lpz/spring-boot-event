package com.example.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class NotificacionServicio {

    private final ApplicationEventPublisher eventPublisher;

    public NotificacionServicio(ApplicationEventPublisher eventPublisher){
        this.eventPublisher = eventPublisher;
    }

    public void notificar(String emisor,String receptor){
        CorreoEnviadoEvent event = new CorreoEnviadoEvent(this,emisor,receptor);
        log.info("Se ha publicado el evento CorreoEnviado!!");
        eventPublisher.publishEvent(event);
        log.info("Fin de la publicacion del evento CorreoEnviado!!");
    }
}
