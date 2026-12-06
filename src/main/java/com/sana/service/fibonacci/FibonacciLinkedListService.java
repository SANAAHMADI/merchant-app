package com.sana.service.fibonacci;

import com.sana.exception.fibonacci.FibonacciExceptionHandler;

import java.util.LinkedList;

public class FibonacciLinkedListService implements FibonacciService {

    private final FibonacciExceptionHandler exceptionHandler;

    public FibonacciLinkedListService(FibonacciExceptionHandler exceptionHandler) {
        this.exceptionHandler = exceptionHandler;
    }

    public LinkedList<Integer> fibonacciLinkedList(int n) {

        exceptionHandler.validateInput(n);

        LinkedList<Integer> fibLinkedListNum = new LinkedList<>();

        int x = 0;
        int y = 1;

        for (int i = 0; i < n; i++) {

            fibLinkedListNum.add(x);

            int next = x + y;
            x = y;
            y = next;

        }

        return fibLinkedListNum;
    }

    public void printFibonacci(int n) {

        System.out.println("Linked List Fibonacci Series:");

        LinkedList<Integer> linkedList = fibonacciLinkedList(n);
        System.out.println(linkedList);

    }
}
