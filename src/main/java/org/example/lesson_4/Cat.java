package org.example.lesson_4;

public class Cat extends Animal {
    static int countCats;

    public Cat(String name) {
        super(name);
        countCats++;
    }

    @Override
    public void run(int length) {
        if (length < 0) {
            System.out.println("Incorrect data input");
        } else if (length <= 200) {
            System.out.println(name + " run " + length + " m.");
        } else System.out.println("Cats can't run " + length + " m. Max is 200 m. ");
    }

    @Override
    public void swim(int length) {
        if (length < 0) {
            System.out.println("Incorrect data input");
        } else {
            System.out.println("Cats cannot swim");
        }
    }
}
