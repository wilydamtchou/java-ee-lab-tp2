package com.m2i.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Map;

import com.m2i.entities.Client;
import com.m2i.utils.Constants;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "ProfileServlet", urlPatterns = { "/profile" })
public class ProfileServlet extends HttpServlet {
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");

		// Récupération de la session existante (sans en créer une nouvelle)
		HttpSession session = request.getSession(false);
		PrintWriter out = response.getWriter();

		if (session != null) {
			if (session.getAttribute("username") != null) {
				String username = (String) session.getAttribute("username");
				String password = (String) session.getAttribute("password");

				Map<Integer, Client> dbClients = (Map<Integer, Client>) getServletContext().getAttribute(Constants.DB_CLIENTS);
				Collection<Client> clientList = dbClients.values();
				Client clt = clientList.stream()
						.filter(c -> (c.getUsername().equalsIgnoreCase(username) && c.getPassword().equals(password)))
						.findFirst().orElse(null);
				if (clt != null) {
					out.println("<h1>Mon Profil client</h1><hr/>");
					out.println("<p>Nom : " + clt.getNom() + "</p>");
					out.println("<p>Prénom : " + clt.getPrenom() + "</p>");
					out.println("<p>Email : " + clt.getEmail() + "</p>");
					out.println("<p>Téléphone : " + clt.getTelephone() + "</p>");
					out.println("<p>Nom d'utilisateur : " + clt.getUsername() + "</p>");
					out.println("<p>Mot de passe : " + clt.getPassword() + "</p>");
					//out.println("<p>Solde : " + clt.getSolde() + " Euro</p><hr/>");
					out.println("<a href=\"\\M2iBank\">Page d'acceuil</a>");
				} else {
					// Si pas de session, renvoyer au login
					response.sendRedirect(request.getContextPath() + "/register");
				}
			} else {
				// Si pas de session, renvoyer au login
				response.sendRedirect(request.getContextPath() + "/register");
			}
		} else {
			// Si pas de session, renvoyer au login
			response.sendRedirect(request.getContextPath() + "/register");
		}
	}
}
