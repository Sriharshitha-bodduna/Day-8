package com.codegnan.controlstatements;

import java.util.Scanner;

public class ParkingFeeCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the vehicle type (Car, Bike, Truck): ");
		String vehicleType = sc.next();
		System.out.println("Enter the time of arrival (24-hour format, e.g., 14 for 2 PM):");
		int arrival = sc.nextInt();
		System.out.println("Enter the time of departure (24-hour format, e.g., 18 for 6 PM(:");
		int departure = sc.nextInt();
		double ratePerHour = 0.0;
		switch (vehicleType.toLowerCase()) {
			case "car":
				ratePerHour = 50;
				break;
			case "bike":
				ratePerHour = 30;
				break;
			case "truck":
				ratePerHour = 100;
				break;
			default:
				System.out.println("Invalid vehicle type!");
				return;
		}
		int hours;
		if (departure >= arrival) {
		    hours = departure - arrival;
	    } else {
	    		hours = (24 - arrival) + departure;
	    }
		double totalFee = hours * ratePerHour;
		if (hours > 5) {
			double discount = totalFee * 0.20;
			totalFee -= discount;
		}
		boolean nightTime = false;
		for (int i = 0; i < hours; i++) {
			int currentHour = (arrival + i) % 24;
			if (currentHour >= 18 || currentHour < 8) {
			nightTime = true;
			break;
		}
	}
    if (nightTime) {
    		totalFee += totalFee * 0.50;
    }
    System.out.printf("Total parking fee: ₹%.1f\n", totalFee);
    sc.close();
	}
}
