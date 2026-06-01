package com.example.event;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class ExampleEventApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExampleEventApplication.class, args);
	}

	/*
		CommandLineRunner se ejecuta despues de que se inicialice el contexto de la aplicacion
	 */
	@Bean
	public CommandLineRunner ejecutar(NotificacionServicio notificacionServicio) {
		return arg -> {notificacionServicio.notificar("Cristian","Pablo");};

	}



}
