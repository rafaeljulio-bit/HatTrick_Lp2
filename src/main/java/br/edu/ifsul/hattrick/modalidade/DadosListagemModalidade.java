package br.edu.ifsul.hattrick.modalidade;


public record DadosListagemModalidade(
    Integer id,
    String nome,
    String descricao,
    String tipo
) {
    public DadosListagemModalidade(Modalidade c) {
        this(c.getId(),c.getNome(), c.getDescricao(), c.getTipo());
    }
}
