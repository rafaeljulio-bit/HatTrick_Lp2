package br.edu.ifsul.hattrick.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.edu.ifsul.hattrick.jogador.Jogador;
import br.edu.ifsul.hattrick.jogador.JogadorRepository;
import br.edu.ifsul.hattrick.jogador.DadosCadastroJogador;
import br.edu.ifsul.hattrick.jogador.DadosAlteraJogador;
import br.edu.ifsul.hattrick.jogador.DadosListagemJogador;
import br.edu.ifsul.hattrick.equipe.EquipeRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("jogadores")
public class JogadorController {
    @Autowired
    private JogadorRepository repository;

    @Autowired
    private EquipeRepository equipeRepository;

    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroJogador dados) {
        System.out.println(dados);
        Jogador c = new Jogador(dados);
        c.setEquipe(this.equipeRepository.getReferenceById(dados.equipeId()));
        this.repository.save(c);
    }

    @GetMapping
    public Page<DadosListagemJogador> listar(Pageable paginacao) {
        return this.repository.findAll(paginacao).map(DadosListagemJogador::new);
    }

    @PutMapping
    @Transactional
    public void alterar(@RequestBody @Valid DadosAlteraJogador dados) {
        Jogador c = this.repository.getReferenceById(dados.id());
        c.atualiza(dados);
        if (dados.equipeId() != null)
            c.setEquipe(this.equipeRepository.getReferenceById(dados.equipeId()));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void remover(@PathVariable Integer id) {
        Jogador c = this.repository.getReferenceById(id);
        this.repository.delete(c);
    }
}
