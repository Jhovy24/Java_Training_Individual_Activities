package com.bpi.m4Act1;

public class M4_Activity1Main {
	
	public static void main(String[] args) {
		BankAccount bankAccount = new BankAccount();
		
		System.out.println("=== Bank Account Name Display ===");
		bankAccount.getAccountNameString("ACC-001"); // Output: Juna Dela Cruz
	//	bankAccount.getAccountNameString("ACC-002"); // Output: Maria Santos
        bankAccount.getAccountNameString("ACC-999"); // Output: Error message
        
        System.out.println("=== Program completed succesfully! ===");

	}

}


