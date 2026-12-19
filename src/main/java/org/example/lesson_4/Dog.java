package org.example.lesson_4;


public class Dog extends Animal {
    static int countDogs;

    public Dog(String name) {
        super(name);
        countDogs++;
    }

    @Override
    public void run(int length) {
        if (length < 0) {
            System.out.println("Incorrect data input");
        } else if (length <= 500) {
            System.out.println(name + " run " + length + " m.");
        } else System.out.println("Dogs can't run " + length + " m. Max is 500 m. ");
    }

    @Override
    public void swim(int length) {
        if (length < 0) {
            System.out.println("Incorrect data input");
        } else if (length <= 10) {
            System.out.println(name + " swam " + length + " m.");
        } else System.out.println("Dogs can't swim " + length + " m. Max is 10 m. ");
    }
}