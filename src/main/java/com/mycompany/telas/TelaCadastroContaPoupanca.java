package com.mycompany.telas;

import com.mycompany.dao.ClienteDAO;
import com.mycompany.dao.ClienteDAOJdbc;
import com.mycompany.dao.ContaDAO;
import com.mycompany.dao.ContaDAOJdbc;
import com.mycompany.entidades.Cliente;
import com.mycompany.entidades.Conta;
import com.mycompany.entidades.ContaPoupanca;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;

public class TelaCadastroContaPoupanca extends JDialog {

    private JTextField txtNumero;
    private JTextField txtCpfCliente;

    private final ClienteDAO clienteDAO;
    private final ContaDAO contaDAO;

    public TelaCadastroContaPoupanca(Frame owner) {
        super(owner, "Abrir Conta Poupança", true);
        this.clienteDAO = new ClienteDAOJdbc();
        this.contaDAO = new ContaDAOJdbc();

        setSize(420, 220);
        setLocationRelativeTo(owner);
        setResizable(false);

        JPanel painel = new JPanel(new BorderLayout(10, 15));
        painel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel lblTitulo = new JLabel("Abrir Conta Poupança", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        painel.add(lblTitulo, BorderLayout.NORTH);

        JPanel campos = new JPanel(new GridLayout(2, 2, 10, 10));

        campos.add(new JLabel("Número da Conta:"));
        txtNumero = new JTextField();
        campos.add(txtNumero);

        campos.add(new JLabel("CPF do Cliente:"));
        txtCpfCliente = new JTextField();
        campos.add(txtCpfCliente);

        painel.add(campos, BorderLayout.CENTER);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSalvar = new JButton("Salvar");
        JButton btnCancelar = new JButton("Cancelar");
        botoes.add(btnSalvar);
        botoes.add(btnCancelar);

        painel.add(botoes, BorderLayout.SOUTH);

        setContentPane(painel);

        btnSalvar.addActionListener(e -> salvarConta());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void salvarConta() {
        String numero = txtNumero.getText().trim();
        String cpf = txtCpfCliente.getText().trim();

        if (numero.isEmpty() || cpf.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Preencha todos os campos.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Cliente cliente = clienteDAO.buscarPorCpf(cpf);

            if (cliente == null) {
                JOptionPane.showMessageDialog(this, "Cliente não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Conta existente = contaDAO.buscarPorNumero(numero);

            if (existente != null) {
                JOptionPane.showMessageDialog(this, "Já existe conta com esse número.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            ContaPoupanca cp = new ContaPoupanca(numero, cliente);
            contaDAO.inserir(cp);

            JOptionPane.showMessageDialog(this, "Conta Poupança criada!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            dispose();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao criar conta: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
