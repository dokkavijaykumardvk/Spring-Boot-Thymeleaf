package com.Vijay.Client_Hub.service;

import java.util.List;

import com.Vijay.Client_Hub.model.Client;

public interface ClientService {
	
	public abstract List<Client> getAllClient();
	
	public abstract Client saveClient(Client client);
	
	public abstract Client getCLientById(Integer id);
	
	public abstract Client updateClient(Client client, Integer id);
	
	public abstract void deleteClient(Integer id);

}
