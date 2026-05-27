package br.com.projeto.modelo;

public record FilaAtendimento(
        String tipo,
        String senha,
        String numeroChamado,
        int tempoEstimadoEspera
) {}