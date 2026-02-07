package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SecondApplication {

	public static void main(String[] args) {
		  ApplicationContext tc= SpringApplication.run(SecondApplication.class, args);
		  Student st = tc.getBean(Student.class);
		  st.study();
		  st.uselaptop();
	}

}
