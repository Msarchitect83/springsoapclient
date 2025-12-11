package com.example.calculator.jaxb;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@XmlRootElement(name = "Add", namespace = "http://tempuri.org/")
@XmlAccessorType(XmlAccessType.FIELD)
public class Add {
    private static final Logger logger = LoggerFactory.getLogger(Add.class);

    @XmlElement(name = "intA", namespace = "http://tempuri.org/")
    private int intA;

    @XmlElement(name = "intB", namespace = "http://tempuri.org/")
    private int intB;

    public Add() {
        logger.trace("Add object created with default constructor");
    }

    public Add(int intA, int intB) {
        this.intA = intA;
        this.intB = intB;
        logger.trace("Add object created: intA={}, intB={}", intA, intB);
    }

    public int getIntA() {
        logger.trace("Getting intA: {}", intA);
        return intA;
    }

    public void setIntA(int intA) {
        logger.trace("Setting intA to: {}", intA);
        this.intA = intA;
    }

    public int getIntB() {
        logger.trace("Getting intB: {}", intB);
        return intB;
    }

    public void setIntB(int intB) {
        logger.trace("Setting intB to: {}", intB);
        this.intB = intB;
    }
}
