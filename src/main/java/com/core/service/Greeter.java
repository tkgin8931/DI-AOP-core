package com.core.service;

import com.core.container.*;
import com.core.container.Autowired;

@Component
public class Greeter {
	@Autowired
	private HelloService helloService;
	
	public void greet() {
		helloService.sayHello();
		System.out.println("Greeted");
	}
}