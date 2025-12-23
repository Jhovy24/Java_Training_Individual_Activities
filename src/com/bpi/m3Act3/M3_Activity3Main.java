package com.bpi.m3Act3;

import java.util.*;
import java.util.HashMap;

public class M3_Activity3Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

		// 1. Create a Map of Products with initial records
		Map<String, Double> products = new HashMap<>();
		products.put("Laptop", 1200.55);
		products.put("Mouse", 800.99);
		products.put("Headphones", 150.89);
		products.put("Keyboard", 99.99);
		products.put("Mousepad", 50.99);

		int choice;
		do {
			// 2. Display menu repeatedly
			System.out.println("\n Select an option:");
			System.out.println("1. Search a product");
			System.out.println("2. Add a product");
			System.out.println("3. Print all products and prices");
			System.out.println("4. Find the cheapest product");
			System.out.println("5. Exit");
			System.out.print("> ");
			choice = scanner.nextInt();
			scanner.nextLine(); // consume newline
			switch (choice) {
			case 1: // 1. Search a product
				System.out.print("Enter product name to search: ");
				String searchName = scanner.nextLine();
				if (products.containsKey(searchName)) {
					System.out.println(searchName + " costs Php " + products.get(searchName));

				} else {
					System.out.println("Product not found.");
				}
				break;

			case 2: // 2. Add a product
				System.out.print("Enter product name: ");
				String newName = scanner.nextLine();
				System.out.print("Enter product price: ");
				double newPrice = scanner.nextDouble();
				products.put(newName, newPrice);
				System.out.println("Product added: " + newName);
				break;
			case 3: // 3. Print all products and prices
				System.out.println("\n--- Product List ---");
				for (Map.Entry<String, Double> entry : products.entrySet()) {
					System.out.println(entry.getKey() + " : Php " + entry.getValue());
				}
				System.out.println("Total unique products: " + products.size());
				break;

			case 4: // 4. Find the cheapest product
				if (!products.isEmpty()) {
					String cheapestProduct = null;
					double cheapestPrice = Double.MAX_VALUE;
					for (Map.Entry<String, Double> entry : products.entrySet()) {
						if (entry.getValue() < cheapestPrice) {
							cheapestPrice = entry.getValue();
							cheapestProduct = entry.getKey();
						}
					}
					System.out.println("Cheapest product: " + cheapestProduct + " (Php " + cheapestPrice + ")");
				} else {
					System.out.println("No products available.");
				}
				break;

			case 5: // 5. Exit
			default:
				System.out.println("Exiting...");
			}
		} while (choice != 5);

		scanner.close();
	}

}
