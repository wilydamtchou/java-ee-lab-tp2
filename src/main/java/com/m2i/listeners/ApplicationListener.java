package com.m2i.listeners;

import java.util.HashMap;

import com.m2i.entities.Client;
import com.m2i.utils.Constants;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/**
 * Application Lifecycle Listener implementation class ApplicationListener
 *
 */
@WebListener
public class ApplicationListener implements ServletContextListener {
    /**
     * Default constructor.
     */
    public ApplicationListener() {
        // TODO Auto-generated constructor stub
    }

	/**
     * @see ServletContextListener#contextInitialized(ServletContextEvent)
     */
    @Override
	public void contextInitialized(ServletContextEvent sce)  {
         // TODO Auto-generated method stub
    	sce.getServletContext().setAttribute(Constants.DB_CLIENTS, new HashMap<>());
    	System.out.println("Base de données clients créee");
    }

	/**
     * @see ServletContextListener#contextDestroyed(ServletContextEvent)
     */
    @Override
	public void contextDestroyed(ServletContextEvent sce)  {
         // TODO Auto-generated method stub
    }

}

