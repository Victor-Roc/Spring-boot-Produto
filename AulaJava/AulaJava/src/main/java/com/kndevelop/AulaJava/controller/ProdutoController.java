package com.kndevelop.AulaJava.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kndevelop.AulaJava.model.Produto;
import com.kndevelop.AulaJava.service.ProdutoService;

//Aqui é onde recebemos as requisições HTTP
//Ele é como o atendente da loja
@RestController //Marca nossa classe como REST (retorna um JSON)
@RequestMapping("/api/produtos") //Define o endpoint

public class ProdutoController {
    @Autowired //Detecta que nosso conttroller precisa de Service
    //e cria uma única instância de Service (Singleton)
    private ProdutoService produtoService;

    @GetMapping //Mapeia requisições http get
    public List<Produto> listarTodos(){
        return produtoService.listaProdutos();
    }
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable long id) {
        return produtoService.buscaPorId(id);
    }


    @GetMapping("/categoria/{categoria}")
    public List<Produto> buscarPorCategoria(@PathVariable String categoria) {
        return produtoService.buscaPorCategoria(categoria);
    }


    @PostMapping
    public void cadastrarProduto(@RequestBody Produto produto) {
        produtoService.cadastraProduto(produto);
    }
}
