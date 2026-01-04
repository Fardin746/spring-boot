package com.example.learning;

import com.example.learning.controller.Razorpay;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LearningApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(LearningApplication.class, args);
	}

	public LearningApplication(Razorpay razorpay) {
		this.razorpay = razorpay;
	}

	private Razorpay razorpay;



	@Override
	public void run(String... args) throws Exception {
		String  pay = razorpay.pay();
		System.out.println(pay);

	}
}
