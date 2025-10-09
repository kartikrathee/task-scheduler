package com.example.dp.scheduler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The SchedulerApplication class serves as the entry point for the Spring Boot application.
 * It includes the main method to launch the application.
 */
@SpringBootApplication
public class SchedulerApplication {

	/**
	 * The main method that starts the Spring Boot application.
	 *
	 * @param args Command-line arguments passed to the application.
	 */
	public static void main(String[] args) {
		SpringApplication.run(SchedulerApplication.class, args);
	}
}
