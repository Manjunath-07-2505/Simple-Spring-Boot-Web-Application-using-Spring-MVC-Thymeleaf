package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Department {
	int depId;
	String depName;
	
	void depWork() {
		System.out.println("Department employee details...");
	}
	
	void ddetails() {
		System.out.println("Department ID: " + depId);
		System.out.println("Department Name: " + depName);
	}
	
	@Autowired
	public Department(@Value ("${Department.depId}")int depId, 
					@Value ("${Department.depName}")String depName) {
		this.depId = depId;
		this.depName = depName;
	}
}
