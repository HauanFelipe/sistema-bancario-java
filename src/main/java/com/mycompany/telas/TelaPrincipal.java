package com.mycompany.telas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    public TelaPrincipal() {
        setTitle("Sistema Bancário - Jax Bank");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 500);
        setLocationRelativeTo(null); // centraliza
        setResizable(false);

        // Painel principal com margem
        JPanel painelPrincipal = new JPanel();
        painelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));
        painelPrincipal.setLayout(new BorderLayout(0, 20));

        // Título
        JLabel lblTitulo = new JLabel("Sistema Bancário", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 22));

        JLabel lblSubtitulo = new JLabel("Escolha uma operação", SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel painelTitulo = new JPanel(new GridLayout(2, 1, 0, 5));
        painelTitulo.add(lblTitulo);
        painelTitulo.add(lblSubtitulo);

        // Painel de botões
        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new GridLayout(0, 1, 8, 8));

        JButton btnCadastrarCliente = new JButton("Cadastrar Cliente");
        JButton btnAbrirContaCorrente = new JButton("Abrir Conta Corrente");
        JButton btnAbrirContaPoupanca = new JButton("Abrir Conta Poupança");
        JButton btnDepositar = new JButton("Depositar");
        JButton btnSacar = new JButton("Sacar");
        JButton btnTransferir = new JButton("Transferir");
        JButton btnListarClientes = new JButton("Listar Clientes");
        JButton btnListarContas = new JButton("Listar Contas");
        JButton btnSair = new JButton("Sair");

        painelBotoes.add(btnCadastrarCliente);
        painelBotoes.add(btnAbrirContaCorrente);
        painelBotoes.add(btnAbrirContaPoupanca);
        painelBotoes.add(btnDepositar);
        painelBotoes.add(btnSacar);
        painelBotoes.add(btnTransferir);
        painelBotoes.add(btnListarClientes);
        painelBotoes.add(btnListarContas);
        painelBotoes.add(btnSair);

        // Monta tudo no painel principal
        painelPrincipal.add(painelTitulo, BorderLayout.NORTH);
        painelPrincipal.add(painelBotoes, BorderLayout.CENTER);

        setContentPane(painelPrincipal);

        // Ações
        btnCadastrarCliente.addActionListener(e ->
                new TelaCadastroCliente(this).setVisible(true)
        );

        btnAbrirContaCorrente.addActionListener(e ->
                new TelaCadastroContaCorrente(this).setVisible(true)
        );

        btnAbrirContaPoupanca.addActionListener(e ->
                new TelaCadastroContaPoupanca(this).setVisible(true)
        );

        btnDepositar.addActionListener(e ->
                new TelaDeposito(this).setVisible(true)
        );

        btnSacar.addActionListener(e ->
                new TelaSaque(this).setVisible(true)
        );

        btnTransferir.addActionListener(e ->
                new TelaTransferencia(this).setVisible(true)
        );

        btnListarClientes.addActionListener(e ->
                new TelaListaClientes(this).setVisible(true)
        );

        btnListarContas.addActionListener(e ->
                new TelaListaContas(this).setVisible(true)
        );

        btnSair.addActionListener(e -> System.exit(0));
    }
}
