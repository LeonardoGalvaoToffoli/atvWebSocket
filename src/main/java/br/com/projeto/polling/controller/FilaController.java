package br.com.projeto.polling.controller;

import br.com.projeto.modelo.FilaAtendimento;
import br.com.projeto.polling.service.FilaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/fila")
public class FilaController {

    private final FilaService filaService;

    public FilaController(FilaService filaService) {
        this.filaService = filaService;
    }

    @GetMapping
    public FilaAtendimento getFilaAtual() {
        return filaService.obterEstado();
    }
}