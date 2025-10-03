package br.com.exemplo.model;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("meuPU");
        EntityManager em = emf.createEntityManager();

        Produto p1 = new Produto("Notebook", 3500.0);

        em.getTransaction().begin();
        em.persist(p1);
        em.getTransaction().commit();

        Produto encontrado = em.find(Produto.class, p1.getId());
        System.out.println("Produto salvo: " + encontrado.getNome() + " - R$ " + encontrado.getPreco());

        em.close();
        emf.close();
    }
}
