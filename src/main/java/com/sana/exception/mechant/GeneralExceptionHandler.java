package com.sana.exception.mechant;

public class GeneralExceptionHandler {
    public void validate(String merchantName, String ownerName) {

        if (merchantName == null || merchantName.isBlank()) {
            throw new IllegalArgumentException("Merchant name cannot be empty");
        }

        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("Owner name cannot be empty");
        }

        if (!merchantName.matches("[a-zA-Z\\s]+")) {
            throw new IllegalArgumentException("Merchant name cannot contain numbers or special characters!");
        }

        if (!ownerName.matches("[a-zA-Z\\s]+")) {
            throw new IllegalArgumentException("Owner name cannot contain numbers or special characters!");
        }

        if (merchantName.length() > 10) {
            throw new IllegalArgumentException("Merchant name cannot exceed 10 characters!");
        }

        if (ownerName.length() > 10) {
            throw new IllegalArgumentException("Owner name cannot exceed 10 characters!");
        }
    }
}
