package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBoot01Application {

	public static void main(String[] args) {
		ApplicationContext as =  SpringApplication.run(SpringBoot01Application.class, args);
		Greeting g = as.getBean(Greeting.class);
		g.greet();
	
	}

}
