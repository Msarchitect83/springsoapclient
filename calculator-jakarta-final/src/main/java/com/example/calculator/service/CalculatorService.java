package com.example.calculator.service;

import com.example.calculator.persistence.CalculationEntity;
import com.example.calculator.persistence.CalculationRepository;
import com.example.calculator.soap.CalculatorJakartaClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CalculatorService {
    private static final Logger logger = LoggerFactory.getLogger(CalculatorService.class);

    private final CalculatorJakartaClient client;
    private final CalculationRepository repository;

    public CalculatorService(CalculatorJakartaClient client, CalculationRepository repository) {
        this.client = client;
        this.repository = repository;
        logger.info("CalculatorService initialized");
    }

    @Transactional
    public CalculationEntity performOperation(String operation, int a, int b) {
        logger.info("Performing operation: {} with operands a={}, b={}", operation, a, b);

        if ("Divide".equalsIgnoreCase(operation) && b == 0) {
            logger.error("Division by zero attempted with operand a={}", a);
            throw new IllegalArgumentException("Division by zero");
        }

        int result;
        try {
            switch (operation) {
                case "Add":
                    logger.debug("Calling SOAP client for Add operation");
                    result = client.add(a, b);
                    break;
                case "Multiply":
                    logger.debug("Calling SOAP client for Multiply operation");
                    result = client.multiply(a, b);
                    break;
                case "Divide":
                    logger.debug("Calling SOAP client for Divide operation");
                    result = client.divide(a, b);
                    break;
                default:
                    logger.error("Unsupported operation: {}", operation);
                    throw new IllegalArgumentException("Unsupported operation " + operation);
            }
        } catch (Exception e) {
            logger.error("Error performing operation {} with operands a={}, b={}", operation, a, b, e);
            throw e;
        }

        CalculationEntity entity = new CalculationEntity(operation, a, b, result);
        CalculationEntity saved = repository.save(entity);
        logger.info("Operation {} saved to database with id={} and result={}", operation, saved.getId(), result);
        return saved;
    }
}
