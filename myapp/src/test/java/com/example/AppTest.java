package com.example;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

/**
 * Basic application context test.
 */
@SpringBootTest
@TestPropertySource(properties = {
    "spring.main.banner-mode=off",
    "logging.level.root=ERROR"
})
public class AppTest {

    /**
     * Test that the Spring Boot application context loads successfully.
     */
    @Test
    public void contextLoads() {
        // If this test passes, the application context loaded successfully
        assertDoesNotThrow(() -> {
            // Test passes if no exception is thrown during context loading
        });
    }
}
