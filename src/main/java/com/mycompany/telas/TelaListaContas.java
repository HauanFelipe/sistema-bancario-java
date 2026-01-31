package com.mycompany.telas;

import com.mycompany.dao.ContaDAO;
import com.mycompany.dao.ContaDAOJdbc;
import com.mycompany.entidades.Conta;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TelaListaContas extends JDialog {

    public TelaListaContas(Frame owner) {
        super(owner, "Contas Bancárias", true);

        setSize(500, 400);
        setLocationRelativeTo(owner);
        setResizable(false);

        JPanel painel = new JPanel(new BorderLayout(10, 15));
        painel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel("Lista de Contas", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));

        painel.add(titulo, BorderLayout.NORTH);

        JTextArea area = new JTextArea();
        area.setEditable(false);

        JScrollPane scroll = new JScrollPane(area);

        painel.add(scroll, BorderLayout.CENTER);

        setContentPane(painel);

        try {
            ContaDAO contaDAO = new ContaDAOJdbc();
            List<Conta> lista = contaDAO.listarTodas();

            if (lista.isEmpty()) {
                area.setText("Nenhuma conta cadastrada.");
            } else {
                StringBuilder sb = new StringBuilder();

                for (Conta c : lista) {
                    sb.append(c.toString()).append("\n");
                }

                area.setText(sb.toString());
            }

        } catch (SQLException ex) {
            area.setText("Erro: " + ex.getMessage());
        }
    }
}
