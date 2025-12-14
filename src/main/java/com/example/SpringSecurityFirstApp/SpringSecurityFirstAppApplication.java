package com.example.SpringSecurityFirstApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class SpringSecurityFirstAppApplication {

	public static void main(String[] args) {

		SpringApplication.run(SpringSecurityFirstAppApplication.class, args);
	}

}
