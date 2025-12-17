package com.bpi.m1Act2;

import java.util.Scanner;
public class M1_Activity2Main {
 
	//Typecasting and Parsing of between Data Types
	public static void main(String[] args) {
		
        //Read the user's age input as a String using Scanner
        Scanner askAge = new Scanner(System.in);
        System.out.println("What is your Age?: ");
        String ageGet = askAge.nextLine();

        //Convert the String into an int
        int intAge = Integer.parseInt(ageGet);

        //Convert the int into a double
        double doubleAge = Double.parseDouble(ageGet);

        //Display both the int and the double version of the age
        System.out.println("Your Age in INT: " + intAge);
        System.out.println("Your Age in Double: " + doubleAge);

    }

}
