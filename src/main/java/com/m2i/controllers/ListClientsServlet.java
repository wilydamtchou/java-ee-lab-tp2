package com.m2i.controllers;

import java.io.IOException;
import java.util.Collection;
import java.util.Map;

import com.m2i.entities.Client;
import com.m2i.utils.Constants;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "/ListClientsServlet", urlPatterns = {"/listclient"})
public class ListClientsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
	@SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Map<Integer, Client> dbClients =
            (Map<Integer, Client>) getServletContext().getAttribute(Constants.DB_CLIENTS);

        Collection<Client> clientList = dbClients.values();

        request.setAttribute("clients", clientList);
        request.getRequestDispatcher("/listclient.jsp").forward(request, response);
    }
}
