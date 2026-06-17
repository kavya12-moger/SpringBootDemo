package com.telusko.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootDemoApplication {

	public static void main(String[] args) {

		ApplicationContext con=SpringApplication.run(SpringBootDemoApplication.class, args);
		System.out.println("hello world!!");
		//Demo obj=new Demo();
		Alien obj=con.getBean(Alien.class);
		obj.coding();

	}

}
