<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Catégories</title>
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

        form {
            margin-bottom: 25px;
        }

        label {
            font-weight: bold;
            color: #333;
        }

        input, textarea {
            width: 100%;
            max-width: 400px;
            padding: 10px;
            margin: 6px 0 12px 0;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 14px;
        }

        button {
            background-color: #007bff;
            color: white;
            border: none;
            padding: 10px 16px;
            border-radius: 6px;
            cursor: pointer;
            font-size: 15px;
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
            text-decoration: none;
            color: white;
            background-color: #28a745;
            padding: 10px 14px;
            border-radius: 6px;
        }

        .links a:hover {
            background-color: #1e7e34;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Liste des catégories</h2>

    <c:if test="${not empty error}">
        <p class="message error">${error}</p>
    </c:if>

    <c:if test="${not empty success}">
        <p class="message success">${success}</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/categories" method="post">
        <div>
            <label>Label :</label><br>
            <input type="text" name="label" required>
        </div>

        <div>
            <label>Description :</label><br>
            <textarea name="description" rows="3"></textarea>
        </div>

        <button type="submit">Ajouter catégorie</button>
    </form>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Label</th>
            <th>Description</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="cat" items="${categories}">
            <tr>
                <td>${cat.idCategorie}</td>
                <td>${cat.label}</td>
                <td>${cat.description}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <div class="links">
        <a href="${pageContext.request.contextPath}/index.jsp">Retour accueil</a>
        <a href="${pageContext.request.contextPath}/produits">Aller aux produits</a>
    </div>
</div>

</body>
</html>