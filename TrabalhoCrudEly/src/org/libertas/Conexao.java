package org.libertas;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    private Connection conexao;

    public Conexao() {

        try {

        	String url = "jdbc:mysql://localhost:3306/cursosdb?useSSL=false&serverTimezone=UTC";
        	String usuario = "root";
        	String senha = "123456";
            conexao = DriverManager.getConnection(url, usuario, senha);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public Connection getConexao() {
        return conexao;
    }

    public void setConexao(Connection conexao) {
        this.conexao = conexao;
    }

    public void desconecta() {

        try {
            conexao.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}