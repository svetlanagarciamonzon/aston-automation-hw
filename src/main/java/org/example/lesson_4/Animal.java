package org.example.lesson_4;

public abstract class Animal {
    String name;
    static int countAnimal;
    public Animal(String name){
        this.name = name;
        countAnimal++;
    }

    public void run (int length){
    }
    public void swim (int length){
    }

}


