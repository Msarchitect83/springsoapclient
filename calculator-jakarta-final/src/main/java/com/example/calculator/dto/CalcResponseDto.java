package com.example.calculator.dto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CalcResponseDto {
    private static final Logger logger = LoggerFactory.getLogger(CalcResponseDto.class);

    private Long id;
    private String operation;
    private int intA;
    private int intB;
    private int result;

    public CalcResponseDto() {}

    public CalcResponseDto(Long id, String operation, int intA, int intB, int result) {
        this.id = id;
        this.operation = operation;
        this.intA = intA;
        this.intB = intB;
        this.result = result;
        logger.debug("CalcResponseDto created with operation={}, intA={}, intB={}, result={}", operation, intA, intB, result);
    }

    public Long getId() {
        logger.trace("Getting id: {}", id);
        return id;
    }

    public void setId(Long id) {
        logger.debug("Setting id to: {}", id);
        this.id = id;
    }

    public String getOperation() {
        logger.trace("Getting operation: {}", operation);
        return operation;
    }

    public void setOperation(String operation) {
        logger.debug("Setting operation to: {}", operation);
        this.operation = operation;
    }

    public int getIntA() {
        logger.trace("Getting intA: {}", intA);
        return intA;
    }

    public void setIntA(int intA) {
        logger.debug("Setting intA to: {}", intA);
        this.intA = intA;
    }

    public int getIntB() {
        logger.trace("Getting intB: {}", intB);
        return intB;
    }

    public void setIntB(int intB) {
        logger.debug("Setting intB to: {}", intB);
        this.intB = intB;
    }

    public int getResult() {
        logger.trace("Getting result: {}", result);
        return result;
    }

    public void setResult(int result) {
        logger.debug("Setting result to: {}", result);
        this.result = result;
    }
}
