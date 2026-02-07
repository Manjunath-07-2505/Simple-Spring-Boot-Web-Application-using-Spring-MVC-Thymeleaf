package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/student")
public class Student {
	@GetMapping("/detailss/{name}")
	 String details(@PathVariable String name, Model m) {
		m.addAttribute("manja",name);
		return "index";
	}
}
