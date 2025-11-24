package com.firstproject.demo;

import org.springframework.stereotype.Component;

@Component
public class Welcome {
	
	public String getWelcomeMessage() {
		return "Welcome to App";
	}
}
