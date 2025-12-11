package com.example.calculator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CalculatorSoapJakartaApplication {
    private static final Logger logger = LoggerFactory.getLogger(CalculatorSoapJakartaApplication.class);

    public static void main(String[] args) {
        logger.info("Starting Calculator SOAP Jakarta Application");
        SpringApplication.run(CalculatorSoapJakartaApplication.class, args);
        logger.info("Calculator SOAP Jakarta Application started successfully");
    }
}
