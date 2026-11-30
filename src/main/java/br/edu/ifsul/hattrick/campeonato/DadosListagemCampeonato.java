package br.edu.ifsul.hattrick.campeonato;

import java.time.LocalDate;

public record DadosListagemCampeonato(
		Integer id,
		String nome,
		String descricao,
		LocalDate dataInicio,
		LocalDate dataFim,
		Integer modalidadeId
		) {
    public DadosListagemCampeonato(Campeonato c) {
        this(c.getId(), c.getNome(), c.getDescricao(), c.getDataInicio(), c.getDataFim(), c.getModalidade().getId());
    }
}
