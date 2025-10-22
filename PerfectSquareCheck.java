package com.codegnan.controlstatements;

import java.util.Scanner;

public class PerfectSquareCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = sc.nextInt();
		String result = "";
		if (n >= 0) {
			int sqrt = (int) Math.sqrt(n);
			if (sqrt * sqrt == n) {
				result = "Perfect Square";
		} else {
			result = "Not Perfect Square";
		}
		} else {
			result = "Not Perfect Square";
		}
		System.out.println(result);
		sc.close();
	}

}
