package com.exemplo.maven_project;

import jakarta.persistence.*;

@Entity
@Table(name = "detalhevenda")
public class DetalheVenda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "iddetalhe")
    private int idDetalhe;

    @ManyToOne
    @JoinColumn(name = "idvenda", referencedColumnName = "idvenda")
    private Venda venda;

    @ManyToOne
    @JoinColumn(name = "idproduto", referencedColumnName = "idproduto")
    private Produto produto;

    @Column(name = "quantidade")
    private int quantidade;

    @Column(name = "precovenda")
    private double precoVenda;  
    
    // Construtor padrão
    public DetalheVenda() {
    }
    
    public DetalheVenda(Venda venda, Produto produto, int quantidade, double precoVenda) {
		super();
		this.venda = venda;
		this.produto = produto;
		this.quantidade = quantidade;
		this.precoVenda = precoVenda;
	}

	// Getters e Setters
    public int getIdDetalhe() {
        return idDetalhe;
    }

    public void setIdDetalhe(int idDetalhe) {
        this.idDetalhe = idDetalhe;
    }

    public Venda getVenda() {
        return venda;
    }

    public void setVenda(Venda venda) {
        this.venda = venda;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(double precoVenda) {
        this.precoVenda = precoVenda;
    }
}
