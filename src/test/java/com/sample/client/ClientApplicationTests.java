package com.sample.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

//@SpringBootConfiguration,@EnableAutoConfiguration,@ComponentScan
@SpringBootApplication

//1. Tell Spring where to find @RestController and @Service
@ComponentScan(basePackages = { "com.sample.client", "com.demo.springjdbc" })

//2. Tell Spring where to find @Entity classes
@EntityScan("com.demo.springjdbc.entity")

//3. Tell Spring where to find Repository interfaces
@EnableJpaRepositories("com.demo.springjdbc.repository")

public class ClientApplicationTests {
	public static void main(String[] args) {
		// This single line launches the entire Spring Boot framework
		SpringApplication.run(ClientApplicationTests.class, args);

		System.out.println("---------------------------------------");
		System.out.println("  Student API is Live on Port 8090!    ");
		System.out.println("---------------------------------------");
	}
}
