package com.sana.service.fibonacci;

import java.util.ArrayList;

public class FibonacciArrayListService implements FibonacciService {

    public ArrayList<Integer> fibonacciArrayList(int n) {

        ArrayList<Integer> fibArrayListNum = new ArrayList<>();

        int x = 0;
        int y = 1;

        for (int i = 0; i < n; i++) {

            fibArrayListNum.add(x);

            int next = x + y;
            x = y;
            y = next;

        }

        return fibArrayListNum;
    }

    public void printFibonacci(int n){

        System.out.println("Array List Fibonacci Series:");

        ArrayList<Integer> arrayList = fibonacciArrayList(n);
        System.out.println(arrayList);;

    }
}
