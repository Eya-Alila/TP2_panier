package org.example.tp2_panier.dao;

import jakarta.persistence.EntityManager;
import org.example.tp2_panier.model.Produit;
import org.example.tp2_panier.util.JPAUtil;

import java.util.List;

public class ProduitDAO {

    public void ajouter(Produit produit) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(produit);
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

    public Produit trouverParId(Integer id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Produit.class, id);
        } finally {
            em.close();
        }
    }

    public List<Produit> listerTous() {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                            "SELECT p FROM Produit p JOIN FETCH p.categorie ORDER BY p.idProduit DESC",
                            Produit.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Produit> listerParCategorie(Integer categorieId) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                            "SELECT p FROM Produit p JOIN FETCH p.categorie c WHERE c.idCategorie = :id ORDER BY p.idProduit DESC",
                            Produit.class)
                    .setParameter("id", categorieId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}