package com.example.calculator.persistence;

import jakarta.persistence.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Instant;

@Entity
@Table(name = "calculations")
public class CalculationEntity {
    private static final Logger logger = LoggerFactory.getLogger(CalculationEntity.class);

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String operation;
    private int operandA;
    private int operandB;
    private int result;
    private Instant createdAt;

    public CalculationEntity() {}

    public CalculationEntity(String operation, int operandA, int operandB, int result) {
        this.operation = operation;
        this.operandA = operandA;
        this.operandB = operandB;
        this.result = result;
        this.createdAt = Instant.now();
        logger.debug("CalculationEntity created: operation={}, operandA={}, operandB={}, result={}",
                    operation, operandA, operandB, result);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getOperation() { return operation; }
    public void setOperation(String operation) {
        logger.debug("Setting operation to: {}", operation);
        this.operation = operation;
    }
    public int getOperandA() { return operandA; }
    public void setOperandA(int operandA) {
        logger.debug("Setting operandA to: {}", operandA);
        this.operandA = operandA;
    }
    public int getOperandB() { return operandB; }
    public void setOperandB(int operandB) {
        logger.debug("Setting operandB to: {}", operandB);
        this.operandB = operandB;
    }
    public int getResult() { return result; }
    public void setResult(int result) {
        logger.debug("Setting result to: {}", result);
        this.result = result;
    }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) {
        logger.debug("Setting createdAt to: {}", createdAt);
        this.createdAt = createdAt;
    }
}
