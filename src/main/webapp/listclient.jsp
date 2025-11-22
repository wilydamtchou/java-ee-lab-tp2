<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des comptes clients</title>
</head>
<body>
    <h2>Liste des comptes Clients</h2>

    <c:if test="${empty clients}">
        <p>Aucun client enregistré.</p>
    </c:if>

    <c:if test="${not empty clients}">
        <table border="1">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nom</th>
                    <th>Prénom</th>
                    <th>Email</th>
                    <th>Téléphone</th>
                    <th>Nom utilisateur</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="client" items="${clients}">
                    <tr>
                        <td>${client.clientId}</td>
                        <td>${client.nom}</td>
                        <td>${client.prenom}</td>
                        <td>${client.email}</td>
                        <td>${client.telephone}</td>
                        <td>${client.username}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>

    <br/>
    <a href="${pageContext.request.contextPath}/register">Créer un nouveau client</a> |
	<a href="${pageContext.request.contextPath}">Page d'acceuil</a>
</body>
</html>