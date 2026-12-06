package com.sana.exception.fibonacci;

public class FibonacciExceptionHandler {

    public void validateInput(int n) {

        if (n < 0) {
            throw new IllegalArgumentException(
                    "Number of Fibonacci elements cannot be negative."
            );
        }
    }
}