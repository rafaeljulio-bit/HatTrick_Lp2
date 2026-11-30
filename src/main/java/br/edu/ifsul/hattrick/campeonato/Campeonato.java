package br.edu.ifsul.hattrick.campeonato;

import java.time.LocalDate;
import br.edu.ifsul.hattrick.modalidade.Modalidade;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Entity
@Table(name = "campeonatos")
public class Campeonato {
    @Id
    
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    @ManyToOne
    
    @JoinColumn(name = "modalidade_id", nullable = false)
    private Modalidade modalidade;

    public Campeonato(DadosCadastroCampeonato dados) {
        this.nome = dados.nome();
        this.descricao = dados.descricao();
        this.dataInicio = dados.dataInicio();
        this.dataFim = dados.dataFim();
    }

    public void atualiza(DadosAlteraCampeonato dados) {
        if (dados.nome() != null)
            this.nome = dados.nome();

        if (dados.descricao() != null)
            this.descricao = dados.descricao();

        if (dados.dataInicio() != null)
            this.dataInicio = dados.dataInicio();

        if (dados.dataFim() != null)
            this.dataFim = dados.dataFim();
    }
}
