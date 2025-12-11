package com.example.calculator.dto;

import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CalcRequestDto {
    private static final Logger logger = LoggerFactory.getLogger(CalcRequestDto.class);

    @NotNull
    private Integer intA;

    @NotNull
    private Integer intB;

    public CalcRequestDto() {}

    public CalcRequestDto(Integer intA, Integer intB) {
        this.intA = intA;
        this.intB = intB;
        logger.debug("CalcRequestDto created with intA={}, intB={}", intA, intB);
    }

    public Integer getIntA() {
        logger.trace("Getting intA: {}", intA);
        return intA;
    }

    public void setIntA(Integer intA) {
        logger.debug("Setting intA to: {}", intA);
        this.intA = intA;
    }

    public Integer getIntB() {
        logger.trace("Getting intB: {}", intB);
        return intB;
    }

    public void setIntB(Integer intB) {
        logger.debug("Setting intB to: {}", intB);
        this.intB = intB;
    }
}
