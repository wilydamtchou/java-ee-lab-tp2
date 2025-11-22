package com.m2i.beans;

import java.util.Map;

import com.m2i.entities.Client;
import com.m2i.utils.Constants;

import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.servlet.ServletContext;

/**
 * Session Bean implementation class ClientServiceBean
 */
@Stateless
@LocalBean
public class ClientServiceBean {
	private ServletContext servletContext;

	public void setServletContext(ServletContext context) {
		servletContext = context;
	}

    /**
     * Default constructor.
     */
    public ClientServiceBean() {
        // TODO Auto-generated constructor stub
    }

    public Client creerClient(Client client)  {
    	Map<Integer, Client> dbClients = (Map<Integer, Client>)servletContext.getAttribute(Constants.DB_CLIENTS);
    	// TODO Auto-generated method stub
    	System.out.println("Enregistrement du client "+client+ " en base de données");
    	dbClients.put(client.getClientId(), client);

    	return client;
    }
}
