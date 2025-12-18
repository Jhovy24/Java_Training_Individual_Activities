package com.bpi.m3G1;

import java.util.LinkedList;
import java.util.Queue;

public class ProcessNextProduct {
	
	private static Queue<Product> checkoutQueue = new LinkedList<>();
    private static double totalBill = 0.0;
    
		  public static void processNextProduct() {
		        if (checkoutQueue.isEmpty()) {
		            System.out.println("No products in the queue.");
		            return;
		        }
		        Product next = checkoutQueue.poll(); // FIFO
		        totalBill += next.getPrice();
		        System.out.println("Processed: " + next.getName() + " - Php " + next.getPrice());
		        System.out.println("Updated Total Bill: Php " + totalBill);
		    }


	}


