package com.sana.service.merchant;

import java.util.Scanner;

public class RegistrationServiceImpl implements RegistrationService{
    @Override
    public void registerMerchant() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== Merchant Registration =====");

        System.out.print("Enter Merchant Name: ");
        String merchantName = scanner.nextLine();

        System.out.print("Enter Owner Name: ");
        String ownerName = scanner.nextLine();

        System.out.println("Merchant registered successfully!");
    }

    @Override
    public void changeStatus() {

    }

    @Override
    public void viewMerchantRegistrationList() {

    }
}
