package com.bpi.m3G1;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class M3_Group3_Activity1 {

       
	public static void main(String[] args) {     
	
		Queue<Product> checkoutQueue = new LinkedList<>();
	    Scanner scanner = new Scanner(System.in);
	    
		//Add 5 initial products
	    checkoutQueue.add(new Product("Laptop", 1200.50));
	    checkoutQueue.add(new Product("Phone", 800.00));
	    checkoutQueue.add(new Product("Headphones", 150.75));
        checkoutQueue.add(new Product("Keyboard", 99.99));
        checkoutQueue.add(new Product("Mouse", 49.50));
        
		 int choice;
		    do {
		        	DisplayMenu.displayMenu();
		            choice = InputValidation.getIntInput("Enter your choice: ");
		            switch (choice) {
		                case 1: AddProduct.addProduct(); break;
		                case 2: ProcessNextProduct.processNextProduct(); break;
		                case 3: CheckNumberOfProduct.checkNumberOfProduct(); break;
		                case 4: ViewTotalBill.viewTotalBill(); break;
		                case 5:  ExitProgram.exitProgram(); break;
		                default: System.out.println("Invalid choice. Try again.");
		        }
		     } while (choice != 5);
		        scanner.close();
		        
		    }
	
	
              
	}


