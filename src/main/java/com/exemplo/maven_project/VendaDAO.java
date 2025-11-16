package com.exemplo.maven_project;

import jakarta.persistence.*;
import java.util.List;

public class VendaDAO {

    private EntityManagerFactory emf;
    private EntityManager em;

    // Construtor para inicializar a EntityManagerFactory e o EntityManager
    public VendaDAO() {
        emf = Persistence.createEntityManagerFactory("sgvendaPU");
        em = emf.createEntityManager();
    }

    // Salvar venda
    public int salvar(Venda venda) {
        em.getTransaction().begin();
        em.persist(venda);
        em.getTransaction().commit();
        return venda.getIdVenda();
    }

    // Alterar venda
    public void alterar(Venda venda) {
        em.getTransaction().begin();
        em.merge(venda);
        em.getTransaction().commit();
    }

    // Excluir venda
    public void excluir(Venda venda) {
        em.getTransaction().begin();
        venda = em.merge(venda); // Para garantir que o objeto está no estado gerenciado
        em.remove(venda);
        em.getTransaction().commit();
    }

    // Listar todas as vendas
    public List<Venda> listar() {
        TypedQuery<Venda> query = em.createQuery("SELECT v FROM Venda v", Venda.class);
        return query.getResultList();
    }

    // Buscar venda por ID
    public Venda getByID(int id) {
        return em.find(Venda.class, id);
    }
    
 // Método para calcular o total da venda
    public double calcularTotal(Venda venda) {
        try {
            // Buscar os detalhes da venda (assumindo que a venda tem um idVenda)
            List<DetalheVenda> detalhes = em.createQuery("SELECT d FROM DetalheVenda d WHERE d.venda.idVenda = :idVenda", DetalheVenda.class)
                                             .setParameter("idVenda", venda.getIdVenda())
                                             .getResultList();

            // Calcular o total
            return detalhes.stream()
                           .mapToDouble(detalhe -> detalhe.getQuantidade() * detalhe.getPrecoVenda())
                           .sum();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao calcular total da venda: " + e.getMessage(), e);
        } finally {
        }
    }

    // Fechar a conexão
    public void close() {
        em.close();
        emf.close();
    }
}
