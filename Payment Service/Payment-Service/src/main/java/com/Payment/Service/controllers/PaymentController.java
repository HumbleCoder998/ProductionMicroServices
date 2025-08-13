package com.Payment.Service.controllers;

import com.Payment.Service.DTO.ProductDto;
import com.razorpay.*;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    @Autowired
    private RazorpayClient razorpayClient;

    @PostMapping(value = "/createOrder")
    public ResponseEntity<Payment> createOrder(@RequestBody ProductDto productDto) throws RazorpayException {
    JSONObject orderRequest = new JSONObject();
    orderRequest.put("amount",productDto.getPrice());
    orderRequest.put("currency","INR");
    orderRequest.put("receipt","receipt1");
    JSONObject notes = new JSONObject();
    notes.put("notes_key_1",productDto.getDescription());
    orderRequest.put("notes",notes);
    Order order = razorpayClient.orders.create(orderRequest);
    String orderId = order.get("id");
    JSONObject paymentRequest = new JSONObject();
    paymentRequest.put("amount",500);
    paymentRequest.put("currency","INR");
    paymentRequest.put("email", "gaurav.kumar@example.com");
    paymentRequest.put("order_id", orderId);
    paymentRequest.put("method", "card");
    JSONObject card = new JSONObject();
    card.put("number", "4386289407660153");
    card.put("name", "Gaurav");
    card.put("expiry_month", 11);
    card.put("expiry_year", 30);
    card.put("cvv", 100);
    paymentRequest.put("card", card);
    JSONObject authentication = new JSONObject();
    authentication.put("authentication_channel", "browser");
    paymentRequest.put("authentication", authentication);

    JSONObject browser = new JSONObject();
    browser.put("java_enabled", false);
    browser.put("javascript_enabled", false);
    browser.put("timezone_offset", 11);
    browser.put("color_depth", 23);
    browser.put("screen_width", 23);
    browser.put("screen_height", 100);
    paymentRequest.put("browser", browser);

    Payment payment = razorpayClient.payments.createJsonPayment(paymentRequest);
    return ResponseEntity.ok(payment);

    }

}
