package com.codegnan.controlstatements;

import java.util.Scanner;

public class EmployeeSalaryCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter years of experience: ");
		int experience = sc.nextInt();
		System.out.println("Enter performance score (out of 10): ");
		double performance = sc.nextDouble();
		double baseSalary =  0.0;
		double bonus = 0.0;
		double totalSalary = 0.0;
		if (experience < 2) {
			baseSalary = 30000;
		} else if (experience <= 5) {
			baseSalary = 50000;
		} else {
			baseSalary = 70000;
		}
		if (performance >= 8) {
			bonus = baseSalary * 0.10;
		}
		totalSalary = baseSalary + bonus;
		System.out.println("\n-----SALARY DETAILS-----");
		System.out.printf("Base Salary: ₹%.2f\n", baseSalary);
		System.out.printf("Bonus: ₹%.2f\n", bonus);
		System.out.printf("Total Salary: ₹%.2f\n", totalSalary);
		sc.close();
		}
}
