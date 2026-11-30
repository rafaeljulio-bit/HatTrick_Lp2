package br.edu.ifsul.hattrick.jogador;

import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

public record DadosAlteraJogador(
    @NotNull Integer id,
    String nome,
    @Past LocalDate dataNascimento,
    String posicao,
    Integer equipeId
) {
	
}
