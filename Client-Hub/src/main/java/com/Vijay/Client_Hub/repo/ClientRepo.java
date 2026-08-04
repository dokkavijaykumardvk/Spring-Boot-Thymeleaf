package com.Vijay.Client_Hub.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Vijay.Client_Hub.model.Client;

@Repository
public interface ClientRepo extends JpaRepository<Client, Integer> {
	

}
