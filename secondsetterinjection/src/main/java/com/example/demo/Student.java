package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	laptop ref;
	void study() {
		System.out.println("i'm studying.....");
	}
	
	void uselaptop() {
		ref.work();
	}

	public laptop getRef() {
		return ref;
	}
	
	@Autowired
	public void setRef(laptop ref) {
		this.ref = ref;
	}
	
	
}
