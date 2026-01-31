package com.mycompany.telas;

import com.mycompany.dao.ClienteDAO;
import com.mycompany.dao.ClienteDAOJdbc;
import com.mycompany.entidades.Cliente;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;

public class TelaCadastroCliente extends JDialog {

    private JTextField txtNome;
    private JTextField txtCpf;
    private JTextField txtEndereco;

    private final ClienteDAO clienteDAO;

    public TelaCadastroCliente(Frame owner) {
        super(owner, "Cadastro de Cliente", true);
        this.clienteDAO = new ClienteDAOJdbc();

        setSize(420, 260);
        setLocationRelativeTo(owner);
        setResizable(false);

        JPanel painelPrincipal = new JPanel(new BorderLayout(0, 15));
        painelPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Título
        JLabel lblTitulo = new JLabel("Cadastro de Cliente", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));

        // Campos
        JPanel painelCampos = new JPanel(new GridLayout(3, 2, 10, 10));

        JLabel lblNome = new JLabel("Nome:");
        txtNome = new JTextField();

        JLabel lblCpf = new JLabel("CPF (somente números):");
        txtCpf = new JTextField();

        JLabel lblEndereco = new JLabel("Endereço:");
        txtEndereco = new JTextField();

        painelCampos.add(lblNome);
        painelCampos.add(txtNome);
        painelCampos.add(lblCpf);
        painelCampos.add(txtCpf);
        painelCampos.add(lblEndereco);
        painelCampos.add(txtEndereco);

        // Botões
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSalvar = new JButton("Salvar");
        JButton btnCancelar = new JButton("Cancelar");
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnCancelar);

        painelPrincipal.add(lblTitulo, BorderLayout.NORTH);
        painelPrincipal.add(painelCampos, BorderLayout.CENTER);
        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        setContentPane(painelPrincipal);

        btnSalvar.addActionListener(e -> salvarCliente());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void salvarCliente() {
        String nome = txtNome.getText().trim();
        String cpf = txtCpf.getText().trim();
        String endereco = txtEndereco.getText().trim();

        if (nome.isEmpty() || cpf.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Nome e CPF são obrigatórios.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Cliente existente = clienteDAO.buscarPorCpf(cpf);
            if (existente != null) {
                JOptionPane.showMessageDialog(this,
                        "Já existe cliente com esse CPF.",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Cliente cliente = new Cliente(nome, cpf, endereco);
            clienteDAO.inserir(cliente);

            JOptionPane.showMessageDialog(this,
                    "Cliente cadastrado com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);

            dispose();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Erro ao salvar cliente: " + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
