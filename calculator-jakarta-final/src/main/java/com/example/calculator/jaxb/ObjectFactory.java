package com.example.calculator.jaxb;

import jakarta.xml.bind.annotation.XmlRegistry;

// ObjectFactory intentionally left minimal; JAXB marshaller doesn't require it to be populated for this example.
@XmlRegistry
public class ObjectFactory {

    public ObjectFactory() {
    }

    public Add createAdd() {
        return new Add();
    }

    public AddResponse createAddResponse() {
        return new AddResponse();
    }

    public Multiply createMultiply() {
        return new Multiply();
    }

    public MultiplyResponse createMultiplyResponse() {
        return new MultiplyResponse();
    }

    public Divide createDivide() {
        return new Divide();
    }

    public DivideResponse createDivideResponse() {
        return new DivideResponse();
    }
}
