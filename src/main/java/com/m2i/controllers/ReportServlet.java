package com.m2i.controllers;

import java.io.IOException;
import java.util.Map;

import com.m2i.entities.Client;
import com.m2i.utils.Constants;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ReportServlet
 */
@WebServlet(name = "/ReportServlet", urlPatterns = {"/report"})
public class ReportServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public ReportServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Préparer les KPI financiers
    	@SuppressWarnings("unchecked")
		Map<Integer, Client> clients = (Map<Integer, Client>)this.getServletContext().getAttribute(Constants.DB_CLIENTS);

        // Stocker les KPI dans le scope de la requête
        request.setAttribute("clients", clients.values());

        // Transférer la requête vers la JSP XML pour affichage
        RequestDispatcher dispatcher = request.getRequestDispatcher("/report.jspx");
        dispatcher.forward(request, response);
    }

}
