import com.sana.service.fibonacci.FibonacciArrayListService;
import com.sana.service.fibonacci.FibonacciArrayService;
import com.sana.service.fibonacci.FibonacciLinkedListService;
import com.sana.service.fibonacci.FibonacciService;
import com.sana.exception.fibonacci.FibonacciExceptionHandler;

import java.util.Scanner;

void main (){

    Scanner scanner = new Scanner(System.in);
    FibonacciExceptionHandler handler = new FibonacciExceptionHandler();
    FibonacciService fibonacciLinkedListService = new FibonacciLinkedListService(handler);
    FibonacciService fibonacciArrayListService = new FibonacciArrayListService(handler);
    FibonacciService fibonacciArrayService = new FibonacciArrayService(handler);

    System.out.print("Enter a number: ");
    int n = scanner.nextInt();
    fibonacciArrayListService.printFibonacci(n);
    fibonacciLinkedListService.printFibonacci(n);
    fibonacciArrayService.printFibonacci(n);

    scanner.close();

    }

