package org.example.lesson_4;


public class AnimalApp {
    public static void main(String[] args) {

        Animal cat = new Cat("Martik");
        Animal dog = new Dog("Boss");

        dog.run(500);
        cat.run(100);
        dog.swim(15);
        cat.swim(0);

        System.out.println("Animals: " + Animal.countAnimal +
                " , cats: " + Cat.countCats +
                " , dogs: " + Dog.countDogs);
    }
}
