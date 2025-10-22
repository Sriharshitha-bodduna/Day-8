package com.codegnan.controlstatements;

import java.util.Scanner;

public class TrafficeSimulator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the light color (Green, Yellow, Red): ");
		String light = sc.next();
		System.out.println("Enter the hour (0-23): ");
		int hour = sc.nextInt();
		String action = "";
		if (light.equalsIgnoreCase("Green")) {
			action = "Go";
		} else  {
			if (light.equalsIgnoreCase("Red")) {
				action = "Stop";
			} else {
				if (light.equalsIgnoreCase("Yellow")) {
					if (hour >= 6 && hour < 18) {
						action = "Slow";
					} else {
						action = "Stop";
					}
				} else {
					action = "Invalid Light Color";
				}
			}
		}
		System.out.println(action);
		sc.close();
		}
}