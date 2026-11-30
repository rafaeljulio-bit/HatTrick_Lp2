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
import br.edu.ifsul.hattrick.modalidade.Modalidade;
import br.edu.ifsul.hattrick.modalidade.ModalidadeRepository;
import br.edu.ifsul.hattrick.modalidade.DadosCadastroModalidade;
import br.edu.ifsul.hattrick.modalidade.DadosAlteraModalidade;
import br.edu.ifsul.hattrick.modalidade.DadosListagemModalidade;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("modalidades")
public class ModalidadeController {
    @Autowired
    private ModalidadeRepository repository;

    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroModalidade dados) {
        System.out.println(dados);
        Modalidade c = new Modalidade(dados);
        this.repository.save(c);
    }

    @GetMapping
    public Page<DadosListagemModalidade> listar(Pageable paginacao) {
        return this.repository.findAll(paginacao).map(DadosListagemModalidade::new);
    }

    @PutMapping
    @Transactional
    public void alterar(@RequestBody @Valid DadosAlteraModalidade dados) {
        Modalidade c = this.repository.getReferenceById(dados.id());
        c.atualiza(dados);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void remover(@PathVariable Integer id) {
        Modalidade c = this.repository.getReferenceById(id);
        this.repository.delete(c);
    }
}
