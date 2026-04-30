package org.example.tp2_panier.dao;

import jakarta.persistence.EntityManager;
import org.example.tp2_panier.model.Categorie;
import org.example.tp2_panier.util.JPAUtil;

import java.util.List;

public class CategorieDAO {

    public void ajouter(Categorie categorie) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(categorie);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public Categorie trouverParId(Integer id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Categorie.class, id);
        } finally {
            em.close();
        }
    }

    public List<Categorie> listerToutes() {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT c FROM Categorie c ORDER BY c.idCategorie DESC", Categorie.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}