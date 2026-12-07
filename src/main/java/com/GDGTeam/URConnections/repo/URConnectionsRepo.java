package com.GDGTeam.URConnections.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.GDGTeam.URConnections.entity.URConnections;

@Repository
public interface URConnectionsRepo extends JpaRepository<URConnections, Long> {
	

}
