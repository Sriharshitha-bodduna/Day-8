package com.codegnan.controlstatements;

import java.util.Scanner;

public class ShoppingCartCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter total amount: ₹");
		double totalAmount = sc.nextDouble();
		System.out.println("Is it a festival season? (yes/no): ");
		String festival = sc.next();
		System.out.println("Do you have a premium membership? (yes/no): ");
		String premium = sc.next();
		double discount = 0.0;
		double finalAmount = totalAmount;
		if (totalAmount >= 10000) {
			discount = totalAmount * 0.20;
			System.out.println("Applied: 20% discount for ₹10,000 or more");
		} else if (totalAmount >= 5000) {
			discount = totalAmount * 0.10;
			System.out.println("Applied: 10% discount for ₹5,000 or more");
		} else {
			System.out.println("No main discount applied.");
		}
		finalAmount -= discount;
		if (festival.equalsIgnoreCase("yes")) {
			double festDiscount = finalAmount * 0.05;
			finalAmount -= festDiscount;
			System.out.println("Applied: 5% Festival Season discount (₹" + String.format("%.2f", festDiscount) +")");
		}
		if (premium.equalsIgnoreCase("yes")) {
			finalAmount -= 200;
			System.out.println("Applied: ₹200 Premium Membership discount");
		}
		if (finalAmount < 0) {
			finalAmount = 0;
		}
		System.out.println("\n------BILL SUMMARY------");
		System.out.printf("Original Price: ₹%.2f\n", totalAmount);
		System.out.printf("Total Discount Applied: ₹%.2f\n", (totalAmount - finalAmount));
		System.out.printf("Final Payable Amount: ₹%.2f\n", finalAmount);
		sc.close();
		}
	}
