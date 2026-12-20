package org.example.lesson_4.shapes;

public interface Shape {
    double calculateArea();

    double calculatePerimeter();

    String getFillColor();

    String getBorderColor();

    default double calculatePerimeter(double... sides) {
        double sum = 0;
        for (double side : sides) {
            sum += side;
        }
        return sum;
    }

    default void printInfo() {
        System.out.println("The area is " + calculateArea());
        System.out.println("The perimeter is " + calculatePerimeter());
        System.out.println("The color of shape filling is " + getFillColor());
        System.out.println("The color of shape borders is " + getBorderColor());
        System.out.println();
    }
}
