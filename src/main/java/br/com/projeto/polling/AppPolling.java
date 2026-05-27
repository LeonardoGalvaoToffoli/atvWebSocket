package br.com.projeto.polling;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Collections;

@SpringBootApplication(scanBasePackages = {"br.com.projeto.polling", "br.com.projeto.modelo"})
public class AppPolling {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(AppPolling.class);
        // Define a porta específica para esta aplicação
        app.setDefaultProperties(Collections.singletonMap("server.port", "8080"));
        app.run(args);
    }
}