package com.bpi.m3Act2;

import java.util.HashSet;
import java.util.Scanner;

public class M3_Activity2Main {

	public static void main(String[] args) {
		// 1. Create a HashSet of Products with 5 initial data
		HashSet<String> products = new HashSet<>();
		products.add("Laptop");
		products.add("Mouse");
		products.add("Keyboard");
		products.add("Monitor");
		products.add("Printer");

		Scanner scanner = new Scanner(System.in);
		String choice;

		// 2. Display the menu repeatedly until the user chooses to exit
		do {
			System.out.println("\n=== Product Menu ===");
			System.out.println("1. Search a product");
			System.out.println("2. Add a product");
			System.out.println("3. Print all products and count");
			System.out.println("4. Exit");
			System.out.print("Select an option: ");
			choice = scanner.nextLine().trim().toLowerCase();

			switch (choice) {
			case "1":
				// Search a product
				System.out.print("Enter product name to search: ");
				String searchItem = scanner.nextLine();
				if (products.contains(searchItem)) {
					System.out.println(searchItem + " is available in the product list.");
				} else {
					System.out.println(searchItem + " is NOT found in the product list.");
				}
				break;

			case "2":
				// Add a product
				System.out.print("Enter product name to add: ");
				String newProduct = scanner.nextLine();
				if (products.add(newProduct)) {
					System.out.println(newProduct + " has been added.");
				} else {
					System.out.println(newProduct + " already exists in the product list.");
				}
				break;

			case "3":
				// Print all products and count

				System.out.println("Products:");
				for (String product : products) {
					System.out.println("- " + product);
				}
				System.out.println("Total unique products: " + products.size());

				break;

			case "4":
				// Exit
				System.out.println("Exiting... Goodbye!");
				break;

			default:
				System.out.println("Invalid option. Please try again.");
			}
		} while (!choice.equals("4"));

		scanner.close();
	}
}