package com.bpi.m1Act3;

import java.util.Scanner;

public class M1_Activity3Main {
	
	//Use of Methods and Operators
	public static void main(String[] args) {

	//Input two integers. Compute sum, difference, and product 
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter the first number: ");
    int a = scanner.nextInt();

    System.out.print("Enter the second number: ");
    int b = scanner.nextInt();
    int sum = a + b;
    int difference = a - b;
    int product = a * b;
   
    // Display results
    System.out.println("Sum: " + sum);
    System.out.println("Difference: " + difference);
    System.out.println("Product: " + product);

    scanner.close();
    }

}
