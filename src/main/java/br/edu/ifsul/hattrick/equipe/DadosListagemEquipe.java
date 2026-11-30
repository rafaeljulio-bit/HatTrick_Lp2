package br.edu.ifsul.hattrick.equipe;


public record DadosListagemEquipe(
    Integer id,
    String nome,
    String cidade,
    String responsavel,
    Integer campeonatoId
) {
    public DadosListagemEquipe(Equipe c) {
        this(c.getId(), c.getNome(), c.getCidade(), c.getResponsavel(), c.getCampeonato().getId());
    }
}
