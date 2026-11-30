package br.edu.ifsul.hattrick.campeonato;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroCampeonato(
    @NotBlank 
    String nome,
    
    @NotBlank 
    String descricao,
    
    @NotNull 
    LocalDate dataInicio,
    
    @NotNull 
    LocalDate dataFim,
    
    @NotNull 
    Integer modalidadeId
) {
	
}
