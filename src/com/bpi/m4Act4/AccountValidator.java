package com.bpi.m4Act4;

public class AccountValidator {

	// Method to validate account number
    public void validateAccountNumber(String accountNumber) throws Exception {
        if (accountNumber == null) {
            throw new NullPointerException("Cannot be null");
        }
        if (accountNumber.length() != 10) {
            throw new Exception("Must be 10 digits");
        }
        System.out.println("Valid account: " + accountNumber);
    }


}
