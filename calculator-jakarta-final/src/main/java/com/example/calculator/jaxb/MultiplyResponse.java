package com.example.calculator.jaxb;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@XmlRootElement(name = "MultiplyResponse", namespace = "http://tempuri.org/")
@XmlAccessorType(XmlAccessType.FIELD)
public class MultiplyResponse {
    private static final Logger logger = LoggerFactory.getLogger(MultiplyResponse.class);

    @XmlElement(name = "MultiplyResult", namespace = "http://tempuri.org/")
    private int multiplyResult;

    public MultiplyResponse() {
        logger.trace("MultiplyResponse object created with default constructor");
    }

    public int getMultiplyResult() {
        logger.trace("Getting multiplyResult: {}", multiplyResult);
        return multiplyResult;
    }

    public void setMultiplyResult(int multiplyResult) {
        logger.trace("Setting multiplyResult to: {}", multiplyResult);
        this.multiplyResult = multiplyResult;
    }
}
