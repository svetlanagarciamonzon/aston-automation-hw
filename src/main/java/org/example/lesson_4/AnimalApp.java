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

        Cat[] massCat = {new Cat("Barsik"), new Cat("Simba"), new Cat("Miayo"), new Cat("Kisylya")};
        Bowl bowl = new Bowl(30);

        for (Cat kis : massCat) {
            kis.eat(bowl, 10);
            kis.catFed();
        }

        bowl.addFood(10);

        for (Cat kis : massCat) {
            if (!kis.isWellFed()) {
                kis.eat(bowl, 10);
                kis.catFed();
            }
        }
        massCat[1].eat(bowl, 5);

        System.out.println("Animals: " + Animal.countAnimal +
                " , cats: " + Cat.countCats +
                " , dogs: " + Dog.countDogs);
    }
}
