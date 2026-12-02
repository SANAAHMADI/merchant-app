import com.sana.service.person.PersonServiceImpl;
import com.sana.service.person.PersonService;

import java.util.Scanner;

void main (){

    System.out.print("Enter a number: ");

    Scanner scanner = new Scanner(System.in);
    int n = scanner.nextInt();

    PersonService personService = new PersonServiceImpl(n);

    personService.captureName();
    personService.captureAge();
    personService.printInfo();

}