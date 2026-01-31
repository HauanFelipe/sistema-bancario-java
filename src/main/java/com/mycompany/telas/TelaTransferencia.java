package com.mycompany.telas;

import com.mycompany.dao.ContaDAO;
import com.mycompany.dao.ContaDAOJdbc;
import com.mycompany.entidades.Conta;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;

public class TelaTransferencia extends JDialog {

    private JTextField txtOrigem;
    private JTextField txtDestino;
    private JTextField txtValor;

    private final ContaDAO contaDAO;

    public TelaTransferencia(Frame owner) {
        super(owner, "Transferência", true);
        this.contaDAO = new ContaDAOJdbc();

        setSize(420, 260);
        setLocationRelativeTo(owner);
        setResizable(false);

        JPanel painel = new JPanel(new BorderLayout(10, 15));
        painel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel lblTitulo = new JLabel("Transferência Entre Contas", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        painel.add(lblTitulo, BorderLayout.NORTH);

        JPanel campos = new JPanel(new GridLayout(3, 2, 10, 10));

        campos.add(new JLabel("Conta Origem:"));
        txtOrigem = new JTextField();
        campos.add(txtOrigem);

        campos.add(new JLabel("Conta Destino:"));
        txtDestino = new JTextField();
        campos.add(txtDestino);

        campos.add(new JLabel("Valor:"));
        txtValor = new JTextField();
        campos.add(txtValor);

        painel.add(campos, BorderLayout.CENTER);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnTransferir = new JButton("Transferir");
        JButton btnCancelar = new JButton("Cancelar");
        botoes.add(btnTransferir);
        botoes.add(btnCancelar);

        painel.add(botoes, BorderLayout.SOUTH);

        setContentPane(painel);

        btnTransferir.addActionListener(e -> transferir());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void transferir() {
        String origem = txtOrigem.getText().trim();
        String destino = txtDestino.getText().trim();
        String valorStr = txtValor.getText().trim();

        if (origem.isEmpty() || destino.isEmpty() || valorStr.isEmpty()) {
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
            Conta contaOrigem = contaDAO.buscarPorNumero(origem);
            Conta contaDestino = contaDAO.buscarPorNumero(destino);

            if (contaOrigem == null || contaDestino == null) {
                JOptionPane.showMessageDialog(this, "Conta origem ou destino não encontrada.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!contaOrigem.transferir(contaDestino, valor)) {
                JOptionPane.showMessageDialog(this, "Saldo insuficiente.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            contaDAO.atualizar(contaOrigem);
            contaDAO.atualizar(contaDestino);

            JOptionPane.showMessageDialog(this, "Transferência realizada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            dispose();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao transferir: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
