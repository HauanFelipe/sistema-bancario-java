package com.mycompany.operacoes;

import com.mycompany.dao.ClienteDAO;
import com.mycompany.dao.ClienteDAOJdbc;
import com.mycompany.dao.ContaDAO;
import com.mycompany.dao.ContaDAOJdbc;
import com.mycompany.entidades.*;

import java.sql.SQLException;
import java.util.List;

public class Banco {

    private final ClienteDAO clienteDAO;
    private final ContaDAO contaDAO;

    public Banco() {
        this.clienteDAO = new ClienteDAOJdbc();
        this.contaDAO = new ContaDAOJdbc();
    }

    // ---------- CLIENTES ----------

    public void cadastrarCliente(String nome, String cpf, String endereco) throws SQLException {
        Cliente existente = clienteDAO.buscarPorCpf(cpf);
        if (existente != null) {
            throw new SQLException("Já existe cliente com esse CPF.");
        }
        Cliente cliente = new Cliente(nome, cpf, endereco);
        clienteDAO.inserir(cliente);
    }

    public List<Cliente> listarClientes() throws SQLException {
        return clienteDAO.listarTodos();
    }

    // ---------- CONTAS ----------

    public void abrirContaCorrente(String numero, String cpfCliente, double limite) throws SQLException {
        Cliente cliente = clienteDAO.buscarPorCpf(cpfCliente);
        if (cliente == null) {
            throw new SQLException("Cliente não encontrado.");
        }

        Conta existente = contaDAO.buscarPorNumero(numero);
        if (existente != null) {
            throw new SQLException("Já existe conta com esse número.");
        }

        Conta conta = new ContaCorrente(numero, cliente, limite);
        contaDAO.inserir(conta);
    }

    public void abrirContaPoupanca(String numero, String cpfCliente) throws SQLException {
        Cliente cliente = clienteDAO.buscarPorCpf(cpfCliente);
        if (cliente == null) {
            throw new SQLException("Cliente não encontrado.");
        }

        Conta existente = contaDAO.buscarPorNumero(numero);
        if (existente != null) {
            throw new SQLException("Já existe conta com esse número.");
        }

        Conta conta = new ContaPoupanca(numero, cliente);
        contaDAO.inserir(conta);
    }

    public List<Conta> listarContas() throws SQLException {
        return contaDAO.listarTodas();
    }

    // ---------- OPERAÇÕES FINANCEIRAS ----------

    public void depositar(String numeroConta, double valor) throws SQLException {
        Conta conta = contaDAO.buscarPorNumero(numeroConta);
        if (conta == null) {
            throw new SQLException("Conta não encontrada.");
        }

        conta.depositar(valor);
        contaDAO.atualizar(conta);
    }

    public void sacar(String numeroConta, double valor) throws SQLException {
        Conta conta = contaDAO.buscarPorNumero(numeroConta);
        if (conta == null) {
            throw new SQLException("Conta não encontrada.");
        }

        if (!conta.sacar(valor)) {
            throw new SQLException("Saldo insuficiente.");
        }

        contaDAO.atualizar(conta);
    }

    public void transferir(String contaOrigem, String contaDestino, double valor) throws SQLException {
        Conta origem = contaDAO.buscarPorNumero(contaOrigem);
        Conta destino = contaDAO.buscarPorNumero(contaDestino);

        if (origem == null || destino == null) {
            throw new SQLException("Conta de origem ou destino não encontrada.");
        }

        if (!origem.transferir(destino, valor)) {
            throw new SQLException("Saldo insuficiente para transferência.");
        }

        contaDAO.atualizar(origem);
        contaDAO.atualizar(destino);
    }
}
