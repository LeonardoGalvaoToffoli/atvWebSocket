package br.com.projeto.websocket;

import br.com.projeto.modelo.FilaAtendimento;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class FilaWebSocketController {

    // Cliente envia para /app/chamar, servidor processa e publica em /topic/atualizacoes
    @MessageMapping("/chamar")
    @SendTo("/topic/atualizacoes")
    public FilaAtendimento atualizarFila(FilaAtendimento novaFila) {
        // Em um cenário real, aqui entraria a lógica de negócio (Service, BD)
        return novaFila;
    }
}