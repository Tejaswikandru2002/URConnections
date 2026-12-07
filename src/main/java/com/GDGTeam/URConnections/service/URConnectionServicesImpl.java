package com.GDGTeam.URConnections.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.GDGTeam.URConnections.entity.URConnections;
import com.GDGTeam.URConnections.repo.URConnectionsRepo;

@Service
public class URConnectionServicesImpl implements Urconnections{
	
	@Autowired
	URConnectionsRepo urconnectionsRepo;
	

	@Override
	public URConnections createurconnections(URConnections urconnections) {
		// TODO Auto-generated method stub
		return urconnectionsRepo.save(urconnections);
	}

	@Override
	public List<URConnections> getAllServices() {
		// TODO Auto-generated method stub
		return urconnectionsRepo.findAll();
	}

	@Override
	public URConnections getServicesById(Long requestId) {
		// TODO Auto-generated method stub
		return urconnectionsRepo.findById(requestId).get();
	}

	@Override
	public URConnections getServices(String description) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public URConnections updateServices(URConnections urconnections, Long requestId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteServices(Long requestId) {
		// TODO Auto-generated method stub
		urconnectionsRepo.deleteById(requestId);
		
	}
	

	
}
