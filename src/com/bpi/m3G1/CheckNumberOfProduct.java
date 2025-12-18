package com.bpi.m3G1;

import java.util.LinkedList;
import java.util.Queue;

public class CheckNumberOfProduct {
	private static Queue<Product> checkoutQueue = new LinkedList<>();

	public static void checkNumberOfProduct() {
        System.out.println("Products waiting in queue: " + checkoutQueue.size());
    }

}
	
