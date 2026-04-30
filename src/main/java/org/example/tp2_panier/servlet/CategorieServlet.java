package org.example.tp2_panier.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.example.tp2_panier.dao.CategorieDAO;
import org.example.tp2_panier.model.Categorie;

import java.io.IOException;

@WebServlet("/categories")
public class CategorieServlet extends HttpServlet {

    private final CategorieDAO categorieDAO = new CategorieDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("categories", categorieDAO.listerToutes());
        request.getRequestDispatcher("/listeCategories.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String label = request.getParameter("label");
        String description = request.getParameter("description");

        try {
            if (label == null || label.trim().isEmpty()) {
                throw new IllegalArgumentException("Le label de la catégorie est obligatoire.");
            }

            Categorie categorie = new Categorie(label.trim(), description);
            categorieDAO.ajouter(categorie);

            HttpSession session = request.getSession();
            session.setAttribute("success", "Catégorie ajoutée avec succès.");

            response.sendRedirect(request.getContextPath() + "/categories");

        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.setAttribute("categories", categorieDAO.listerToutes());
            request.getRequestDispatcher("/listeCategories.jsp").forward(request, response);
        }
    }
}