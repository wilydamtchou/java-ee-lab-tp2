package com.m2i.services;

import java.util.Map;

import com.m2i.entities.Client;
import com.m2i.utils.Constants;

import jakarta.servlet.ServletContext;

public class ClientServiceImpl implements ClientService {

	private Map<Integer, Client> clients;
	private ServletContext context;

	@Override
	public Client createClient(Client client) {
		// TODO Auto-generated method stub
		System.out.println("Enregistrement du client "+client+ " en base de données");
		clients.put(client.getClientId(), client);
		context.setAttribute(Constants.DB_CLIENTS, clients);
		return client;
	}

	@Override
	public void setDbClient(Map<Integer, Client> clients) {
		this.clients = clients;
	}

	@Override
	public void setContext(ServletContext context) {
		this.context = context;
	}

}
