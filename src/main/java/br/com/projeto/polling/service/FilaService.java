package br.com.projeto.polling.service;

import br.com.projeto.modelo.FilaAtendimento;
import org.springframework.stereotype.Service;

@Service
public class FilaService {
    private FilaAtendimento estadoAtual = new FilaAtendimento("Geral", "A015", "A012", 15);

    public FilaAtendimento obterEstado() {
        return estadoAtual;
    }

    public void atualizarFila(FilaAtendimento novoEstado) {
        this.estadoAtual = novoEstado;
    }
}