package com.m2i.services;

import java.util.Map;

import com.m2i.entities.Client;

import jakarta.servlet.ServletContext;

public interface ClientService {
	public Client createClient(Client client);
	public void setDbClient(Map<Integer, Client> clients);
	public void setContext(ServletContext context);
}
