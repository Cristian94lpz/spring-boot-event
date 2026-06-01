package com.example.event;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class LogListenerTest {

    @Autowired
    private NotificacionServicio notificacionServicio;

    @Disabled
    @Test
    public void testCorreoEnviadoEvent(){

        notificacionServicio.notificar("Cristian","Pablo");
        //verificacion
    }
}
