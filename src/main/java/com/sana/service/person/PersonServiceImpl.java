package com.sana.service.person;
import com.sana.model.person.Person;

import java.util.*;

public class PersonServiceImpl implements PersonService {

    private final Scanner scanner = new Scanner(System.in);
    private final List<Person> personList = new ArrayList<>();

    public PersonServiceImpl(int n) {
        for (int i = 0; i < n; i++) {
            personList.add(new Person());
        }
    }

    public Integer fetchInt (){
        return scanner.nextInt();
    }

    public String fetchString (){
        return scanner.next();
    }

    @Override
    public void captureName() {

        for (int i = 0; i < personList.size(); i++) {
            System.out.print("Enter name " + (i + 1) + ": ");

            Person person = personList.get(i);
            person.captureName(fetchString());
        }
    }

    @Override
    public void captureAge() {

        for (int i = 0; i < personList.size(); i++) {
            System.out.print("Enter age " + (i + 1) + ": ");

            Person person = personList.get(i);
            person.captureAge(fetchInt());
        }
    }

    @Override
    public void printInfo() {

        System.out.println("Person List Information: ");

        int index = 1;
        for (Person person : personList) {
            System.out.print("Person " + index + ": ");
            System.out.println(person.fetchInfo());

            index++;
        }
    }
}
