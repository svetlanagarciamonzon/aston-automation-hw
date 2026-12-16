package org.example;

public class Product {

    String name;
    String date;
    String company;
    String country;
    double price;
    boolean isReserved;

    public Product(String name, String date, String company, String country, double price, boolean isReserved) {
        this.name = name;
        this.date = date;
        this.company = company;
        this.country = country;
        this.price = price;
        this.isReserved = isReserved;
    }

    public void printInfo() {
        System.out.println("Name of product: " + this.name + " , production date: " + this.date + " , manufacturer: " + this.company + " , country of origin: " + this.country + " , price of product: " + this.price + " $ , the status of the reservation: " + this.isReserved);
    }

}
