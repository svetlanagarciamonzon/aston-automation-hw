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

    default double calculateArea(double... sides){
        if (sides.length != 3) {
            return 0;
        }
        double p = calculatePerimeter(sides)/2;
        double p1 = 1;
        for (int i = 0; i < sides.length; i++) {
            p1 *= p - sides[i];
        }
        return Math.sqrt(p*p1);
    }

    default void printInfo() {
        System.out.println("The area is " + calculateArea());
        System.out.println("The perimeter is " + calculatePerimeter());
        System.out.println("The color of shape filling is " + getFillColor());
        System.out.println("The color of shape borders is " + getBorderColor());
        System.out.println();
    }
}
