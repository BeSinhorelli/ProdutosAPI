package com.projetoUdemy.produtosAPI.controller;

import com.projetoUdemy.produtosAPI.model.Produto;
import com.projetoUdemy.produtosAPI.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
@RestController //marca a classe para ser um controlador rest
@RequestMapping("produtos") //vai dizer qual é a URL base desse controller
public class ProdutoController {

    private ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping //envia/salva dados
    public Produto salvar(@RequestBody Produto produto) {
        var id = UUID.randomUUID() + "";
        produto.setId(id);
        produtoRepository.save(produto);
        return produto;
    }

    @GetMapping("/{id}") //recebe dados do produto pelo id
    public Produto obterPorId(@PathVariable("id") String id) {
        return produtoRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable("id") String id) {
        produtoRepository.deleteById(id);
    }

    @GetMapping //recebe dados do produto
    public List<Produto> obter() {
        return produtoRepository.findAll();
    }
@PutMapping("{id}")
public void atualizar (@PathVariable("id") String id, @RequestBody Produto produto){
        produto.setId(id);
        produtoRepository.save(produto);
}

}