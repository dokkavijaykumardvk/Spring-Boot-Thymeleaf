package com.Vijay.Client_Hub.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Vijay.Client_Hub.model.Client;
import com.Vijay.Client_Hub.repo.ClientRepo;
import com.Vijay.Client_Hub.service.ClientService;

//      http://localhost:2002/

@Service
public class ClientServiceImpl implements ClientService {
	
	@Autowired
	ClientRepo clientRepo;

	@Override
	public List<Client> getAllClient() {
		// TODO Auto-generated method stub
		return clientRepo.findAll();
	}

	@Override
	public Client saveClient(Client client) {
		// TODO Auto-generated method stub
		return clientRepo.save(client);
	}

	@Override
	public Client getCLientById(Integer id) {
		// TODO Auto-generated method stub
		return clientRepo.findById(id).orElseThrow();
	}

	@Override
	public Client updateClient(Client client, Integer id) {
		// TODO Auto-generated method stub
		Client db = clientRepo.findById(id).orElseThrow(
				() -> new RuntimeException("Client Not Found"));
		db.setClientname(client.getClientname());
		db.setClientemail(client.getClientemail());
		db.setClientCity(client.getClientCity());
		db.setClientPhone(client.getClientPhone());
		
		clientRepo.save(db);
		
		return db;
	}

	@Override
	public void deleteClient(Integer id) {
		// TODO Auto-generated method stub
		clientRepo.deleteById(id);
		
	}

}
