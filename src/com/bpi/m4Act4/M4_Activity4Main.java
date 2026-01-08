package com.bpi.m4Act4;

public class M4_Activity4Main {
	// Main method to test three cases
	public static void main(String[] args) {
		AccountValidator validator = new AccountValidator();

		// Case a: Valid account number
		try {
			validator.validateAccountNumber("1234567890");
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}

		// Case b: Invalid (too short)
		try {
			validator.validateAccountNumber("123");
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}

		// Case c: Invalid (null)
		try {
			validator.validateAccountNumber(null);
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
}
