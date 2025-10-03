package com.kndevelop.AulaJava.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //CRIA AUTOMATICAMENTE OS get, set, toString
@AllArgsConstructor // CRIA AUTO TODOS OS CONSTRUTORES
@NoArgsConstructor // Cria os construtores vazios

public class Produto {
    
    private long id;
    private String nome;
    private Double preco;
    private Double estoque;
    private String categoria;
}
