package org.example.tp2_panier.model;

import org.example.tp2_panier.exception.StockInsuffisantException;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

public class Panier implements Serializable {

    private static final long serialVersionUID = 1L;

    private Map<Produit, Integer> items = new LinkedHashMap<>();

    public Panier() {
    }

    public Map<Produit, Integer> getItems() {
        return items;
    }

    public void setItems(Map<Produit, Integer> items) {
        this.items = items;
    }

    public void ajouterProduit(Produit produit, int quantite) {
        if (produit == null) {
            throw new IllegalArgumentException("Produit invalide.");
        }

        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité doit être supérieure à 0.");
        }

        int stock = produit.getQuantite() == null ? 0 : produit.getQuantite();
        int dejaDansPanier = items.getOrDefault(produit, 0);
        int nouvelleQuantite = dejaDansPanier + quantite;

        if (nouvelleQuantite > stock) {
            throw new StockInsuffisantException(
                    "Stock insuffisant pour le produit \"" + produit.getDesignation()
                            + "\". Stock = " + stock
                            + ", déjà dans le panier = " + dejaDansPanier
                            + ", quantité demandée = " + quantite
            );
        }

        items.put(produit, nouvelleQuantite);
    }

    public void retirerProduitParId(Integer idProduit) {
        if (idProduit == null) return;

        Produit aSupprimer = null;
        for (Produit produit : items.keySet()) {
            if (produit.getIdProduit() != null && produit.getIdProduit().equals(idProduit)) {
                aSupprimer = produit;
                break;
            }
        }

        if (aSupprimer != null) {
            items.remove(aSupprimer);
        }
    }

    public void viderPanier() {
        items.clear();
    }

    public boolean isVide() {
        return items.isEmpty();
    }

    public int getNombreArticles() {
        return items.values().stream().mapToInt(Integer::intValue).sum();
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;

        for (Map.Entry<Produit, Integer> entry : items.entrySet()) {
            Produit produit = entry.getKey();
            Integer qte = entry.getValue();
            total = total.add(produit.getPrix().multiply(BigDecimal.valueOf(qte)));
        }

        return total;
    }
}