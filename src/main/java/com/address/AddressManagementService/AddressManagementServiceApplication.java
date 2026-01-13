package com.address.AddressManagementService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
		exclude = {
				org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class
		}
)
public class AddressManagementServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AddressManagementServiceApplication.class, args);
	}
}
