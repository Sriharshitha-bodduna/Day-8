package com.codegnan.controlstatements;

import java.util.Scanner;

public class QuadrilateralType {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter four sides (a b c d): ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int d = sc.nextInt();
		String type = "";
		if (a == b && b == c && c == d) {
			type = "Square";
		} else {
			if ( a == c && b == d) {
				type = "Rectangle";
			} else {
				type = "Other";
			}
		}
		System.out.println(type);
		sc.close();
	}

}
