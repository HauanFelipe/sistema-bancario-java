package com.mycompany;

import com.mycompany.dao.ConnectionFactory;
import java.sql.Connection;

public class TesteConexao {

    public static void main(String[] args) {
        try (Connection conn = ConnectionFactory.getConnection()) {
            System.out.println("Conexão realizada com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
