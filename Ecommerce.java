package com.mycompany.ecommerce;

import java.util.List;

public class Ecommerce {

    public static void main(String[] args) {

        ConexaoProdutos cp = new ConexaoProdutos();
        List<ConexaoProdutos.Produto> produtos = cp.listarProdutos();

        System.out.println("=== Lista de Produtos ===");
        for (ConexaoProdutos.Produto p : produtos) {
            System.out.println(p);
        }
    }
}
