package com.mycompany.dao;

import com.mycompany.entidades.Cliente;
import com.mycompany.entidades.Conta;
import com.mycompany.entidades.ContaCorrente;
import com.mycompany.entidades.ContaPoupanca;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContaDAOJdbc implements ContaDAO {

    private Conta mapearConta(ResultSet rs) throws SQLException {
        String numero = rs.getString("numero");
        double saldo = rs.getDouble("saldo");
        String tipo = rs.getString("tipo");
        double limite = rs.getDouble("limite_cheque_especial");
        String cpfCliente = rs.getString("cpf_cliente");

        ClienteDAO clienteDAO = new ClienteDAOJdbc();
        Cliente cliente = clienteDAO.buscarPorCpf(cpfCliente);

        Conta conta;
        if ("CORRENTE".equalsIgnoreCase(tipo)) {
            conta = new ContaCorrente(numero, cliente, limite);
        } else {
            conta = new ContaPoupanca(numero, cliente);
        }
        conta.setSaldo(saldo);
        return conta;
    }

    @Override
    public void inserir(Conta conta) throws SQLException {
        String sql = "INSERT INTO conta (numero, saldo, tipo, limite_cheque_especial, cpf_cliente) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, conta.getNumero());
            stmt.setDouble(2, conta.getSaldo());

            String tipo;
            Double limite = null;

            if (conta instanceof ContaCorrente cc) {
                tipo = "CORRENTE";
                limite = cc.getLimiteChequeEspecial();
            } else {
                tipo = "POUPANCA";
            }

            stmt.setString(3, tipo);

            if (limite != null) {
                stmt.setDouble(4, limite);
            } else {
                stmt.setNull(4, Types.DOUBLE);
            }

            stmt.setString(5, conta.getProprietario().getCpf());

            stmt.executeUpdate();
        }
    }

    @Override
    public void atualizar(Conta conta) throws SQLException {
        String sql = "UPDATE conta SET saldo = ?, limite_cheque_especial = ? WHERE numero = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, conta.getSaldo());

            if (conta instanceof ContaCorrente cc) {
                stmt.setDouble(2, cc.getLimiteChequeEspecial());
            } else {
                stmt.setNull(2, Types.DOUBLE);
            }

            stmt.setString(3, conta.getNumero());
            stmt.executeUpdate();
        }
    }

    @Override
    public void deletarPorNumero(String numero) throws SQLException {
        String sql = "DELETE FROM conta WHERE numero = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, numero);
            stmt.executeUpdate();
        }
    }

    @Override
    public Conta buscarPorNumero(String numero) throws SQLException {
        String sql = "SELECT * FROM conta WHERE numero = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, numero);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearConta(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Conta> listarPorCliente(Cliente cliente) throws SQLException {
        String sql = "SELECT * FROM conta WHERE cpf_cliente = ?";
        List<Conta> contas = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getCpf());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    contas.add(mapearConta(rs));
                }
            }
        }
        return contas;
    }

    @Override
    public List<Conta> listarTodas() throws SQLException {
        String sql = "SELECT * FROM conta";
        List<Conta> contas = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                contas.add(mapearConta(rs));
            }
        }
        return contas;
    }
}
