package com.sana.model.person;

public class Person {
    String name;
    Integer age;

    public void captureName(String name) { this.name = name; }

    public void captureAge(Integer age) {
        this.age = age;
    }

    public String fetchInfo() {
        return this.name + "," + this.age;
    }
}
