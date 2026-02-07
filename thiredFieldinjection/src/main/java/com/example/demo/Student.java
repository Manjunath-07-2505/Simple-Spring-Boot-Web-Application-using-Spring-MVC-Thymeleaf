package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	@Autowired
	laptop ref;
	void study() {
		System.out.println("i'm studying write know...");
		}
	
	void uselaptop() {
		ref.work();
	}
	}
