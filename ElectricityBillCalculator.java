package com.codegnan.controlstatements;

import java.util.Scanner;

public class ElectricityBillCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of units consumed: ");
		int units = sc.nextInt();
		System.out.println("Are you a senior citizen? (yes/no): ");
		String senior = sc.next();
		double bill = 0.0;
		// Calculate bill based on slabs
		if (units <= 100) {
			bill = units * 1.5;
		} else if (units <= 200) {
			bill = 100 * 1.5 + (units - 100) * 2.0;
		} else if (units <= 300) {
			bill = 100 * 1.5 + 100 * 2.0 + (units - 200) * 3.0;
		} else {
			bill = 100 * 1.5 + 100 * 2.0 + 100 * 3.0 + (units - 300) * 5.0;
		}
		// Apply 10% surcharge if total bill > ₹1000
		if (bill > 1000) {
			bill += bill * 0.10; // add 10%
		}
		
		// Apply 5% discount if senior citizen
		if (senior.equalsIgnoreCase("yes")) {
			bill -= bill * 0.05; // subtract 5%
		}
		System.out.printf("Total Electricity Bill: ₹%.2f\n", bill);
		sc.close();
	}

}
