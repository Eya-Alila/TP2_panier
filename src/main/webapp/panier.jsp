<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Panier</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f6f9;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 80%;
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

        button {
            background-color: #dc3545;
            color: white;
            border: none;
            padding: 9px 14px;
            border-radius: 6px;
            cursor: pointer;
            font-size: 14px;
        }

        button:hover {
            background-color: #b02a37;
        }

        .clear-btn {
            background-color: #ff9800;
            margin-top: 15px;
        }

        .clear-btn:hover {
            background-color: #e68900;
        }

        .resume {
            margin-top: 20px;
            font-size: 16px;
            color: #333;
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

        .empty {
            text-align: center;
            font-size: 18px;
            color: #666;
            margin-top: 20px;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Contenu du panier</h2>

    <c:if test="${not empty error}">
        <p class="message error">${error}</p>
    </c:if>

    <c:if test="${not empty success}">
        <p class="message success">${success}</p>
    </c:if>

    <c:choose>
        <c:when test="${empty panier.items}">
            <p class="empty">Le panier est vide.</p>
        </c:when>

        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>Produit</th>
                    <th>Prix unitaire</th>
                    <th>Quantité choisie</th>
                    <th>Action</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="entry" items="${panier.items}">
                    <tr>
                        <td>${entry.key.designation}</td>
                        <td>${entry.key.prix}</td>
                        <td>${entry.value}</td>
                        <td>
                            <form action="${pageContext.request.contextPath}/panier" method="post">
                                <input type="hidden" name="action" value="remove">
                                <input type="hidden" name="id" value="${entry.key.idProduit}">
                                <button type="submit">Supprimer</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>

            <div class="resume">
                <p><strong>Nombre total d’articles :</strong> ${panier.nombreArticles}</p>
                <p><strong>Total :</strong> ${panier.total}</p>
            </div>

            <form action="${pageContext.request.contextPath}/panier" method="post">
                <input type="hidden" name="action" value="clear">
                <button class="clear-btn" type="submit">Vider le panier</button>
            </form>
        </c:otherwise>
    </c:choose>

    <div class="links">
        <a href="${pageContext.request.contextPath}/produits">Retour aux produits</a>
        <a href="${pageContext.request.contextPath}/index.jsp">Retour accueil</a>
    </div>
</div>

</body>
</html>