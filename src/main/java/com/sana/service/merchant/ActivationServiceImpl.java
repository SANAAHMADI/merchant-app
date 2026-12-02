package com.sana.service.merchant;

import java.util.Scanner;

public class ActivationServiceImpl implements ActivationService {
    @Override
    public void activeMerchant() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== Merchant Activation =====");

        System.out.print("Enter Merchant Name: ");
        String merchantName = scanner.nextLine();

        System.out.print("Enter Owner Name: ");
        String ownerName = scanner.nextLine();

        System.out.println("Merchant activated successfully!");
    }

    @Override
    public void changeStatus() {

    }

    @Override
    public void viewMerchantActivationList() {

    }
}
