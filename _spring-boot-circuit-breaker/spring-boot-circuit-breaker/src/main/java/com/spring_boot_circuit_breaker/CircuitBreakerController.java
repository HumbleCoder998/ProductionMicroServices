package com.spring_boot_circuit_breaker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CircuitBreakerController {
    private final SampleService sampleService;

    public CircuitBreakerController(SampleService sampleService) {
        this.sampleService = sampleService;
    }

    @GetMapping("/test")
    public String testCirucitBreaker()
    {
     return sampleService.callExternalService();
    }
}
