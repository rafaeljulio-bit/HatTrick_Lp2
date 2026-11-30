package br.edu.ifsul.hattrick.modalidade;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
@Table(name = "modalidades")
public class Modalidade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private String descricao;
    private String tipo;

    public Modalidade(DadosCadastroModalidade dados) {
        this.nome = dados.nome();
        this.descricao = dados.descricao();
        this.tipo = dados.tipo();
    }

    public void atualiza(DadosAlteraModalidade dados) {
        if (dados.nome() != null)
            this.nome = dados.nome();

        if (dados.descricao() != null)
            this.descricao = dados.descricao();

        if (dados.tipo() != null)
            this.tipo = dados.tipo();
    }
}
