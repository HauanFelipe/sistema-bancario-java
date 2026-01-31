package com.mycompany.telas;

import com.mycompany.dao.ClienteDAO;
import com.mycompany.dao.ClienteDAOJdbc;
import com.mycompany.entidades.Cliente;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TelaListaClientes extends JDialog {

    public TelaListaClientes(Frame owner) {
        super(owner, "Clientes Cadastrados", true);

        setSize(500, 400);
        setLocationRelativeTo(owner);
        setResizable(false);

        JPanel painel = new JPanel(new BorderLayout(10, 15));
        painel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel("Lista de Clientes", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));

        painel.add(titulo, BorderLayout.NORTH);

        JTextArea area = new JTextArea();
        area.setEditable(false);

        JScrollPane scroll = new JScrollPane(area);

        painel.add(scroll, BorderLayout.CENTER);

        setContentPane(painel);

        try {
            ClienteDAO clienteDAO = new ClienteDAOJdbc();
            List<Cliente> lista = clienteDAO.listarTodos();

            if (lista.isEmpty()) {
                area.setText("Nenhum cliente cadastrado.");
            } else {
                StringBuilder sb = new StringBuilder();
                for (Cliente c : lista) {
                    sb.append("Nome: ").append(c.getNome())
                            .append(" | CPF: ").append(c.getCpf())
                            .append(" | Endereço: ").append(c.getEndereco())
                            .append("\n");
                }
                area.setText(sb.toString());
            }

        } catch (SQLException ex) {
            area.setText("Erro: " + ex.getMessage());
        }
    }
}
