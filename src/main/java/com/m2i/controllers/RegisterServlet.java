package com.m2i.controllers;

import java.io.IOException;
import java.util.Map;

import com.m2i.beans.ClientServiceBean;
import com.m2i.entities.Client;
import com.m2i.services.ClientService;
import com.m2i.services.ClientServiceImpl;
import com.m2i.utils.Constants;

import jakarta.ejb.EJB;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet(name = "RegisterServlet", urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private ClientService clientService;
	@EJB
	private ClientServiceBean clientServiceBean;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlet() {
        super();
        // TODO Auto-generated constructor stub
        clientService = new ClientServiceImpl();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		RequestDispatcher dispatcher = request.getRequestDispatcher("/register.jsp");
        dispatcher.forward(request, response);
	}


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String nom = request.getParameter("nom");
		String prenom = request.getParameter("prenom");
		String telephone = request.getParameter("telephone");
		String email = request.getParameter("email");
		String username = request.getParameter("username");
		String password = request.getParameter("password");

		Client client = new Client();
		client.setNom(nom);
		client.setPrenom(prenom);
		client.setTelephone(telephone);
		client.setEmail(email);
		client.setUsername(username);
		client.setPassword(password);


		@SuppressWarnings("unchecked")
		Map<Integer, Client> dbClients = (Map<Integer, Client>)request.getServletContext().getAttribute(Constants.DB_CLIENTS);
		clientService.setDbClient(dbClients);
		clientService.setContext(request.getServletContext());
		clientService.createClient(client);


		response.sendRedirect(request.getContextPath()+ "/listclient");
	}

	@SuppressWarnings({ "unchecked", "unused" })
	private Client createClientByService(ServletContext context, Client client) {

		Map<Integer, Client> dbClients = (Map<Integer, Client>)context.getAttribute(Constants.DB_CLIENTS);
		clientService.setDbClient(dbClients);

		return clientService.createClient(client);

	}

	private Client createClientByEJB(ServletContext context, Client client) {
		clientServiceBean.setServletContext(context);

		return clientServiceBean.creerClient(client);

	}

}
