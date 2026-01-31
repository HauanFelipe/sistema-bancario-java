package com.mycompany.dao;

import com.mycompany.entidades.Cliente;

import java.sql.SQLException;
import java.util.List;

public interface ClienteDAO {

    void inserir(Cliente cliente) throws SQLException;

    void atualizar(Cliente cliente) throws SQLException;

    void deletarPorCpf(String cpf) throws SQLException;

    Cliente buscarPorCpf(String cpf) throws SQLException;

    List<Cliente> listarTodos() throws SQLException;

}



