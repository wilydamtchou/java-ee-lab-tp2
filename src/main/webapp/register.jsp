<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Creation de compte client</title>
</head>
<body>
	<h1>Creation de compte client</h1>
	<form method="post" action="register">
	
		<label for="nom">Nom :</label> 
		<input type="text" id="nom" name="nom" value="" required /> 
		<br /> <br /> 
		<label for="prenom">Prénom :</label> 
		<input type="text" id="prenom" name="prenom" value="" required />
		<br /> <br /> 
		<label for="email">Email :</label> 
		<input type="email" id="email" name="email" value="" required /> 
		<br /> <br /> 
		<label for="telephone">Telephone :</label> 
		<input type="tel" id="telephone" name="telephone" value="" required /> 
		<hr />
		<label for="username">Nom d’utilisateur :</label> 
		<input type="text" id="username" name="username" required> 
		<br /> <br /> 
		<label for="password">Mot de passe :</label> 
		<input type="password" id="password" name="password" required autocomplete="off">
		<br /> <br /> 
		<button>Soumettre</button>
	</form>
	<br />
	<a href="login">Login</a> |
	<a href="${pageContext.request.contextPath}">Page d'acceuil</a>

</body>
</html>