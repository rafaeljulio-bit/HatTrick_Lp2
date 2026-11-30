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
import br.edu.ifsul.hattrick.campeonato.Campeonato;
import br.edu.ifsul.hattrick.campeonato.CampeonatoRepository;
import br.edu.ifsul.hattrick.campeonato.DadosCadastroCampeonato;
import br.edu.ifsul.hattrick.campeonato.DadosAlteraCampeonato;
import br.edu.ifsul.hattrick.campeonato.DadosListagemCampeonato;
import br.edu.ifsul.hattrick.modalidade.ModalidadeRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("campeonatos")
public class CampeonatoController {
    @Autowired
    private CampeonatoRepository repository;

    @Autowired
    private ModalidadeRepository modalidadeRepository;

    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroCampeonato dados) {
        System.out.println(dados);
        Campeonato c = new Campeonato(dados);
        c.setModalidade(this.modalidadeRepository.getReferenceById(dados.modalidadeId()));
        this.repository.save(c);
    }

    @GetMapping
    public Page<DadosListagemCampeonato> listar(Pageable paginacao) {
        return this.repository.findAll(paginacao).map(DadosListagemCampeonato::new);
    }

    @PutMapping
    @Transactional
    public void alterar(@RequestBody @Valid DadosAlteraCampeonato dados) {
        Campeonato c = this.repository.getReferenceById(dados.id());
        c.atualiza(dados);
        if (dados.modalidadeId() != null)
            c.setModalidade(this.modalidadeRepository.getReferenceById(dados.modalidadeId()));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void remover(@PathVariable Integer id) {
        Campeonato c = this.repository.getReferenceById(id);
        this.repository.delete(c);
    }
}
