package com.example.calculator.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;

import jakarta.xml.soap.MessageFactory;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;

import org.springframework.core.io.ClassPathResource;
import org.xml.sax.SAXException;
import java.io.IOException;

@Configuration
public class SoapConfig {
    private static final Logger logger = LoggerFactory.getLogger(SoapConfig.class);

    @Value("${soap.calculator.endpoint}")
    private String calculatorEndpoint;

    @Bean
    public SaajSoapMessageFactory messageFactory() throws Exception {
        logger.info("Initializing SAAJ SOAP Message Factory");
        MessageFactory mf = MessageFactory.newInstance();
        SaajSoapMessageFactory factory = new SaajSoapMessageFactory(mf);
        factory.afterPropertiesSet();
        logger.debug("SAAJ SOAP Message Factory initialized successfully");
        return factory;
    }

    @Bean
    public Jaxb2Marshaller jaxb2Marshaller() {
        logger.info("Initializing JAXB2 Marshaller");
        Jaxb2Marshaller m = new Jaxb2Marshaller();
        // Use classesToBeBound instead of contextPath for explicit control
        m.setClassesToBeBound(
            com.example.calculator.jaxb.Add.class,
            com.example.calculator.jaxb.AddResponse.class,
            com.example.calculator.jaxb.Multiply.class,
            com.example.calculator.jaxb.MultiplyResponse.class,
            com.example.calculator.jaxb.Divide.class,
            com.example.calculator.jaxb.DivideResponse.class,
            com.example.calculator.jaxb.ObjectFactory.class
        );
        logger.debug("JAXB2 Marshaller configured with classes to be bound");
        return m;
    }

    @Bean
    public WebServiceTemplate webServiceTemplate(SaajSoapMessageFactory messageFactory, Jaxb2Marshaller marshaller) {
        logger.info("Initializing WebServiceTemplate with endpoint: {}", calculatorEndpoint);
        WebServiceTemplate wt = new WebServiceTemplate(messageFactory);
        wt.setDefaultUri(calculatorEndpoint);
        wt.setMarshaller(marshaller);
        wt.setUnmarshaller(marshaller);
        logger.debug("WebServiceTemplate configured successfully");
        return wt;
    }

    @Bean
    public Schema calculatorSchema() throws SAXException, IOException {
        logger.info("Loading calculator XSD schema");
        SchemaFactory schemaFactory = SchemaFactory.newInstance("http://www.w3.org/2001/XMLSchema");
        ClassPathResource r = new ClassPathResource("calculator.xsd");
        if (r.exists()) {
            logger.debug("calculator.xsd found and loaded");
            return schemaFactory.newSchema(r.getFile());
        }
        logger.warn("calculator.xsd not found in classpath");
        return null;
    }
}
