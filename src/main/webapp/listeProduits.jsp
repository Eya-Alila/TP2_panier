<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Produits</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f6f9;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 85%;
            margin: 40px auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
        }

        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 25px;
        }

        h3 {
            color: #333;
            margin-top: 0;
        }

        .message {
            margin-bottom: 15px;
            padding: 10px;
            border-radius: 6px;
        }

        .error {
            background-color: #f8d7da;
            color: #842029;
        }

        .success {
            background-color: #d1e7dd;
            color: #0f5132;
        }

        .bloc {
            border: 1px solid #ddd;
            background-color: #fafafa;
            padding: 18px;
            margin-bottom: 20px;
            border-radius: 8px;
        }

        form {
            margin-bottom: 10px;
        }

        label {
            font-weight: bold;
            color: #333;
        }

        input, select {
            width: 100%;
            max-width: 400px;
            padding: 10px;
            margin: 6px 0 12px 0;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 14px;
        }

        .small-input {
            width: 80px;
            max-width: 80px;
            text-align: center;
        }

        button {
            background-color: #007bff;
            color: white;
            border: none;
            padding: 10px 16px;
            border-radius: 6px;
            cursor: pointer;
            font-size: 14px;
        }

        button:hover {
            background-color: #0056b3;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: center;
            vertical-align: middle;
        }

        th {
            background-color: #007bff;
            color: white;
        }

        tr:nth-child(even) {
            background-color: #f9f9f9;
        }

        .links {
            margin-top: 20px;
        }

        .links a {
            display: inline-block;
            margin-right: 10px;
            margin-bottom: 10px;
            text-decoration: none;
            color: white;
            background-color: #28a745;
            padding: 10px 14px;
            border-radius: 6px;
        }

        .links a:hover {
            background-color: #1e7e34;
        }

        .panier-form {
            display: flex;
            justify-content: center;
            align-items: center;
            gap: 8px;
            flex-wrap: wrap;
        }

        .panier-form input[type="number"] {
            margin: 0;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Liste des produits</h2>

    <c:if test="${not empty error}">
        <p class="message error">${error}</p>
    </c:if>

    <c:if test="${not empty success}">
        <p class="message success">${success}</p>
    </c:if>

    <div class="bloc">
        <h3>Filtrer par catégorie</h3>
        <form action="${pageContext.request.contextPath}/produits" method="get">
            <label>Catégorie :</label><br>
            <select name="categorieId">
                <option value="">Toutes les catégories</option>
                <c:forEach var="cat" items="${categories}">
                    <option value="${cat.idCategorie}" ${categorieSelectionnee == cat.idCategorie ? 'selected' : ''}>
                            ${cat.label}
                    </option>
                </c:forEach>
            </select>
            <br>
            <button type="submit">Filtrer</button>
        </form>
    </div>

    <div class="bloc">
        <h3>Ajouter un produit</h3>
        <form action="${pageContext.request.contextPath}/produits" method="post">
            <div>
                <label>Désignation :</label><br>
                <input type="text" name="designation" required>
            </div>

            <div>
                <label>Prix :</label><br>
                <input type="number" name="prix" step="0.01" min="0" required>
            </div>

            <div>
                <label>Quantité :</label><br>
                <input type="number" name="quantite" min="0" required>
            </div>

            <div>
                <label>Catégorie :</label><br>
                <select name="categorieId" required>
                    <option value="">-- Choisir --</option>
                    <c:forEach var="cat" items="${categories}">
                        <option value="${cat.idCategorie}">${cat.label}</option>
                    </c:forEach>
                </select>
            </div>

            <button type="submit">Ajouter produit</button>
        </form>
    </div>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Désignation</th>
            <th>Prix</th>
            <th>Quantité stock</th>
            <th>Catégorie</th>
            <th>Ajouter au panier</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="p" items="${produits}">
            <tr>
                <td>${p.idProduit}</td>
                <td>${p.designation}</td>
                <td>${p.prix}</td>
                <td>${p.quantite}</td>
                <td>${p.categorie.label}</td>
                <td>
                    <form class="panier-form" action="${pageContext.request.contextPath}/panier" method="post">
                        <input type="hidden" name="action" value="add">
                        <input type="hidden" name="id" value="${p.idProduit}">
                        <input class="small-input" type="number" name="quantite" value="1" min="1" max="${p.quantite}" required>
                        <button type="submit">Ajouter</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <div class="links">
        <a href="${pageContext.request.contextPath}/categories">Gérer les catégories</a>
        <a href="${pageContext.request.contextPath}/panier">Voir le panier</a>
        <a href="${pageContext.request.contextPath}/index.jsp">Retour accueil</a>
    </div>
</div>

</body>
</html>
