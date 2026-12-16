package org.example;

public class Lesson3 {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("DeLonghi Magnifica S", "15.03.2025", "DeLonghi S.p.A.", "Italy", 42990.99, false);
        productsArray[1] = new Product("Samsung Galaxy S25 Ultra", "01.02.2025", "Samsung Corp.", "Korea", 119990.00, true);
        productsArray[2] = new Product("Nike Air Max 90", "20.09.2024", "Nike Inc.", "Vietnam", 12990.50, false);
        productsArray[3] = new Product("MacBook Air 13 M2", "10.11.2024", "Apple Inc.", "USA", 89999.90, true);
        productsArray[4] = new Product("KitchenAid KKE1220", "05.07.2025", "KitchenAid", "China", 15990.00, false);
        for (Product p : productsArray) {
            p.printInfo();
        }

        Park dreamIsland = new Park("Dream Island", "Moscow", 1500.0, true);
        Park.Attraction rollerCoaster = dreamIsland.new Attraction("Roller Coaster", "10:00-20:00", 5, 600.0);
        Park.Attraction ferrisWheel = dreamIsland.new Attraction("Ferris Wheel", "11:00-21:00", 15, 400.0);

        Park lunaPark = new Park("Luna Park", "St. Petersburg", 800.0, false);
        Park.Attraction flyBird = lunaPark.new Attraction("FlyBird", "12:00-18:00", 4, 300.0);

        dreamIsland.infoPark();
        lunaPark.infoPark();
        rollerCoaster.infoAttraction();
        ferrisWheel.infoAttraction();
        flyBird.infoAttraction();


    }


}
