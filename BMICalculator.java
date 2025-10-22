package com.codegnan.controlstatements;

import java.util.Scanner;

public class BMICalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter weight (in kg): ");
		double weight = sc.nextDouble();
		System.out.println("Enter height (in meters): ");
		double height = sc.nextDouble();
		double bmi = weight / (height * height);
		String category = "";
		if (bmi < 18.5) {
			category = "Underweight";
		} else {
			if (bmi < 25.0) {
				category = "Normal";
			} else {
				if (bmi < 30.0) {
					category = "Overweight";
				} else {
					category = "Obese";
				}
			}
		}
		System.out.printf("BMI: %.2f\n", bmi);
		System.out.println("Category: " + category);
		sc.close();
	}

}
