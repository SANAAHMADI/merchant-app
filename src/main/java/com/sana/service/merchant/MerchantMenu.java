package com.sana.service.merchant;

import com.sana.enums.merchant.Status;
import com.sana.model.merchant.Activation;
import com.sana.model.merchant.Registration;

import java.util.List;
import java.util.Scanner;

public class MerchantMenu {

    private final RegistrationService registrationService;
    private final ActivationService activationService;

    public MerchantMenu(RegistrationService registrationService, ActivationService activationService) {
        this.registrationService = registrationService;
        this.activationService = activationService;
    }

    public void displayMenu() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Merchant Menu ---");
            System.out.println("1. Register Merchant");
            System.out.println("2. Active Merchant");
            System.out.println("3. View Register List");
            System.out.println("4. View Active List");
            System.out.println("5. Change Registration Status");
            System.out.println("6. Change Activation Status");
            System.out.println("7. Delete Registration");
            System.out.println("8. Delete Activation");
            System.out.println("9. Quit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> handleRegisterMerchant(scanner);
                case 2 -> handleActivateMerchant(scanner);
                case 3 -> handleViewRegistrationList();
                case 4 -> handleViewActivationList();
                case 5 -> handleChangeRegistrationStatus(scanner);
                case 6 -> handleChangeActivationStatus(scanner);
                case 7 -> handleDeleteRegistration(scanner);
                case 8 -> handleDeleteActivation(scanner);
                case 9 -> {
                    System.out.println("Quitting...");
                    running = false;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private void handleRegisterMerchant(Scanner scanner) {
        System.out.print("Enter merchant name: ");
        String merchantName = scanner.nextLine().trim();

        System.out.print("Enter owner name: ");
        String ownerName = scanner.nextLine().trim();

        registrationService.registerMerchant(merchantName, ownerName);
        System.out.println("Merchant registration request submitted.");
    }

    private void handleActivateMerchant(Scanner scanner) {
        System.out.print("Enter merchant name: ");
        String merchantName = scanner.nextLine().trim();

        System.out.print("Enter owner name: ");
        String ownerName = scanner.nextLine().trim();

        activationService.createActivationForMerchant(merchantName, ownerName);
        System.out.println("Merchant activation created.");
    }

    private void handleChangeRegistrationStatus(Scanner scanner) {
        System.out.print("Enter registration ID: ");

        try {
            Long registrationId = Long.parseLong(scanner.nextLine().trim());

            System.out.println("Select destination status:");
            System.out.println("1. PENDING");
            System.out.println("2. APPROVED");

            int choice = Integer.parseInt(scanner.nextLine().trim());

            Status destinationStatus = switch (choice) {
                case 1 -> Status.PENDING;
                case 2 -> Status.APPROVED;
                default -> throw new IllegalArgumentException("Invalid status choice!");
            };

            registrationService.changeStatus(registrationId, destinationStatus);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleChangeActivationStatus(Scanner scanner) {
        System.out.print("Enter activation ID: ");

        try {
            Long activationId = Long.parseLong(scanner.nextLine().trim());

            System.out.println("Select destination status:");
            System.out.println("1. PENDING");
            System.out.println("2. APPROVED");

            int choice = Integer.parseInt(scanner.nextLine().trim());

            Status destinationStatus = switch (choice) {
                case 1 -> Status.PENDING;
                case 2 -> Status.APPROVED;
                default -> throw new IllegalArgumentException("Invalid status choice!");
            };

            activationService.changeStatus(activationId, destinationStatus);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleDeleteActivation(Scanner scanner) {

        System.out.println("Enter Activation ID:");

        try {
            Long activationId = Long.parseLong(scanner.nextLine().trim());

            activationService.deleteActivation(activationId);

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Please enter a valid number.");
        }

    }

    private void handleDeleteRegistration(Scanner scanner) {

        System.out.println("Enter Registration ID:");

        try {
            Long registrationId = Long.parseLong(scanner.nextLine().trim());

            registrationService.deleteRegistration(registrationId);

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Please enter a valid number.");
        }
    }

    private void handleViewActivationList() {
        System.out.println("Activation List:");

        List<Activation> activations =
                activationService.viewActivationList();

        if (activations.isEmpty()) {
            System.out.println("No activations found.");
            return;
        }

        int counter = 1;

        for (Activation activation : activations) {

            System.out.println("\nRecord " + counter++);
            System.out.println(activation);
        }
    }

    private void handleViewRegistrationList() {
        System.out.println("Registration List:");

        List<Registration> registrations =
                registrationService.viewRegistrationList();

        if (registrations.isEmpty()) {
            System.out.println("No registrations found.");
            return;
        }

        int counter = 1;

        for (Registration registration : registrations) {

            System.out.println("\nRecord " + counter++);
            System.out.println(registration);
        }
    }
}