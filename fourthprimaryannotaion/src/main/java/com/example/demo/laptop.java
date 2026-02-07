package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class laptop implements ElectronicDivices{
	public void useDevice() {
		System.out.println("laptops are getting used....");
	}
}
