package com.mycompany.telas;

import com.mycompany.dao.ClienteDAO;
import com.mycompany.dao.ClienteDAOJdbc;
import com.mycompany.dao.ContaDAO;
import com.mycompany.dao.ContaDAOJdbc;
import com.mycompany.entidades.Cliente;
import com.mycompany.entidades.Conta;
import com.mycompany.entidades.ContaCorrente;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;

public class TelaCadastroContaCorrente extends JDialog {

    private JTextField txtNumero;
    private JTextField txtCpfCliente;
    private JTextField txtLimite;

    private final ClienteDAO clienteDAO;
    private final ContaDAO contaDAO;

    public TelaCadastroContaCorrente(Frame owner) {
        super(owner, "Abrir Conta Corrente", true);
        this.clienteDAO = new ClienteDAOJdbc();
        this.contaDAO = new ContaDAOJdbc();

        setSize(420, 260);
        setLocationRelativeTo(owner);
        setResizable(false);

        JPanel painel = new JPanel(new BorderLayout(10, 15));
        painel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel lblTitulo = new JLabel("Abrir Conta Corrente", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        painel.add(lblTitulo, BorderLayout.NORTH);

        JPanel campos = new JPanel(new GridLayout(3, 2, 10, 10));

        campos.add(new JLabel("Número da Conta:"));
        txtNumero = new JTextField();
        campos.add(txtNumero);

        campos.add(new JLabel("CPF do Cliente:"));
        txtCpfCliente = new JTextField();
        campos.add(txtCpfCliente);

        campos.add(new JLabel("Limite Cheque Especial:"));
        txtLimite = new JTextField();
        campos.add(txtLimite);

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
        String limiteStr = txtLimite.getText().trim();

        if (numero.isEmpty() || cpf.isEmpty() || limiteStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double limite;
        try {
            limite = Double.parseDouble(limiteStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Limite inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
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

            ContaCorrente cc = new ContaCorrente(numero, cliente, limite);
            contaDAO.inserir(cc);

            JOptionPane.showMessageDialog(this, "Conta Corrente criada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            dispose();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao criar conta: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
