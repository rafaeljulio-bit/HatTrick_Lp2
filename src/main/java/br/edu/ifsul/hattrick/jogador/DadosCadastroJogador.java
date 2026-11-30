package br.edu.ifsul.hattrick.jogador;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

public record DadosCadastroJogador(
    @NotBlank 
    String nome,
    
    @NotNull 
    @Past 
    LocalDate dataNascimento,
    
    @NotBlank 
    String posicao,
    
    @NotNull 
    Integer equipeId) {
}
