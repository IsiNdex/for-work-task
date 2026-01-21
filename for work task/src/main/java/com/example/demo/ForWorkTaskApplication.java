package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@EntityScan(basePackages = {"com.example.demo.entities"})
@SpringBootApplication
public class ForWorkTaskApplication {

	public static void main(String[] args) {
		SpringApplication.run(ForWorkTaskApplication.class, args);
	}

}
