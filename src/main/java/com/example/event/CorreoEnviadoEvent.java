package com.example.event;

import org.springframework.context.ApplicationEvent;


public class CorreoEnviadoEvent extends ApplicationEvent {

    private final String emisor;
    private final String receptor;

    public CorreoEnviadoEvent(Object source,String emisor,String receptor) {
        super(source);
        this.emisor = emisor;
        this.receptor = receptor;
    }

    public String getEmisor() {
        return emisor;
    }

    public String getReceptor() {
        return receptor;
    }
}
