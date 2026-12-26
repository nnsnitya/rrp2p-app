package com.sap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
//import org.springframework.boot.persistence.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.model")
public class SapSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(SapSystemApplication.class, args);
	}

}
