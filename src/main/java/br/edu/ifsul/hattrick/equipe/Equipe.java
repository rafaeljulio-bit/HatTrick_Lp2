package br.edu.ifsul.hattrick.equipe;
import br.edu.ifsul.hattrick.campeonato.Campeonato;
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
@Table(name = "equipes")
public class Equipe {
    
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
	private Integer id;
    private String nome;
    private String cidade;
    private String responsavel;
    @ManyToOne
    
    @JoinColumn(name = "campeonato_id", nullable = false)
    private Campeonato campeonato;

    public Equipe(DadosCadastroEquipe dados) {
        this.nome = dados.nome();
        this.cidade = dados.cidade();
        this.responsavel = dados.responsavel();
    }

    public void atualiza(DadosAlteraEquipe dados) {
        if (dados.nome() != null)
            this.nome = dados.nome();

        if (dados.cidade() != null)
            this.cidade = dados.cidade();

        if (dados.responsavel() != null)
            this.responsavel = dados.responsavel();
    }
}
