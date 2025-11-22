<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>M2i Bank Connexion</title>
</head>
<body>
<h1>Veuillez vous connecter</h1>
    <form action="login" method="post">
        <label for="username">Nom d’utilisateur :</label>
        <input type="text" id="username" name="username" required>
        <br><br>
        <label for="password">Mot de passe :</label>
        <input type="password" id="password" name="password" required autocomplete="off">
        <br><br>
        <button type="submit">Se connecter</button>
    </form>
    <br/>
    <p style="color: red;"><%= (application.getAttribute("message") != null ? application.getAttribute("message") : "") %></p>
    <br/><br/>
    <a href="${pageContext.request.contextPath}/register">Créer un Compte client</a> |
		<a href="${pageContext.request.contextPath}">Page d'acceuil</a>
</body>
</html>