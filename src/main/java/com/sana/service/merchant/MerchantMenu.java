package com.sana.service.merchant;

import com.sana.dto.merchant.ActivationRequestDto;
import com.sana.dto.merchant.RegistrationRequestDto;
import com.sana.enums.merchant.Status;
import com.sana.exception.mechant.GeneralExceptionHandler;
import com.sana.model.merchant.Activation;
import com.sana.model.merchant.Registration;
import com.sana.util.ScannerUtil;

import java.util.List;

public class MerchantMenu {

    private final RegistrationService registrationService;
    private final ActivationService activationService;
    private final GeneralExceptionHandler generalValidator;

    public MerchantMenu(RegistrationService registrationService, ActivationService activationService, GeneralExceptionHandler generalValidator) {
        this.registrationService = registrationService;
        this.activationService = activationService;
        this.generalValidator = generalValidator;
    }

    private String readValidName(String fieldName) {

        while (true) {
            System.out.print("Enter " + fieldName + ": ");
            String name = ScannerUtil.readString();

            try {
                generalValidator.validateName(name, fieldName);
                return name;

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public void displayMenu() {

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

            int choice;

            try {
                choice = generalValidator.validateInteger(
                        ScannerUtil.readString(),
                        "Menu choice"
                );

                generalValidator.validateRange(choice, 1, 9, "menu choice");

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
                continue;
            }

            switch (choice) {
                case 1 -> handleRegisterMerchant();
                case 2 -> handleActivateMerchant();
                case 3 -> handleViewRegistrationList();
                case 4 -> handleViewActivationList();
                case 5 -> handleChangeRegistrationStatus();
                case 6 -> handleChangeActivationStatus();
                case 7 -> handleDeleteRegistration();
                case 8 -> handleDeleteActivation();
                case 9 -> {
                    System.out.println("Quitting...");
                    running = false;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private void handleRegisterMerchant() {

        String merchantName = readValidName("Merchant name");
        String ownerName = readValidName("Owner name");

        RegistrationRequestDto request =
                new RegistrationRequestDto(merchantName, ownerName);

        registrationService.registerMerchant(request);

        System.out.println("Merchant registered successfully!");
    }

    private void handleActivateMerchant() {
        String merchantName = readValidName("Merchant name");
        String ownerName = readValidName("Owner name");

        ActivationRequestDto request =
                new ActivationRequestDto(merchantName, ownerName);

        try {
            activationService.createActivationForMerchant(request);
            System.out.println("Merchant activation created successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void handleChangeRegistrationStatus() {
        System.out.print("Enter registration ID: ");

        try {
            Long registrationId = generalValidator.validateLong(
                    ScannerUtil.readString(),
                    "Registration ID"
            );

            System.out.println("Select destination status:");
            System.out.println("1. PENDING");
            System.out.println("2. APPROVED");

            int choice = generalValidator.validateInteger(
                    ScannerUtil.readString(),
                    "Status choice"
            );

            generalValidator.validateRange(choice, 1, 2, "status choice");

            Status destinationStatus = switch (choice) {
                case 1 -> Status.PENDING;
                case 2 -> Status.APPROVED;
                default -> throw new IllegalArgumentException("Invalid status choice!");
            };

            registrationService.changeStatus(registrationId, destinationStatus);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void handleChangeActivationStatus() {
        System.out.print("Enter activation ID: ");

        try {
            Long activationId = generalValidator.validateLong(
                    ScannerUtil.readString(),
                    "Activation ID"
            );

            System.out.println("Select destination status:");
            System.out.println("1. PENDING");
            System.out.println("2. APPROVED");

            int choice = generalValidator.validateInteger(
                    ScannerUtil.readString(),
                    "Status choice"
            );

            generalValidator.validateRange(
                    choice, 1, 2, "status choice"
            );

            Status destinationStatus = switch (choice) {
                case 1 -> Status.PENDING;
                case 2 -> Status.APPROVED;
                default -> throw new IllegalStateException("Invalid status choice!");
            };

            activationService.changeStatus(activationId, destinationStatus);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void handleDeleteActivation() {

        System.out.println("Enter Activation ID:");

        try {
            Long activationId = generalValidator.validateLong(
                    ScannerUtil.readString(),
                    "Activation ID"
            );

            activationService.deleteActivation(activationId);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }

    private void handleDeleteRegistration() {
        System.out.println("Enter Registration ID:");

        try {
            Long registrationId = generalValidator.validateLong(
                    ScannerUtil.readString(),
                    "Registration ID"
            );

            registrationService.deleteRegistration(registrationId);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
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