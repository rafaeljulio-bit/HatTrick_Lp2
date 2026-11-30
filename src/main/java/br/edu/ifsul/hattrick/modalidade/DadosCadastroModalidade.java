package br.edu.ifsul.hattrick.modalidade;

import jakarta.validation.constraints.NotBlank;

public record DadosCadastroModalidade(
    @NotBlank String nome,
    @NotBlank String descricao,
    @NotBlank String tipo
) {
}
