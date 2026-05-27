package com.demo.DemoSpringBoot1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {


	@GetMapping("/home")
	public String show() {
		return "Welcome to session";
	}
	

	
}
