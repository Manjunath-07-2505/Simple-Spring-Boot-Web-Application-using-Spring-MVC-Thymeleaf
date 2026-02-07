package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ThiredFieldinjectionApplication {

	public static void main(String[] args) {
		ApplicationContext at = SpringApplication.run(ThiredFieldinjectionApplication.class, args);
		Student st = at.getBean(Student.class);
		st.study();
		st.uselaptop();
	}

}
