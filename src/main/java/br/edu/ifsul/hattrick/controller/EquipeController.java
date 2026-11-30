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
import br.edu.ifsul.hattrick.equipe.Equipe;
import br.edu.ifsul.hattrick.equipe.EquipeRepository;
import br.edu.ifsul.hattrick.equipe.DadosCadastroEquipe;
import br.edu.ifsul.hattrick.equipe.DadosAlteraEquipe;
import br.edu.ifsul.hattrick.equipe.DadosListagemEquipe;
import br.edu.ifsul.hattrick.campeonato.CampeonatoRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("equipes")
public class EquipeController {
    @Autowired
    private EquipeRepository repository;

    @Autowired
    private CampeonatoRepository campeonatoRepository;

    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroEquipe dados) {
        System.out.println(dados);
        Equipe c = new Equipe(dados);
        c.setCampeonato(this.campeonatoRepository.getReferenceById(dados.campeonatoId()));
        this.repository.save(c);
    }

    @GetMapping
    public Page<DadosListagemEquipe> listar(Pageable paginacao) {
        return this.repository.findAll(paginacao).map(DadosListagemEquipe::new);
    }

    @PutMapping
    @Transactional
    public void alterar(@RequestBody @Valid DadosAlteraEquipe dados) {
        Equipe entidade = this.repository.getReferenceById(dados.id());
        entidade.atualiza(dados);
        if (dados.campeonatoId() != null)
            entidade.setCampeonato(this.campeonatoRepository.getReferenceById(dados.campeonatoId()));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void remover(@PathVariable Integer id) {
        Equipe c = this.repository.getReferenceById(id);
        this.repository.delete(c);
    }
}
