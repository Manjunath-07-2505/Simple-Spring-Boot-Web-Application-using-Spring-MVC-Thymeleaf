package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SixthValueannotaionApplication {

	public static void main(String[] args) {
		ApplicationContext ac = SpringApplication.run(SixthValueannotaionApplication.class, args);
		employee e = ac.getBean(employee.class);
		e.work();
		e.details();
	}

}
