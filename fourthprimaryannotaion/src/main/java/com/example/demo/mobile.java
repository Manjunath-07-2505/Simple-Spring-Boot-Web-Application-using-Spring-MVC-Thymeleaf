package com.example.demo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class mobile implements ElectronicDivices{
	public void useDevice() {
		System.out.println("mobiles are getting used...");
	}
}
