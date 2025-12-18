package com.bpi.m3G1;

public class ExitProgram {
    private static double totalBill = 0.0;
    
    public static void exitProgram() {
        System.out.println("Closing Cashier line...");
        System.out.println("Final Total Bill: Php" + totalBill);
    }

}
