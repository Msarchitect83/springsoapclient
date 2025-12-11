package com.example.calculator.jaxb;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@XmlRootElement(name = "DivideResponse", namespace = "http://tempuri.org/")
@XmlAccessorType(XmlAccessType.FIELD)
public class DivideResponse {
    private static final Logger logger = LoggerFactory.getLogger(DivideResponse.class);

    @XmlElement(name = "DivideResult", namespace = "http://tempuri.org/")
    private int divideResult;

    public DivideResponse() {
        logger.trace("DivideResponse object created with default constructor");
    }

    public int getDivideResult() {
        logger.trace("Getting divideResult: {}", divideResult);
        return divideResult;
    }

    public void setDivideResult(int divideResult) {
        logger.trace("Setting divideResult to: {}", divideResult);
        this.divideResult = divideResult;
    }
}
