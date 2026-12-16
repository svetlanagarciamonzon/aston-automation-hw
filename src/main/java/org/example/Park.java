package org.example;

public class Park {
    String nameOfPark;
    String city;
    int attractionsCount;
    double priceOfEntrance;
    boolean isOpen;

    public Park(String nameOfPark, String city, double priceOfEntrance, boolean isOpen) {
        this.nameOfPark = nameOfPark;
        this.city = city;
        this.priceOfEntrance = priceOfEntrance;
        this.isOpen = isOpen;
    }

    public void infoPark() {
        System.out.println("Name: " + this.nameOfPark +
                ", city: " + this.city +
                ", entrance: " + this.priceOfEntrance +
                ", number of attractions: " + this.attractionsCount +
                ", status: " + this.isOpen);
    }

    public class Attraction {
        String name;
        String schedule;
        int duration;
        double price;

        public Attraction(String name, String schedule, int duration, double price) {
            this.name = name;
            this.schedule = schedule;
            this.duration = duration;
            this.price = price;
            attractionsCount++;
        }

        public void infoAttraction() {
            System.out.println("Name: " + this.name +
                    ", working hours: " + this.schedule +
                    ", duration of attraction: " + this.duration +
                    ", price: " + this.price);
        }
    }
}
