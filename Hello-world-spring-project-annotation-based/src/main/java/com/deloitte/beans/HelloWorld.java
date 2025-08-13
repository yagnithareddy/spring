package com.deloitte.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

//@Component(value = "world")
//@Component("world")
@Component //it will take the class name as helloWorld
public class HelloWorld {
	
    @Value("welcome to spring!!")
	private String message;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}