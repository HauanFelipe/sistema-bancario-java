package com.mycompany.telas;

import com.mycompany.dao.ContaDAO;
import com.mycompany.dao.ContaDAOJdbc;
import com.mycompany.entidades.Conta;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;

public class TelaSaque extends JDialog {

    private JTextField txtNumeroConta;
    private JTextField txtValor;

    private final ContaDAO contaDAO;

    public TelaSaque(Frame owner) {
        super(owner, "Saque", true);
        this.contaDAO = new ContaDAOJdbc();

        setSize(420, 220);
        setLocationRelativeTo(owner);
        setResizable(false);

        JPanel painel = new JPanel(new BorderLayout(10, 15));
        painel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel lblTitulo = new JLabel("Saque em Conta", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        painel.add(lblTitulo, BorderLayout.NORTH);

        JPanel campos = new JPanel(new GridLayout(2, 2, 10, 10));

        campos.add(new JLabel("Número da Conta:"));
        txtNumeroConta = new JTextField();
        campos.add(txtNumeroConta);

        campos.add(new JLabel("Valor do Saque:"));
        txtValor = new JTextField();
        campos.add(txtValor);

        painel.add(campos, BorderLayout.CENTER);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSacar = new JButton("Sacar");
        JButton btnCancelar = new JButton("Cancelar");
        botoes.add(btnSacar);
        botoes.add(btnCancelar);

        painel.add(botoes, BorderLayout.SOUTH);

        setContentPane(painel);

        btnSacar.addActionListener(e -> sacar());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void sacar() {
        String numero = txtNumeroConta.getText().trim();
        String valorStr = txtValor.getText().trim();

        if (numero.isEmpty() || valorStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double valor;
        try {
            valor = Double.parseDouble(valorStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Valor inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Conta conta = contaDAO.buscarPorNumero(numero);

            if (conta == null) {
                JOptionPane.showMessageDialog(this, "Conta não encontrada.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!conta.sacar(valor)) {
                JOptionPane.showMessageDialog(this, "Saldo insuficiente.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            contaDAO.atualizar(conta);

            JOptionPane.showMessageDialog(this, "Saque realizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            dispose();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao sacar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
