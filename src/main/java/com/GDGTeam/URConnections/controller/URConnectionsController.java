package com.GDGTeam.URConnections.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GDGTeam.URConnections.entity.URConnections;
import com.GDGTeam.URConnections.service.Urconnections;


@RestController
@RequestMapping
public class URConnectionsController {
	@Autowired
    Urconnections urconnectionss;
	
	@GetMapping("/gett/{requestId}")
	URConnections getServices(@PathVariable Long requestId){
		return urconnectionss.getServicesById(requestId);
	}
	@GetMapping("/get")
	List<URConnections> getAllServices(){
		return urconnectionss.getAllServices();
	}
	
	@DeleteMapping("/del/{requestId}")
	String deleteService(@PathVariable Long requestId) {
		urconnectionss.deleteServices(requestId);
		return "Expense with ID" + requestId + "Deleted Successfuly";
	}

	    @GetMapping("/hello")
	    String hello123() {
	        return "Springboot is more simpler than java";
	    }

	    @PostMapping("/create")
	    public URConnections createServices(@RequestBody URConnections connections) {
	        return urconnectionss.createurconnections(connections);
	    }

	    
	}
