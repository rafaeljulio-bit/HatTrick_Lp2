package br.edu.ifsul.hattrick.campeonato;

import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;

public record DadosAlteraCampeonato(
    @NotNull Integer id,
    String nome,
    String descricao,
    LocalDate dataInicio,
    LocalDate dataFim,
    Integer modalidadeId
) {
	
}
