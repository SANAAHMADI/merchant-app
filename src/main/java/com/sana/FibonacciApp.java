import com.sana.service.fibonacci.FibonacciArrayListService;
import com.sana.service.fibonacci.FibonacciArrayService;
import com.sana.service.fibonacci.FibonacciLinkedListService;
import com.sana.service.fibonacci.FibonacciService;

import java.util.Scanner;

void main (String[] args){

    Scanner scanner = new Scanner(System.in);
    FibonacciService fibonacciLinkedListService = new FibonacciLinkedListService();
    FibonacciService fibonacciArrayListService = new FibonacciArrayListService();
    FibonacciService fibonacciArrayService = new FibonacciArrayService();

    System.out.print("Enter a number: ");
    int n = scanner.nextInt();
    fibonacciArrayListService.printFibonacci(n);
    fibonacciLinkedListService.printFibonacci(n);
    fibonacciArrayService.printFibonacci(n);

    scanner.close();

    }

