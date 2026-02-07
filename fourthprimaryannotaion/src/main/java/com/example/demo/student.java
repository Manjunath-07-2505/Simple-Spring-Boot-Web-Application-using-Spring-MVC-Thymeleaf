package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class student {
	
	ElectronicDivices ref;
	void study() {
		System.out.println("i am studying buddyy..");
	}
	
	void workingwithother() {
		ref.useDevice();
	}

	public student(ElectronicDivices ref) {
		super();
		this.ref = ref;
	}
}
