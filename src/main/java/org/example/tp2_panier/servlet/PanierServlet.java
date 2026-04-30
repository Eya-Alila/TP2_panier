package org.example.tp2_panier.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.example.tp2_panier.dao.ProduitDAO;
import org.example.tp2_panier.model.Panier;
import org.example.tp2_panier.model.Produit;

import java.io.IOException;

@WebServlet("/panier")
public class PanierServlet extends HttpServlet {

    private final ProduitDAO produitDAO = new ProduitDAO();

    private Panier getOrCreatePanier(HttpSession session) {
        Panier panier = (Panier) session.getAttribute("panier");
        if (panier == null) {
            panier = new Panier();
            session.setAttribute("panier", panier);
        }
        return panier;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Panier panier = getOrCreatePanier(session);

        String error = (String) session.getAttribute("error");
        if (error != null) {
            request.setAttribute("error", error);
            session.removeAttribute("error");
        }

        String success = (String) session.getAttribute("success");
        if (success != null) {
            request.setAttribute("success", success);
            session.removeAttribute("success");
        }

        request.setAttribute("panier", panier);
        request.getRequestDispatcher("/panier.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Panier panier = getOrCreatePanier(session);

        String action = request.getParameter("action");

        try {
            if (action == null || action.isBlank()) {
                action = "add";
            }

            switch (action) {
                case "add":
                    ajouterAuPanier(request, panier, session);
                    break;

                case "remove":
                    supprimerDuPanier(request, panier, session);
                    break;

                case "clear":
                    panier.viderPanier();
                    session.setAttribute("success", "Panier vidé avec succès.");
                    break;

                default:
                    throw new IllegalArgumentException("Action inconnue.");
            }

        } catch (Exception e) {
            session.setAttribute("error", e.getMessage());
        }

        session.setAttribute("panier", panier);
        response.sendRedirect(request.getContextPath() + "/panier");
    }

    private void ajouterAuPanier(HttpServletRequest request, Panier panier, HttpSession session) {
        Integer idProduit = Integer.parseInt(request.getParameter("id"));
        Integer quantite = Integer.parseInt(request.getParameter("quantite"));

        Produit produit = produitDAO.trouverParId(idProduit);
        if (produit == null) {
            throw new IllegalArgumentException("Produit introuvable.");
        }

        panier.ajouterProduit(produit, quantite);
        session.setAttribute("success", "Produit ajouté au panier.");
    }

    private void supprimerDuPanier(HttpServletRequest request, Panier panier, HttpSession session) {
        Integer idProduit = Integer.parseInt(request.getParameter("id"));
        panier.retirerProduitParId(idProduit);
        session.setAttribute("success", "Produit supprimé du panier.");
    }
}