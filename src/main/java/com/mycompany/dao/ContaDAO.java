package com.mycompany.dao;

import com.mycompany.entidades.Cliente;
import com.mycompany.entidades.Conta;

import java.sql.SQLException;
import java.util.List;

public interface ContaDAO {

    void inserir(Conta conta) throws SQLException;

    void atualizar(Conta conta) throws SQLException;

    void deletarPorNumero(String numero) throws SQLException;

    Conta buscarPorNumero(String numero) throws SQLException;

    List<Conta> listarPorCliente(Cliente cliente) throws SQLException;

    List<Conta> listarTodas() throws SQLException;
}
