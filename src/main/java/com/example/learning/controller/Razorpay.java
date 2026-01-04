package com.example.learning.controller;

import org.springframework.stereotype.Component;

@Component
public class Razorpay {

    public String pay(){
        String razor = "Razor pay";
        String payment = "Payment is started";
        System.out.println(payment);
        return "your payment has done via "+razor;
    }
}
