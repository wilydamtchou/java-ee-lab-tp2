<%@ page import="java.util.*,com.m2i.utils.Format" language="java"
	contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>M2i Bank</title>
</head>
<body>

<%-- expression --%>
<h1>Bienvenu sur M2i Bank | User = <%= session.getAttribute("username") %></h1>

<hr />

	<%-- scriplet --%>
	<p><%
	out.println("Page générée le : " + new Date());
	//recupérer un paramètre d'application déclarer dans web.xml
	Integer compteur = Integer.parseInt(application.getInitParameter("visites"));
	out.println(" | compteur: " + compteur);
	compteur = (compteur == null) ? 1 : compteur + 1;
	application.setAttribute("visites", compteur);
	%></p>
	
	<p>
		Visites totales :
		<%=compteur%>
	</p>
		
	<%-- scriplet --%>
	<%
	List<String> liste = Format.getData();
	// Rendre disponible à JSTL
	request.setAttribute("liste", liste);
	//recupérer un paramètre déclarer dans l'url
	String utilisateur = request.getParameter("user");
	utilisateur = Format.toUpper(utilisateur);

	// Calcul d’une valeur
	int annee = java.time.Year.now().getValue();
	out.println("Année actuelle : " + annee);
	%>


	<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
	<%@ taglib prefix="f" uri="http://utils.m2i.com/tags/format"%>

<p>Liste d'élements depuis un object jstl</p>
	<c:forEach var="item" items="${liste}">
		<li>${item}</li>
	</c:forEach>

<p>Liste d'élements depuis une tag jstl</p>
	<ul>
		<c:forEach var="item" items="${f:getData()}">
			<li>${item}</li>
		</c:forEach>
	</ul>


	<jsp:useBean id="user" class="com.m2i.entities.Client" scope="request" />
	<jsp:setProperty name="user" property="username" value="test" />
	<p>User Name depuis jsp getProperty : <jsp:getProperty name="user" property="username" /></p>
	
	<p>User Name depuis le bean : ${user.username}</p>
	
	<c:if test="${user.username == 'test'}"><p>ok du if</p></c:if>

	<c:choose>
		<c:when test="${user.username == 'test'}"><p>ok du choose</p></c:when>
		<c:when test="${user.username == '10'}"><p>non du choose</p></c:when>
		<c:otherwise><p>merci du choose otherwise</p></c:otherwise>
	</c:choose>
	
	<hr />
	
	<%-- intégrer une autre jsp --%>
	<jsp:include page="menu.jsp" flush="true" />
	
</body>
</html>