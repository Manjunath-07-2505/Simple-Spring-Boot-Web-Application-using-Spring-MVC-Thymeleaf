package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	laptop ref;
	void study() {
		System.out.println("Studying....");
	}
	
	void uselaptop() {
		ref.work();
	}

	@Autowired
	public Student(laptop ref) {
		this.ref = ref;
	}
	
	
}
