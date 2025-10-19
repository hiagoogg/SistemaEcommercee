package com.mycompany.ecommerce;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConexaoProdutos {

    private final ConexaoMySQL conexaoMySQL = new ConexaoMySQL();

    // Classe interna para representar o produto
    public static class Produto {
        private int id;
        private String nome;
        private String descricao;
        private double preco;
        private int quantidade;

        public Produto(int id, String nome, String descricao, double preco, int quantidade) {
            this.id = id;
            this.nome = nome;
            this.descricao = descricao;
            this.preco = preco;
            this.quantidade = quantidade;
        }

        @Override
        public String toString() {
            return String.format("%d - %s (R$ %.2f) | Estoque: %d", id, nome, preco, quantidade);
        }
    }

    // Método para buscar lista de produtos no banco
    public List<Produto> listarProdutos() {
        List<Produto> lista = new ArrayList<>();
        Connection conn = null;

        try {
            conn = conexaoMySQL.obterConexao();
            String sql = "SELECT * FROM produtos LIMIT 5";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Produto p = new Produto(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("descricao"),
                        rs.getDouble("preco"),
                        rs.getInt("quantidade_estoque")
                );
                lista.add(p);
            }

            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("Erro ao listar produtos: " + e.getMessage());
        } finally {
            conexaoMySQL.fecharConexao(conn);
        }

        return lista;
    }
}
