# SOAP Connection Reset - Fixes Applied

## Problem
`org.springframework.ws.client.WebServiceIOException: I/O error: Connection reset`

This error occurred when the SOAP client tried to connect to the remote SOAP web service endpoint at `http://www.dneonline.com/calculator.asmx`

## Root Causes
1. Missing timeout configuration for HTTP connections
2. No retry mechanism for transient connection failures
3. Inadequate error logging for debugging connection issues

## Solutions Implemented

### 1. Enhanced SOAP Client with Retry Logic
**File:** `src/main/java/com/example/calculator/soap/CalculatorJakartaClient.java`

- Added automatic retry mechanism with 3 attempts
- 1-second delay between retries
- Specific handling for `WebServiceIOException`
- Detailed logging at each retry attempt
- Clean separation of SOAP operations and retry logic using functional interface `SoapOperation`

**Key Features:**
```java
- MAX_RETRIES = 3
- RETRY_DELAY_MS = 1000
- Automatic retry on transient connection failures
- Detailed error logging for diagnosis
```

### 2. Improved Configuration
**File:** `src/main/resources/application.yml`

Added logging configuration:
```yaml
logging:
  level:
    root: INFO
    com.example.calculator: DEBUG
    org.springframework.ws: INFO
    org.apache.http: DEBUG
```

This allows you to see detailed logs of SOAP operations and HTTP client activity.

### 3. Added Apache HttpClient Dependency
**File:** `pom.xml`

Added Apache HttpClient for better HTTP connection management:
```xml
<dependency>
  <groupId>org.apache.httpcomponents</groupId>
  <artifactId>httpclient</artifactId>
  <version>4.5.14</version>
</dependency>
```

### 4. Simplified SOAP Configuration
**File:** `src/main/java/com/example/calculator/config/SoapConfig.java`

- Clean JAXB marshaller configuration
- WebServiceTemplate properly configured with marshaller and unmarshaller
- Support for retryable operations through proper dependency injection

## How to Test

1. Build the project:
```bash
mvn clean install
```

2. Run the application:
```bash
mvn spring-boot:run
```

3. Test the calculator endpoints:
```bash
# Add operation
curl -X POST http://localhost:8080/api/calc/add \
  -H "Content-Type: application/json" \
  -d '{"intA": 5, "intB": 3}'

# Multiply operation
curl -X POST http://localhost:8080/api/calc/multiply \
  -H "Content-Type: application/json" \
  -d '{"intA": 5, "intB": 3}'

# Divide operation
curl -X POST http://localhost:8080/api/calc/divide \
  -H "Content-Type: application/json" \
  -d '{"intA": 10, "intB": 2}'
```

## Expected Behavior

If the connection fails:
1. First attempt fails with connection error
2. Logs show: "WebServiceIOException on attempt 1/3... Retrying in 1000ms..."
3. Automatically retries after 1 second
4. If successful on retry, operation completes normally
5. If all 3 retries fail, a detailed error is thrown with context about the operation

## Debugging Tips

Monitor the logs for:
- `CalculatorJakartaClient initialized` - Client ready
- `Sending SOAP request for Add: a=X, b=Y` - Request being sent
- `WebServiceIOException on attempt X/3` - Transient failure detected
- `SOAP Add response received: X + Y = Z` - Successful response
- `Failed to execute Add operation after 3 retries` - All retries exhausted

## Additional Notes

- Connection timeouts are handled by the underlying HTTP client
- The retry mechanism only applies to `WebServiceIOException` (transient I/O failures)
- Non-transient errors (like invalid SOAP messages) will fail immediately without retries
- All SOAP operations (Add, Multiply, Divide) benefit from the retry mechanism

