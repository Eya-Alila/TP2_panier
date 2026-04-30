package org.example.tp2_panier.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.example.tp2_panier.dao.CategorieDAO;
import org.example.tp2_panier.dao.ProduitDAO;
import org.example.tp2_panier.model.Categorie;
import org.example.tp2_panier.model.Produit;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/produits")
public class ProduitServlet extends HttpServlet {

    private final ProduitDAO produitDAO = new ProduitDAO();
    private final CategorieDAO categorieDAO = new CategorieDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Produit> produits;
        String categorieIdParam = request.getParameter("categorieId");

        try {
            if (categorieIdParam != null && !categorieIdParam.isBlank()) {
                Integer categorieId = Integer.parseInt(categorieIdParam);
                produits = produitDAO.listerParCategorie(categorieId);
                request.setAttribute("categorieSelectionnee", categorieId);
            } else {
                produits = produitDAO.listerTous();
            }

            request.setAttribute("produits", produits);
            request.setAttribute("categories", categorieDAO.listerToutes());

            HttpSession session = request.getSession();
            String success = (String) session.getAttribute("success");
            if (success != null) {
                request.setAttribute("success", success);
                session.removeAttribute("success");
            }

            request.getRequestDispatcher("/listeProduits.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("error", "Erreur lors du chargement des produits : " + e.getMessage());
            request.setAttribute("produits", produitDAO.listerTous());
            request.setAttribute("categories", categorieDAO.listerToutes());
            request.getRequestDispatcher("/listeProduits.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String designation = request.getParameter("designation");
            String prixStr = request.getParameter("prix");
            String quantiteStr = request.getParameter("quantite");
            String categorieIdStr = request.getParameter("categorieId");

            if (designation == null || designation.trim().isEmpty()) {
                throw new IllegalArgumentException("La désignation est obligatoire.");
            }

            if (prixStr == null || prixStr.trim().isEmpty()) {
                throw new IllegalArgumentException("Le prix est obligatoire.");
            }

            if (quantiteStr == null || quantiteStr.trim().isEmpty()) {
                throw new IllegalArgumentException("La quantité est obligatoire.");
            }

            if (categorieIdStr == null || categorieIdStr.trim().isEmpty()) {
                throw new IllegalArgumentException("La catégorie est obligatoire.");
            }

            BigDecimal prix = new BigDecimal(prixStr);
            Integer quantite = Integer.parseInt(quantiteStr);
            Integer categorieId = Integer.parseInt(categorieIdStr);

            Categorie categorie = categorieDAO.trouverParId(categorieId);
            if (categorie == null) {
                throw new IllegalArgumentException("Catégorie introuvable.");
            }

            Produit produit = new Produit(designation.trim(), prix, quantite, categorie);
            produitDAO.ajouter(produit);

            HttpSession session = request.getSession();
            session.setAttribute("success", "Produit ajouté avec succès.");

            response.sendRedirect(request.getContextPath() + "/produits");

        } catch (Exception e) {
            request.setAttribute("error", "Erreur lors de l'ajout du produit : " + e.getMessage());
            request.setAttribute("produits", produitDAO.listerTous());
            request.setAttribute("categories", categorieDAO.listerToutes());
            request.getRequestDispatcher("/listeProduits.jsp").forward(request, response);
        }
    }
}