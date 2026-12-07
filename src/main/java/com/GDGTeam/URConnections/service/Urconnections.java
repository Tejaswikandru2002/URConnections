package com.GDGTeam.URConnections.service;

import java.util.List;

import com.GDGTeam.URConnections.entity.URConnections;

public interface Urconnections {
	public abstract URConnections createurconnections(URConnections urconnections);
	
	public abstract List<URConnections>  getAllServices();
	 
	public abstract URConnections getServicesById(Long requestId);
	
	public abstract URConnections getServices(String description);
	
	public abstract URConnections updateServices(URConnections urconnections, Long requestId); 
	
	public abstract void deleteServices(Long requestId);

}
