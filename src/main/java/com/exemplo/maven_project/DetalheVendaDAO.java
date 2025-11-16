package com.exemplo.maven_project;

import jakarta.persistence.*;
import java.util.List;

public class DetalheVendaDAO {

    private EntityManagerFactory emf;
    private EntityManager em;

    // Construtor para inicializar a EntityManagerFactory e o EntityManager
    public DetalheVendaDAO() {
        emf = Persistence.createEntityManagerFactory("sgvendaPU");
        em = emf.createEntityManager();
    }

    // Salvar detalhe de venda
    public int salvar(DetalheVenda detalheVenda) {
        em.getTransaction().begin();
        em.persist(detalheVenda);
        em.getTransaction().commit();
        return detalheVenda.getIdDetalhe();
    }

    // Alterar detalhe de venda
    public void alterar(DetalheVenda detalheVenda) {
        em.getTransaction().begin();
        em.merge(detalheVenda);
        em.getTransaction().commit();
    }

    // Excluir detalhe de venda
    public void excluir(DetalheVenda detalheVenda) {
        em.getTransaction().begin();
        detalheVenda = em.merge(detalheVenda); // Para garantir que o objeto está no estado gerenciado
        em.remove(detalheVenda);
        em.getTransaction().commit();
    }

    // Listar todos os detalhes de venda
    public List<DetalheVenda> listar() {
        TypedQuery<DetalheVenda> query = em.createQuery("SELECT d FROM DetalheVenda d", DetalheVenda.class);
        return query.getResultList();
    }

    // Buscar detalhe de venda por ID
    public DetalheVenda getByID(int id) {
        return em.find(DetalheVenda.class, id);
    }

    // Fechar a conexão
    public void close() {
        em.close();
        emf.close();
    }
}

