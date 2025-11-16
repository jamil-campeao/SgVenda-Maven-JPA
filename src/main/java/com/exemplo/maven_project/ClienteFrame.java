package com.exemplo.maven_project;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;


public class ClienteFrame extends JFrame {
    private JTextField tfNome;
    private JTextField tfCpf;
    private JTextField tfFone;
    private JButton btnSalvar;
    private JButton btnAlterar;
    private JButton btnExcluir;

    public ClienteFrame() {
        setTitle("Cadastro de Cliente");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2));

        JLabel lblNome = new JLabel("Nome:");
        tfNome = new JTextField();
        JLabel lblCpf = new JLabel("CPF:");
        tfCpf = new JTextField();
        JLabel lblFone = new JLabel("Telefone:");
        tfFone = new JTextField();

        btnSalvar = new JButton("Salvar");
        btnAlterar = new JButton("Alterar");
        btnExcluir = new JButton("Excluir");

        panel.add(lblNome);
        panel.add(tfNome);
        panel.add(lblCpf);
        panel.add(tfCpf);
        panel.add(lblFone);
        panel.add(tfFone);
        panel.add(btnSalvar);
        panel.add(btnAlterar);

        add(panel, BorderLayout.CENTER);
        add(btnExcluir, BorderLayout.SOUTH);

        // Ações dos botões
        btnSalvar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                salvarCliente();
            }
        });

        btnAlterar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                alterarCliente();
            }
        });

        btnExcluir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                excluirCliente();
            }
        });
    }

    private void salvarCliente() {
        String nome = tfNome.getText();
        String cpf = tfCpf.getText();
        String fone = tfFone.getText();

        Cliente cliente = new Cliente();
        cliente.setNome(nome);
        cliente.setCpf(cpf);
        cliente.setFone(fone);

        ClienteDAO clienteDAO = new ClienteDAO();
        clienteDAO.salvar(cliente); // Método para salvar no banco de dados
    }

    private void alterarCliente() {
        // Lógica para alterar cliente
    }

    private void excluirCliente() {
        // Lógica para excluir cliente
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                ClienteFrame frame = new ClienteFrame();
                frame.setVisible(true);
            }
        });
    }
}

