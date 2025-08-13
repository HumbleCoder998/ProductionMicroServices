package com.Payment.Service.configuration;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfig {

    @Value("${key}")
    private String razorPayKey;

    @Value("${secret}")
    private String razorPaySecret;
    @Bean
    public RazorpayClient getRazorPayClient() throws RazorpayException {
        RazorpayClient instance = new RazorpayClient(razorPayKey,razorPaySecret);
        return instance;
    }
}
