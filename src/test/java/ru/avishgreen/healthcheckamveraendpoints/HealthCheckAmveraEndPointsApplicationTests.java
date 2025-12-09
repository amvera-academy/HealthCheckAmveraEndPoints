package ru.avishgreen.healthcheckamveraendpoints;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;

@Import(TestcontainersConfiguration.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT) // <-- Добавлено
@TestPropertySource(properties = {
        "healthCheckAPIKey=test-api-key-for-tests",
})

class HealthCheckAmveraEndPointsApplicationTests {

    @Test
    void contextLoads() {
    }

}
