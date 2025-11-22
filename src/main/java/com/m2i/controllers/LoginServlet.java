package com.m2i.controllers;

import java.io.IOException;
//import com.m2i.services.*;
import java.util.Collection;
import java.util.Map;

import com.m2i.entities.Client;
import com.m2i.utils.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "LoginServlet", urlPatterns = { "/login" })
public class LoginServlet extends HttpServlet {
	/**
	 *
	 */
	// private ClientService clientService;

	private static final long serialVersionUID = 1L;

	@Override
	public void init() throws ServletException {
		// TODO Auto-generated method stub
		super.init();
		// clientService = new ClientServiceImpl();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		getServletContext().setAttribute("message", "");
		// Recupération de la session existante ou null si inexistante
		HttpSession session = request.getSession(false);
		if (session != null) {
			if (session.getAttribute("username") != null) {
				response.sendRedirect(request.getContextPath());
			} else {
				response.sendRedirect(request.getContextPath() + "/login.jsp");
			}
		} else {
			response.sendRedirect(request.getContextPath() + "/login.jsp");
		}

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Récupération des paramètres du formulaire
		String username = request.getParameter("username");
		String password = request.getParameter("password");

		Map<Integer, Client> dbClients = (Map<Integer, Client>) getServletContext().getAttribute(Constants.DB_CLIENTS);
		Collection<Client> clientList = dbClients.values();
		Client clt = clientList.stream()
				.filter(c -> (c.getUsername().equalsIgnoreCase(username) && c.getPassword().equals(password)))
				.findFirst().orElse(null);

		// Création/récupération de la session
		if (clt != null) {
			HttpSession session = request.getSession(true);
			session.setAttribute("username", username);
			session.setAttribute("password", password);
			// Redirection vers la page profil
			response.sendRedirect(request.getContextPath() + "/profile");
		} else {
			// Redirection vers la page connexion
			getServletContext().setAttribute("message", "Nom d'utilisateur ou mot de passe incorrect");
			response.sendRedirect(request.getContextPath() + "/login.jsp");
		}

	}
}