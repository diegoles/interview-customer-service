package com.diaz.edgar.service.customer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación del Servicio de Clientes.
 * Inicia la aplicación Spring Boot y configura el contexto de la aplicación.
 * 
 * @author Edgar Diaz
 * @version 1.0
 */
@SpringBootApplication
public class InterviewCustomerServiceApplication {

    /**
     * Punto de entrada principal para la aplicación Spring Boot.
     * 
     * @param args Argumentos de línea de comandos pasados a la aplicación
     */
    public static void main(String[] args) {
        SpringApplication.run(InterviewCustomerServiceApplication.class, args);
    }

}
