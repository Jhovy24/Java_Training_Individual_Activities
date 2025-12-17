package com.bpi.m1Act4;

import java.util.Scanner;

public class M1_Activity4Main {
	
    //Conditional Statement
	public static void main(String[] args) {
	    Scanner scanner = new Scanner (System.in);
		 
		System.out.print("Please enter your age: ");
		int age = scanner.nextInt();
		
		if (age < 18) {
	        System.out.print("Minor");
        } else if (age >= 18 && age <= 59) {
            System.out.print("Adult");
        } else if (age >= 60) {
	        System.out.print("Senior");
	    }  
	    
	    scanner.close();
	}

}
