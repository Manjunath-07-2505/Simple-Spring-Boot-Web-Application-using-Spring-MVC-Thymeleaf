package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FourthprimaryannotaionApplication {

	public static void main(String[] args) {
		ApplicationContext at = SpringApplication.run(FourthprimaryannotaionApplication.class, args);
		student st = at.getBean(student.class);
		st.study();
		st.workingwithother();
	}

}
