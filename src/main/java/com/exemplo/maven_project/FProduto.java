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

public class FProduto extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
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
					FProduto frame = new FProduto();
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
	public FProduto() {
		setTitle("Cadastro de Produto");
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

		JLabel lblNewLabel_2 = new JLabel("Preço de Venda");
		lblNewLabel_2.setBounds(33, 127, 84, 14);
		contentPane.add(lblNewLabel_2);

		JButton btnOK = new JButton("OK");
		btnOK.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int idProduto;
				double precoCusto;
				double precoVenda;
				int estoque;
				try {
					idProduto = Integer.parseInt(textField.getText());
				} catch (NumberFormatException err) {
					idProduto = 0;
				}
				try {
					precoVenda = Float.parseFloat(textField_2.getText().replace(",", "."));
				} catch (NumberFormatException err) {
					precoVenda = 0.0f;
				}
				try {
					precoCusto = Float.parseFloat(textField_3.getText().replace(",", "."));
				} catch (NumberFormatException err) {
					precoCusto = 0.0f;
				}
				try {
					estoque = Integer.parseInt(textField_4.getText());
				} catch (NumberFormatException err) {
					estoque = 0;
				}
				Produto p = null;
				if (idProduto > 0) {
					p = new ProdutoDAO().getByID(idProduto);
					if (p != null) {
						p.setNome(textField_1.getText());
						p.setPrecoVenda(precoVenda);
						p.setPrecoCusto(precoCusto);
						p.setEstoque(estoque);
						new ProdutoDAO().alterar(p);
						textField.grabFocus();
					}
				}
				if (textField_1.getText().length()>0 && (idProduto == 0 || p == null)) {
					p = new Produto();
					p.setNome(textField_1.getText());
					p.setPrecoVenda(precoVenda);
					p.setPrecoCusto(precoCusto);
					p.setEstoque(estoque);
					new ProdutoDAO().salvar(p);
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
				textField_4.setText("");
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
					Produto p = new ProdutoDAO().getByID(valor);
					if (p != null) {
						textField_1.setText(p.getNome());
						textField_2.setText(String.format("%.2f", p.getPrecoVenda()));
						textField_3.setText(String.format("%.2f", p.getPrecoCusto()));
						textField_4.setText(String.valueOf(p.getEstoque()));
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

		JLabel lblNewLabel_3 = new JLabel("Preço de Compra");
		lblNewLabel_3.setBounds(33, 170, 84, 14);
		contentPane.add(lblNewLabel_3);

		textField_3 = new JTextField();
		textField_3.setHorizontalAlignment(SwingConstants.RIGHT);
		textField_3.setBounds(130, 167, 96, 20);
		contentPane.add(textField_3);
		textField_3.setColumns(10);

		JLabel lblNewLabel_4 = new JLabel("Estoque");
		lblNewLabel_4.setBounds(33, 205, 49, 14);
		contentPane.add(lblNewLabel_4);

		textField_4 = new JTextField();
		textField_4.setHorizontalAlignment(SwingConstants.RIGHT);
		textField_4.setBounds(130, 202, 96, 20);
		contentPane.add(textField_4);
		textField_4.setColumns(10);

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
				int idProduto;
				try {
					idProduto = Integer.parseInt(textField.getText());
				} catch (NumberFormatException err) {
					idProduto = 0;
				}
				if (idProduto > 0) {
					Produto p = new ProdutoDAO().getByID(idProduto);
					if (p != null) {
						if (JOptionPane.showConfirmDialog(null, "Excluir Registro?", "Confirmação",
								JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
							new ProdutoDAO().excluir(p);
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
		btnNewButton.setIcon(new ImageIcon(FProduto.class.getResource("/app/find.png")));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FConsulta frame = new FConsulta(new ProdutoDAO());
				frame.setVisible(true);
				textField.setText(String.valueOf(frame.getCodigoSelecionado()));
				int valor;
				try {
					valor = Integer.parseInt(textField.getText());
				} catch (NumberFormatException err) {
					valor = 0; // Valor padrão caso o campo esteja vazio ou contenha um valor inválido
				}
				if (valor > 0) {
					Produto p = new ProdutoDAO().getByID(valor);
					if (p != null) {
						textField_1.setText(p.getNome());
						textField_2.setText(String.format("%.2f", p.getPrecoVenda()));
						textField_3.setText(String.format("%.2f", p.getPrecoCusto()));
						textField_4.setText(String.valueOf(p.getEstoque()));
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
