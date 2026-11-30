package br.edu.ifsul.hattrick.equipe;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroEquipe(
    @NotBlank (message = "O nome deve ser informado.")
    String nome,
    
    @NotBlank 
    String cidade,
    
    @NotBlank 
    String responsavel,
    
    @NotNull 
    Integer campeonatoId) {	
}
