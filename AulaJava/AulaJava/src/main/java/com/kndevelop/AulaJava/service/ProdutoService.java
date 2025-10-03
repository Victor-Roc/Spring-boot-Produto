package com.kndevelop.AulaJava.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.kndevelop.AulaJava.model.Produto;

//Aqui fica nossa lógica - cérebro da nossa api
//Pense nele como o gerente da loja

@Service //Marca nossa classe como componente
//de serviço (camada de negócios)
public class ProdutoService {

    private List<Produto> bancoDeDados = new ArrayList<>();

    public ProdutoService(){
        bancoDeDados.add(new Produto(1, "Notebook", 4000.00,
        15.00,"Eletrônicos"));
    }

    //listar nossos produtos
    public List<Produto> listaProdutos(){
        return new ArrayList<>(bancoDeDados);
    }
    public Produto buscaPorId(long id) {
        for (Produto produto : bancoDeDados) {
            if (produto.getId() == id) {
                return produto;
            }
        }
        return null;
    }
    public List<Produto> buscaPorCategoria(String categoria) {
        List<Produto> resultado = new ArrayList<>();
        for (Produto produto : bancoDeDados) {
            if (produto.getCategoria().equalsIgnoreCase(categoria)) {
                resultado.add(produto);
            }
        }
        return resultado;
    }
    public void cadastraProduto(Produto produto) {
        bancoDeDados.add(produto);
    }
}
