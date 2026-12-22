package com.projetoUdemy.produtosAPI.controller;

import com.projetoUdemy.produtosAPI.model.Produto;
import org.springframework.web.bind.annotation.*;

@RestController //marca a classe para ser um controlador rest
@RequestMapping("produtos") //vai dizer qual é a URL base desse controller
public class ProdutoController {

    @PostMapping //envia/salva dados
    public void salvar(@RequestBody Produto produto){
        System.out.println("produto recebido: " + produto);
    }
}
