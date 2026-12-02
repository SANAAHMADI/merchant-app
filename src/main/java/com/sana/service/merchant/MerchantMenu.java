package com.sana.service.merchant;

import java.util.Scanner;

public class MerchantMenu {
    public void displayMenu() {
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.println("To Register Merchant: Press 1");
                break;
            case 2:
                System.out.println("To Active Merchant: Press 2");
                break;
            case 3:
                System.out.println("To Change Registeration Status: Press 3");
                break;
            case 4:
                System.out.println("To Change Activation Status: Press 4");
                break;
            case 5:
                System.out.println("Quit : Press 5");
                break;
            default:
                System.out.println("Invalid choice!");
        }
        scanner.close();
    }
}
