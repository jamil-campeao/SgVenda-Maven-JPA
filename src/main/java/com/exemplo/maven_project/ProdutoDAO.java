package com.exemplo.maven_project;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO implements Cadastro {
    private EntityManagerFactory emf;
    private EntityManager em;

    // Construtor para inicializar a EntityManagerFactory e o EntityManager
    public ProdutoDAO() {
        emf = Persistence.createEntityManagerFactory("sgvendaPU");
        em = emf.createEntityManager();
    }

    // Salvar produto
    public void salvar(Produto produto) {
        em.getTransaction().begin();
        em.persist(produto);
        em.getTransaction().commit();
    }

    // Alterar produto
    public void alterar(Produto produto) {
        em.getTransaction().begin();
        em.merge(produto);
        em.getTransaction().commit();
    }

    // Excluir produto
    public void excluir(Produto produto) {
        em.getTransaction().begin();
        produto = em.merge(produto);  // Para garantir que o objeto está no estado gerenciado
        em.remove(produto);
        em.getTransaction().commit();
    }

    // Listar todos os produtos
    public List<Produto> listar() {
        TypedQuery<Produto> query = em.createQuery("SELECT p FROM Produto p", Produto.class);
        return query.getResultList();
    }

    // Buscar produto por nome
    @Override
    public List<Busca> buscar(String nome) {
    	List<Busca> produtos = new ArrayList<>();  
        String query = "SELECT p FROM Produto p WHERE p.nome LIKE :nome ORDER BY p.nome";
        List<Produto> result = em.createQuery(query, Produto.class)
                 .setParameter("nome", "%" + nome + "%")
                 .getResultList();
        for (Produto p : result) {
            produtos.add(new Busca(p.getIdProduto(), p.getNome()));
        }
        return produtos;
    }

    // Buscar produto por ID
    public Produto getByID(int id) {
        return em.find(Produto.class, id);
    }

    // Fechar a conexão
    public void close() {
        em.close();
        emf.close();
    }
}

