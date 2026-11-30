package br.edu.ifsul.hattrick.jogador;

import java.time.LocalDate;

public record DadosListagemJogador(
    Integer id,
    String nome,
    LocalDate dataNascimento,
    String posicao,
    Integer equipeId
) {
    public DadosListagemJogador(Jogador c) {
        this(c.getId(), c.getNome(), c.getDataNascimento(), c.getPosicao(), c.getEquipe().getId());
    }
}
