package com.sana.exception.mechant;

public class GeneralExceptionHandler {

    public void validateName(String name, String fieldName) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    fieldName + " cannot be empty!"
            );
        }

        if (name.trim().length() > 10) {
            throw new IllegalArgumentException(
                    fieldName + " cannot exceed 10 characters!"
            );
        }

        if (!name.matches("[a-zA-Z ]+")) {
            throw new IllegalArgumentException(
                    fieldName + " cannot contain numbers or special characters!"
            );
        }
    }

    public Long validateLong(String input, String fieldName) {

        try {
            long value = Long.parseLong(input.trim());

            if (value <= 0) {
                throw new IllegalArgumentException(
                        fieldName + " must be greater than zero!"
                );
            }

            return value;

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    fieldName + " must be a valid number!"
            );
        }
    }

    public int validateInteger(String input, String fieldName) {

        try {
            return Integer.parseInt(input.trim());

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    fieldName + " must be a valid number!"
            );
        }
    }

    public void validateRange(int value, int min, int max, String fieldName) {

        if (value < min || value > max) {
            throw new IllegalArgumentException(
                    "Invalid " + fieldName + "! Please choose between "
                            + min + " and " + max + "."
            );
        }
    }
}