package br.edu.ifsul.hattrick.jogador;
import java.time.LocalDate;
import br.edu.ifsul.hattrick.equipe.Equipe;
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
@Table(name = "jogadores")
public class Jogador {
    @Id
    
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private LocalDate dataNascimento;
    private String posicao;
    @ManyToOne
    
    @JoinColumn(name = "equipe_id", nullable = false)
    private Equipe equipe;

    public Jogador(DadosCadastroJogador dados) {
        this.nome = dados.nome();
        this.dataNascimento = dados.dataNascimento();
        this.posicao = dados.posicao();
    }

    public void atualiza(DadosAlteraJogador dados) {
        if (dados.nome() != null)
            this.nome = dados.nome();

        if (dados.dataNascimento() != null)
            this.dataNascimento = dados.dataNascimento();

        if (dados.posicao() != null)
            this.posicao = dados.posicao();
    }
}
