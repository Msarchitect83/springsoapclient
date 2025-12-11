package com.example.calculator.jaxb;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@XmlRootElement(name = "AddResponse", namespace = "http://tempuri.org/")
@XmlAccessorType(XmlAccessType.FIELD)
public class AddResponse {
    private static final Logger logger = LoggerFactory.getLogger(AddResponse.class);

    @XmlElement(name = "AddResult", namespace = "http://tempuri.org/")
    private int addResult;

    public AddResponse() {
        logger.trace("AddResponse object created with default constructor");
    }

    public int getAddResult() {
        logger.trace("Getting addResult: {}", addResult);
        return addResult;
    }

    public void setAddResult(int addResult) {
        logger.trace("Setting addResult to: {}", addResult);
        this.addResult = addResult;
    }
}
