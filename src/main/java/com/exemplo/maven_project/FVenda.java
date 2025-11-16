package com.exemplo.maven_project;

import java.awt.EventQueue;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.MaskFormatter;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.JFormattedTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;

public class FVenda extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tfCodCli;
	private JTextField tfNomeCliente;
	private JFormattedTextField tfData;
	private JTextField tfCodProd;
	private JButton btPesquisarProduto;
	private JTextField tfNomeProduto;
	private JTextField tfPreco;
	private JTextField tfQuant;
	private JButton btAdicionarItem;
	private Venda v;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	private JTable table;
	private JLabel lbTotal;
	private JButton btFinalizarVenda;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FVenda frame = new FVenda();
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
	public FVenda() {
		setTitle("Venda");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 651, 487);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Código");
		lblNewLabel.setBounds(22, 32, 49, 14);
		contentPane.add(lblNewLabel);

		tfCodCli = new JTextField();
		tfCodCli.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				v = null;
				tfCodCli.setText("");
				tfNomeCliente.setText("");
				tfData.setText("");
				tfCodProd.setText("");
				tfNomeProduto.setText("");
				tfQuant.setText("");
				tfPreco.setText("");
				DefaultTableModel model = (DefaultTableModel) table.getModel();
				// Limpar todas as linhas da tabela
				model.setRowCount(0);
				lbTotal.setText("0.00");
			}

			@Override
			public void focusLost(FocusEvent e) {
				int valor;
				try {
					valor = Integer.parseInt(tfCodCli.getText());
				} catch (NumberFormatException err) {
					valor = 0; // Valor padrão caso o campo esteja vazio ou contenha um valor inválido
				}
				if (valor > 0) {
					Cliente c = new ClienteDAO().getByID(valor);
					if (c != null) {
						tfNomeCliente.setText(c.getNome());
						// Obter a data atual formatada
						SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
						String dataAtual = sdf.format(new Date());

						// Definir a data atual no campo
						tfData.setText(dataAtual);
						tfData.grabFocus();
						tfData.selectAll();
					} else {
						tfCodCli.setText("");
						tfNomeCliente.setText("");
					}
				}

			}
		});
		tfCodCli.setHorizontalAlignment(SwingConstants.RIGHT);
		tfCodCli.setColumns(10);
		tfCodCli.setBounds(81, 29, 96, 20);
		contentPane.add(tfCodCli);

		JButton btPesquisarCliente = new JButton("");
		btPesquisarCliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FConsulta frame = new FConsulta(new ClienteDAO());
				frame.setVisible(true);
				tfCodCli.setText(String.valueOf(frame.getCodigoSelecionado()));
				int valor;
				try {
					valor = Integer.parseInt(tfCodCli.getText());
				} catch (NumberFormatException err) {
					valor = 0; // Valor padrão caso o campo esteja vazio ou contenha um valor inválido
				}
				if (valor > 0) {
					Cliente c = new ClienteDAO().getByID(valor);
					if (c != null) {
						tfNomeCliente.setText(c.getNome());
						// Obter a data atual formatada
						SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
						String dataAtual = sdf.format(new Date());

						// Definir a data atual no campo
						tfData.setText(dataAtual);
						tfData.grabFocus();
					} else {
						tfCodCli.setText("");
						tfNomeCliente.setText("");
					}
				} else {
					tfCodCli.setText("");
					tfNomeCliente.setText("");
				}

			}
		});
		btPesquisarCliente.setIcon(new ImageIcon(FVenda.class.getResource("/app/find.png")));
		btPesquisarCliente.setBounds(181, 29, 33, 23);
		contentPane.add(btPesquisarCliente);

		tfNomeCliente = new JTextField();
		tfNomeCliente.setEditable(false);
		tfNomeCliente.setBounds(224, 29, 366, 20);
		contentPane.add(tfNomeCliente);
		tfNomeCliente.setColumns(10);

		JLabel lblNewLabel_1 = new JLabel("Data");
		lblNewLabel_1.setBounds(22, 63, 49, 14);
		contentPane.add(lblNewLabel_1);

		tfData = new JFormattedTextField();
		tfData.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				// Conversão de String para java.util.Date
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				java.util.Date utilDate = null;
				try {
					utilDate = sdf.parse(tfData.getText());
				} catch (ParseException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}

				// Conversão para java.sql.Date
				java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());

				int CodCli = Integer.parseInt(tfCodCli.getText());
				// Cria o objeto Venda
				Cliente c = new ClienteDAO().getByID(CodCli);
				v = new Venda(sqlDate, c);
			}
		});
		tfData.setBounds(81, 60, 96, 20);
		try {
			MaskFormatter dateMask = new MaskFormatter("##/##/####");
			dateMask.setPlaceholderCharacter('_');
			tfData.setFormatterFactory(new DefaultFormatterFactory(dateMask));
		} catch (ParseException e) {
			e.printStackTrace();
		}
		contentPane.add(tfData);

		tfCodProd = new JTextField();
		tfCodProd.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				tfCodProd.setText("");
				tfNomeProduto.setText("");
				tfQuant.setText("");
				tfPreco.setText("");
			}
		});
		tfCodProd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		tfCodProd.setBounds(81, 109, 96, 20);
		contentPane.add(tfCodProd);
		tfCodProd.setColumns(10);

		btPesquisarProduto = new JButton("");
		btPesquisarProduto.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FConsulta frame = new FConsulta(new ProdutoDAO());
				frame.setVisible(true);
				tfCodProd.setText(String.valueOf(frame.getCodigoSelecionado()));
				int valor;
				try {
					valor = Integer.parseInt(tfCodProd.getText());
				} catch (NumberFormatException err) {
					valor = 0; // Valor padrão caso o campo esteja vazio ou contenha um valor inválido
				}
				if (valor > 0) {
					Produto p = new ProdutoDAO().getByID(valor);
					if (p != null) {
						tfNomeProduto.setText(p.getNome());
						tfPreco.setText(String.format("%.2f", p.getPrecoVenda()));
						tfQuant.grabFocus();
					} else {
						tfCodProd.setText("");
						tfPreco.setText("");
						tfNomeProduto.setText("");
						tfQuant.setText("");
					}
				} else {
					tfCodProd.setText("");
					tfPreco.setText("");
					tfNomeProduto.setText("");
					tfQuant.setText("");
				}
			}
		});
		btPesquisarProduto.setIcon(new ImageIcon(FVenda.class.getResource("/app/find.png")));
		btPesquisarProduto.setBounds(181, 109, 33, 23);
		contentPane.add(btPesquisarProduto);

		tfNomeProduto = new JTextField();
		tfNomeProduto.setEditable(false);
		tfNomeProduto.setBounds(224, 112, 366, 20);
		contentPane.add(tfNomeProduto);
		tfNomeProduto.setColumns(10);

		tfPreco = new JTextField();
		tfPreco.setBounds(81, 140, 96, 20);
		contentPane.add(tfPreco);
		tfPreco.setColumns(10);

		tfQuant = new JTextField();
		tfQuant.setBounds(81, 171, 96, 20);
		contentPane.add(tfQuant);
		tfQuant.setColumns(10);

		btAdicionarItem = new JButton("Adicionar Item");
		btAdicionarItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int CodProd = Integer.parseInt(tfCodProd.getText());
				int Quant = Integer.parseInt(tfQuant.getText());
				double Preco = Double.parseDouble(tfPreco.getText().replace(",", "."));
				int idDetalhe = 0;
				if (v.getIdVenda()==0) {
					v.setIdVenda(new VendaDAO().salvar(v));
				}
				Produto p = new ProdutoDAO().getByID(CodProd);
				DetalheVenda dv = new DetalheVenda(v, p, Quant, Preco);				
				idDetalhe = new DetalheVendaDAO().salvar(dv);
				// adicionar no grid
				DefaultTableModel model = (DefaultTableModel) table.getModel();
				Object[] row = { String.valueOf(idDetalhe), String.valueOf(CodProd), tfNomeProduto.getText(),
						String.valueOf(Quant), String.format("%.2f", Preco), String.format("%.2f", Quant * Preco) };
				model.addRow(row);
				lbTotal.setText(String.format("%.2f", new VendaDAO().calcularTotal(v)));
				tfCodProd.grabFocus();
			}
		});
		btAdicionarItem.setBounds(181, 170, 145, 23);
		contentPane.add(btAdicionarItem);

		lblNewLabel_2 = new JLabel("Produto");
		lblNewLabel_2.setBounds(22, 112, 49, 14);
		contentPane.add(lblNewLabel_2);

		lblNewLabel_3 = new JLabel("Preço");
		lblNewLabel_3.setBounds(22, 143, 49, 14);
		contentPane.add(lblNewLabel_3);

		lblNewLabel_4 = new JLabel("Quantidade");
		lblNewLabel_4.setBounds(22, 174, 49, 14);
		contentPane.add(lblNewLabel_4);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(24, 211, 583, 184);
		contentPane.add(scrollPane);

		table = new JTable();
		table.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "Id", "Cod Prod", "Produto", "Quant", "Pre\u00E7o", "Subtotal" }));
		table.getColumnModel().getColumn(0).setPreferredWidth(50);
		table.getColumnModel().getColumn(0).setMinWidth(50);
		table.getColumnModel().getColumn(0).setMaxWidth(50);
		table.getColumnModel().getColumn(1).setPreferredWidth(60);
		table.getColumnModel().getColumn(1).setMinWidth(60);
		table.getColumnModel().getColumn(1).setMaxWidth(60);
		table.getColumnModel().getColumn(2).setPreferredWidth(200);
		table.getColumnModel().getColumn(2).setMinWidth(200);
		table.getColumnModel().getColumn(2).setMaxWidth(300);
		table.getColumnModel().getColumn(3).setPreferredWidth(50);
		table.getColumnModel().getColumn(3).setMinWidth(50);
		table.getColumnModel().getColumn(3).setMaxWidth(50);
		table.getColumnModel().getColumn(4).setPreferredWidth(50);
		table.getColumnModel().getColumn(4).setMinWidth(50);
		table.getColumnModel().getColumn(4).setMaxWidth(50);
		table.getColumnModel().getColumn(5).setPreferredWidth(50);
		table.getColumnModel().getColumn(5).setMinWidth(50);
		table.getColumnModel().getColumn(5).setMaxWidth(50);
		scrollPane.setViewportView(table);

		btFinalizarVenda = new JButton("Finalizar Venda");
		btFinalizarVenda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tfCodCli.grabFocus();
			}
		});
		btFinalizarVenda.setBounds(61, 416, 170, 23);
		contentPane.add(btFinalizarVenda);

		JLabel lblNewLabel_5 = new JLabel("Total: ");
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_5.setBounds(405, 406, 96, 28);
		contentPane.add(lblNewLabel_5);

		lbTotal = new JLabel("0,00");
		lbTotal.setHorizontalAlignment(SwingConstants.RIGHT);
		lbTotal.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lbTotal.setBounds(511, 406, 96, 28);
		contentPane.add(lbTotal);
	}

	public JFormattedTextField getFormattedTextField() {
		return tfData;
	}

	public JLabel getLbTotal() {
		return lbTotal;
	}

	public JButton getBtFinalizarVenda() {
		return btFinalizarVenda;
	}
}
