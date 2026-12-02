package com.sana.service.fibonacci;

import java.util.Arrays;

public class FibonacciArrayService implements FibonacciService {

    public int[] fibonacciArray(int n) {

        int[] fibArrayNum = new int[n];

        int x = 0;
        int y = 1;

        for (int i = 0; i < n; i++) {

            fibArrayNum[i] = x;

            int next = x + y;
            x = y;
            y = next;

        }

        return fibArrayNum;
    }

    public void printFibonacci(int n) {

        System.out.println("Array Fibonacci Series:");

        int[] array = fibonacciArray(n);
        System.out.println(Arrays.toString(array));

    }
}
