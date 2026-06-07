package com.zahaib.ems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication //It is a convenience annotation that combines Configuration, AutoConfiguration, and ComponentScan and marks the main Spring Boot application class.
public class EmployeeManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeManagementSystemApplication.class, args);// this is start spring cotainer
		// create beans, start embedded tomcat server , load configuration , run Application
	}

}
