package com.mycompany.ecommerce;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexaoMySQL implements ConexaoBD {

    private final String url = "jdbc:mysql://localhost:3306/ecommerce";
    private final String usuario = "root"; 
    private final String senha = "";       

    @Override
    public Connection obterConexao() throws Exception {
        try {
            // Carrega o driver e abre a conexão
            return DriverManager.getConnection(url, usuario, senha);
        } catch (Exception e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
            throw e;
        }
    }

    @Override
    public void fecharConexao(Connection conexao) {
        try {
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
            }
        } catch (Exception e) {
            System.out.println("Erro ao fechar conexão: " + e.getMessage());
        }
    }
}

