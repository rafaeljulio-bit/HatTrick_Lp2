package br.edu.ifsul.hattrick.modalidade;

import jakarta.validation.constraints.NotNull;

public record DadosAlteraModalidade(
    @NotNull Integer id,
    String nome,
    String descricao,
    String tipo
) {	
}
