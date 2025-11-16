package com.exemplo.maven_project;

import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;

public class FConsulta extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTable table;
	private int codigoSelecionado = 0;

	
	/**
	 * Create the frame.
	 */
    public FConsulta(Cadastro c) {
    	setModal(true); // Torna o diálogo modal
		setTitle("Consulta");
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowActivated(WindowEvent e) {
				List <Busca> b = c.buscar("");
				// Obter o modelo da tabela
				DefaultTableModel model = (DefaultTableModel) table.getModel();

				// Limpar todas as linhas do modelo antes de adicionar novos dados
				model.setRowCount(0);

				// Iterar sobre a lista e adicionar cada item à tabela
				for (Busca item : b) {
				    // Criar uma linha com os dados da lista
				    Object[] row = { item.getCodigo(), item.getNome() };
				    model.addRow(row);
				}
			}
			
		});
		setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		textField = new JTextField();
		textField.setBounds(10, 11, 288, 20);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton = new JButton("Pesquisar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				List <Busca> b = c.buscar(textField.getText());
				// Obter o modelo da tabela
				DefaultTableModel model = (DefaultTableModel) table.getModel();

				// Limpar todas as linhas do modelo antes de adicionar novos dados
				model.setRowCount(0);

				// Iterar sobre a lista e adicionar cada item à tabela
				for (Busca item : b) {
				    // Criar uma linha com os dados da lista
				    Object[] row = { item.getCodigo(), item.getNome() };
				    model.addRow(row);
				}
			}
		});
		btnNewButton.setBounds(308, 10, 118, 23);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("OK");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int selectedRow = table.getSelectedRow();
		        if (selectedRow != -1) {
		            codigoSelecionado = (int) table.getValueAt(selectedRow, 0); // Pega o código da linha selecionada		            
		            dispose(); // Fecha a janela
		        } else {
		        	JOptionPane.showMessageDialog(FConsulta.this, "Selecione um item da tabela!", "Aviso", JOptionPane.WARNING_MESSAGE);
		        }
			}
		});
		btnNewButton_1.setBounds(92, 229, 112, 23);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Cancelar");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				codigoSelecionado = 0;		            
	            dispose(); // Fecha a janela
			}
		});
		btnNewButton_2.setBounds(214, 229, 112, 23);
		contentPane.add(btnNewButton_2);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 44, 416, 174);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null},
			},
			new String[] {
				"C\u00F3digo", "Nome"
			}
		));
		table.getColumnModel().getColumn(0).setPreferredWidth(60);
		table.getColumnModel().getColumn(0).setMinWidth(50);
		table.getColumnModel().getColumn(0).setMaxWidth(70);
		table.getColumnModel().getColumn(1).setPreferredWidth(200);
		table.getColumnModel().getColumn(1).setMinWidth(100);
		scrollPane.setViewportView(table);
	}
    
    public int getCodigoSelecionado() {
        return codigoSelecionado;
    }
}
