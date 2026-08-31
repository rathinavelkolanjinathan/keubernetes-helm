package com.javaexpress;

import com.javaexpress.dto.Customer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
@RestController
@RequestMapping("/api")
public class HelmDemoApplication {
	@GetMapping
	public List<Customer> getCustomers() {
		List<Customer> customers = new ArrayList<>();
		customers.add(new Customer("John Doe", "john.doe@example .com"));
		return customers;
	}

	public static void main(String[] args) {
		SpringApplication.run(HelmDemoApplication.class, args);
	}

}

