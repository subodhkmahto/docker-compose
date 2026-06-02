package com.subodh.dockerComoser;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWold {
	
	@GetMapping
	public String  hello() {
		return "hello wold";
	}

}
