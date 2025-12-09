package ru.avishgreen.healthcheckamveraendpoints;

import org.springframework.boot.SpringApplication;

public class TestHealthCheckAmveraEndPointsApplication {

    public static void main(String[] args) {
        SpringApplication.from(HealthCheckAmveraEndPointsApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
