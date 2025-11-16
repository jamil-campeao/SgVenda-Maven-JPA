package com.exemplo.maven_project;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

import javax.swing.SwingConstants;
import javax.swing.ImageIcon;

public class FCliente extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JButton btnCancelar;
	private JButton btnExcluir;
	private JButton btnNewButton;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FCliente frame = new FCliente();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public FCliente() {
		setTitle("Cadastro de Cliente");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 514, 333);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Código");
		lblNewLabel.setBounds(33, 40, 49, 14);
		contentPane.add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("Nome");
		lblNewLabel_1.setBounds(33, 82, 49, 14);
		contentPane.add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("CPF");
		lblNewLabel_2.setBounds(33, 127, 84, 14);
		contentPane.add(lblNewLabel_2);

		JButton btnOK = new JButton("OK");
		btnOK.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int idCliente;				
				try {
					idCliente = Integer.parseInt(textField.getText());
				} catch (NumberFormatException err) {
					idCliente = 0;
				}
				Cliente c = null;
				if (idCliente > 0) {					
					c = new ClienteDAO().getByID(idCliente);
					if (c != null) {
						c.setNome(textField_1.getText());
						c.setCpf(textField_2.getText());
						c.setFone(textField_3.getText());						
						new ClienteDAO().alterar(c); 
						textField.grabFocus();
					}
				}
				if (textField_1.getText().length()>0 && (idCliente == 0 || c == null)) {
					c = new Cliente();
					c.setNome(textField_1.getText());
					c.setCpf(textField_2.getText());
					c.setFone(textField_3.getText());										
					new ClienteDAO().salvar(c);
					textField.grabFocus();
				}
			}
		});
		btnOK.setBounds(130, 255, 89, 23);
		contentPane.add(btnOK);

		textField = new JTextField();
		textField.setHorizontalAlignment(SwingConstants.RIGHT);
		textField.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				textField.selectAll();
				textField_1.setText("");
				textField_2.setText("");
				textField_3.setText("");
				btnExcluir.setEnabled(false);
			}

			@Override
			public void focusLost(FocusEvent e) {
				int valor;
				try {
					valor = Integer.parseInt(textField.getText());
				} catch (NumberFormatException err) {
					valor = 0; // Valor padrão caso o campo esteja vazio ou contenha um valor inválido
				}
				if (valor > 0) {
					Cliente c = new ClienteDAO().getByID(valor);					
					if (c != null) {
						textField_1.setText(c.getNome());
						textField_2.setText(c.getCpf());
						textField_3.setText(c.getFone());						
						btnExcluir.setEnabled(true);
					} else {
						textField.setText("");
					}
				} else {
					textField.setText("");
				}
			}
		});
		textField.setBounds(130, 37, 96, 20);
		contentPane.add(textField);
		textField.setColumns(10);

		textField_1 = new JTextField();
		textField_1.setBounds(130, 79, 298, 20);
		contentPane.add(textField_1);
		textField_1.setColumns(10);

		textField_2 = new JTextField();
		textField_2.setHorizontalAlignment(SwingConstants.RIGHT);
		textField_2.setBounds(130, 124, 96, 20);
		contentPane.add(textField_2);
		textField_2.setColumns(10);

		JLabel lblNewLabel_3 = new JLabel("Fone");
		lblNewLabel_3.setBounds(33, 170, 84, 14);
		contentPane.add(lblNewLabel_3);

		textField_3 = new JTextField();
		textField_3.setHorizontalAlignment(SwingConstants.RIGHT);
		textField_3.setBounds(130, 167, 96, 20);
		contentPane.add(textField_3);
		textField_3.setColumns(10);

		btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textField.setText("");
				textField.grabFocus();
			}
		});
		btnCancelar.setBounds(229, 255, 89, 23);
		contentPane.add(btnCancelar);

		btnExcluir = new JButton("Excluir");
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int idCliente;
				try {
					idCliente = Integer.parseInt(textField.getText());
				} catch (NumberFormatException err) {
					idCliente = 0;
				}
				if (idCliente > 0) {
					Cliente c = new ClienteDAO().getByID(idCliente);
					if (c != null) {
						if (JOptionPane.showConfirmDialog(null, "Excluir Registro?", "Confirmação",
								JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
							new ClienteDAO().excluir(c);
							textField.setText("");
							textField.grabFocus();
						}

					}
				}
			}
		});
		btnExcluir.setBounds(328, 255, 89, 23);
		contentPane.add(btnExcluir);

		btnNewButton = new JButton("Pesquisar");
		btnNewButton.setIcon(new ImageIcon(FCliente.class.getResource("/app/find.png")));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FConsulta frame = new FConsulta(new ClienteDAO());
				frame.setVisible(true);
				textField.setText(String.valueOf(frame.getCodigoSelecionado()));
				int valor;
				try {
					valor = Integer.parseInt(textField.getText());
				} catch (NumberFormatException err) {
					valor = 0; // Valor padrão caso o campo esteja vazio ou contenha um valor inválido
				}
				if (valor > 0) {
					Cliente c = new ClienteDAO().getByID(valor);
					if (c != null) {
						textField_1.setText(c.getNome());
						textField_2.setText(c.getCpf());
						textField_3.setText(c.getFone());						
						btnExcluir.setEnabled(true);
						textField_1.grabFocus();
					} else {
						textField.setText("");
					}
				} else {
					textField.setText("");
				}

			}
		});
		btnNewButton.setBounds(229, 36, 101, 23);
		contentPane.add(btnNewButton);
	}

	protected JButton getBtnExcluir() {
		return btnExcluir;
	}
	protected JButton getBtnCancelar() {
		return btnCancelar;
	}
}
