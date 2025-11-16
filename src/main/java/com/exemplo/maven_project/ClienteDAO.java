package com.exemplo.maven_project;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

public class ClienteDAO implements Cadastro{
    private EntityManagerFactory emf;
    private EntityManager em;

    public ClienteDAO() {
        emf = Persistence.createEntityManagerFactory("sgvendaPU");
        em = emf.createEntityManager();
    }

    // Salvar cliente
    public void salvar(Cliente cliente) {
        em.getTransaction().begin();
        em.persist(cliente);
        em.getTransaction().commit();
    }

    // Alterar cliente
    public void alterar(Cliente cliente) {
        em.getTransaction().begin();
        em.merge(cliente);
        em.getTransaction().commit();
    }

    // Excluir cliente
    public void excluir(Cliente cliente) {
        em.getTransaction().begin();
        cliente = em.merge(cliente);  // Para garantir que o objeto está no estado gerenciado
        em.remove(cliente);
        em.getTransaction().commit();
    }

    // Listar todos os clientes    
    public List<Cliente> listar() {
        TypedQuery<Cliente> query = em.createQuery("SELECT c FROM Cliente c", Cliente.class);
        return query.getResultList();
    }
    
    public List<Busca> buscar(String nome) {
        List<Busca> clientes = new ArrayList<>();       
        try {
            String query = "SELECT c FROM Cliente c WHERE c.nome LIKE :nome ORDER BY c.nome";
            List<Cliente> result = em.createQuery(query, Cliente.class)
                                     .setParameter("nome", "%" + nome + "%")
                                     .getResultList();
            for (Cliente c : result) {
                clientes.add(new Busca(c.getIdCliente(), c.getNome()));
            }
        } catch (Exception e) {
           // JOptionPane.showMessageDialog(null, "Erro ao buscar cliente por nome: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        } finally {
            //
        }
        return clientes;
    }



    // Buscar cliente por ID
    public Cliente getByID(int id) {
        return em.find(Cliente.class, id);
    }

    // Buscar cliente por CPF
    public Cliente buscarPorCpf(String cpf) {
        TypedQuery<Cliente> query = em.createQuery("SELECT c FROM Cliente c WHERE c.cpf = :cpf", Cliente.class);
        query.setParameter("cpf", cpf);
        List<Cliente> clientes = query.getResultList();
        return clientes.isEmpty() ? null : clientes.get(0);
    }

    // Fechar a conexão
    public void close() {
        em.close();
        emf.close();
    }
}

