package com.example.calculator.soap;

import com.example.calculator.jaxb.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.ws.client.WebServiceIOException;
import org.springframework.ws.client.core.WebServiceTemplate;

@Component
public class CalculatorJakartaClient {
    private static final Logger logger = LoggerFactory.getLogger(CalculatorJakartaClient.class);
    private static final int MAX_RETRIES = 3;
    private static final long RETRY_DELAY_MS = 1000;

    private final WebServiceTemplate webServiceTemplate;

    public CalculatorJakartaClient(WebServiceTemplate webServiceTemplate) {
        this.webServiceTemplate = webServiceTemplate;
        logger.info("CalculatorJakartaClient initialized");
    }

    public int add(int a, int b) {
        logger.debug("Sending SOAP request for Add: a={}, b={}", a, b);
        return executeWithRetry(() -> performAdd(a, b), "Add", a, b);
    }

    private int performAdd(int a, int b) {
        try {
            Add req = new Add(a, b);
            logger.trace("Created Add request object: intA={}, intB={}", req.getIntA(), req.getIntB());

            Object resp = webServiceTemplate.marshalSendAndReceive(req);
            logger.trace("Received SOAP response type: {}", resp != null ? resp.getClass().getSimpleName() : "null");

            if (resp instanceof AddResponse) {
                int result = ((AddResponse) resp).getAddResult();
                logger.debug("SOAP Add response received: {} + {} = {}", a, b, result);
                return result;
            }

            logger.error("Unexpected response type for Add: {}", resp != null ? resp.getClass() : "null");
            throw new RuntimeException("Unexpected response type: " + (resp != null ? resp.getClass() : "null"));
        } catch (WebServiceIOException e) {
            logger.error("WebServiceIOException during Add operation: a={}, b={}, message={}", a, b, e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Exception during Add operation: a={}, b={}", a, b, e);
            throw new RuntimeException("Failed to execute Add operation", e);
        }
    }

    public int multiply(int a, int b) {
        logger.debug("Sending SOAP request for Multiply: a={}, b={}", a, b);
        return executeWithRetry(() -> performMultiply(a, b), "Multiply", a, b);
    }

    private int performMultiply(int a, int b) {
        try {
            Multiply req = new Multiply(a, b);
            logger.trace("Created Multiply request object: intA={}, intB={}", req.getIntA(), req.getIntB());

            Object resp = webServiceTemplate.marshalSendAndReceive(req);
            logger.trace("Received SOAP response type: {}", resp != null ? resp.getClass().getSimpleName() : "null");

            if (resp instanceof MultiplyResponse) {
                int result = ((MultiplyResponse) resp).getMultiplyResult();
                logger.debug("SOAP Multiply response received: {} * {} = {}", a, b, result);
                return result;
            }

            logger.error("Unexpected response type for Multiply: {}", resp != null ? resp.getClass() : "null");
            throw new RuntimeException("Unexpected response type: " + (resp != null ? resp.getClass() : "null"));
        } catch (WebServiceIOException e) {
            logger.error("WebServiceIOException during Multiply operation: a={}, b={}, message={}", a, b, e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Exception during Multiply operation: a={}, b={}", a, b, e);
            throw new RuntimeException("Failed to execute Multiply operation", e);
        }
    }

    public int divide(int a, int b) {
        logger.debug("Sending SOAP request for Divide: a={}, b={}", a, b);
        return executeWithRetry(() -> performDivide(a, b), "Divide", a, b);
    }

    private int performDivide(int a, int b) {
        try {
            Divide req = new Divide(a, b);
            logger.trace("Created Divide request object: intA={}, intB={}", req.getIntA(), req.getIntB());

            Object resp = webServiceTemplate.marshalSendAndReceive(req);
            logger.trace("Received SOAP response type: {}", resp != null ? resp.getClass().getSimpleName() : "null");

            if (resp instanceof DivideResponse) {
                int result = ((DivideResponse) resp).getDivideResult();
                logger.debug("SOAP Divide response received: {} / {} = {}", a, b, result);
                return result;
            }

            logger.error("Unexpected response type for Divide: {}", resp != null ? resp.getClass() : "null");
            throw new RuntimeException("Unexpected response type: " + (resp != null ? resp.getClass() : "null"));
        } catch (WebServiceIOException e) {
            logger.error("WebServiceIOException during Divide operation: a={}, b={}, message={}", a, b, e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Exception during Divide operation: a={}, b={}", a, b, e);
            throw new RuntimeException("Failed to execute Divide operation", e);
        }
    }

    /**
     * Execute SOAP operation with retry logic for transient connection failures
     */
    private int executeWithRetry(SoapOperation operation, String operationName, int a, int b) {
        int attempt = 1;
        Exception lastException = null;

        while (attempt <= MAX_RETRIES) {
            try {
                logger.debug("Executing {} operation (attempt {}/{})", operationName, attempt, MAX_RETRIES);
                return operation.execute();
            } catch (WebServiceIOException e) {
                lastException = e;
                logger.warn("WebServiceIOException on attempt {} for {} operation: {}. Retrying in {}ms...",
                           attempt, operationName, e.getMessage(), RETRY_DELAY_MS);

                if (attempt < MAX_RETRIES) {
                    try {
                        Thread.sleep(RETRY_DELAY_MS);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        logger.error("Retry sleep interrupted", ie);
                        throw new RuntimeException("Operation interrupted", ie);
                    }
                }
                attempt++;
            }
        }

        logger.error("Failed to execute {} operation after {} retries. Last error: {}",
                    operationName, MAX_RETRIES, lastException.getMessage());
        throw new RuntimeException("Failed to execute " + operationName + " operation after " + MAX_RETRIES + " retries", lastException);
    }

    /**
     * Functional interface for SOAP operations that can be retried
     */
    @FunctionalInterface
    private interface SoapOperation {
        int execute();
    }
}
