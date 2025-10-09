package com.example.dp.scheduler;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for SchedulerApplication.
 * Contains unit tests to ensure the application context loads correctly.
 */
@SpringBootTest
public class SchedulerApplicationTests {

	/**
	 * Tests that the Spring Boot application context loads successfully.
	 * <p>
	 * This test verifies that the application context is not null, indicating that the Spring Boot
	 * application is correctly configured and can start without errors.
	 * </p>
	 *
	 * @param context the {@link ApplicationContext} injected by Spring Boot for testing.
	 */
	@Test
	@DisplayName("Test application context loads")
	void testApplicationContextLoads(ApplicationContext context) {
		// Assert
		assertNotNull(context, "Application context should not be null");
	}

}
