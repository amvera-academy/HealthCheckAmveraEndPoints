package ru.avishgreen.healthcheckamveraendpoints;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class HealthCheckAmveraEndPointsApplication {

    public static void main(String[] args) {
        log.info("run version from 2025-07-31-3");
        SpringApplication.run(HealthCheckAmveraEndPointsApplication.class, args);

    }
}