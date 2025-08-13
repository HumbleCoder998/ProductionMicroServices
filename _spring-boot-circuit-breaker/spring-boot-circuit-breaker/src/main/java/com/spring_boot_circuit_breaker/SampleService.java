package com.spring_boot_circuit_breaker;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

@Service
public class SampleService {

    private static final String SAMPLE_SERVICE="sampleService";

    @CircuitBreaker(name = SAMPLE_SERVICE , fallbackMethod = "fallbackResponse")
    public String callExternalService()
    {
     if(Math.random() > 0.5)
     {
         throw new RuntimeException("Service failed");
     }
     return "Service call succedded";
    }

    public String fallbackResponse(Exception ex)
    {
     return "Fallback Response : "+ex.getMessage();
    }
}
