package br.com.projeto.websocket;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Collections;

@SpringBootApplication(scanBasePackages = {"br.com.projeto.websocket", "br.com.projeto.modelo"})
public class AppWebSocket {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(AppWebSocket.class);
        // Define a porta específica para esta aplicação
        app.setDefaultProperties(Collections.singletonMap("server.port", "8081"));
        app.run(args);
    }
}