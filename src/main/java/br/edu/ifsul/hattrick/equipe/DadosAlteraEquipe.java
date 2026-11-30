package br.edu.ifsul.hattrick.equipe;

import jakarta.validation.constraints.NotNull;

public record DadosAlteraEquipe(
    @NotNull 
    Integer id,
    String nome,
    String cidade,
    String responsavel,
    Integer campeonatoId
) {
	
}
