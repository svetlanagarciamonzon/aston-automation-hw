package org.example.lesson_4.shapes;

public class Rectangle implements Shape {
    String fillColor;
    String borderColor;
    double a, b;

    public Rectangle(String fillColor, String borderColor, double a, double b) {
        this.fillColor = fillColor;
        this.borderColor = borderColor;
        this.a = a;
        this.b = b;
    }

    @Override
    public double calculateArea() {
        return a * b;
    }

    @Override
    public double calculatePerimeter() {
        return calculatePerimeter(a, b, a, b);
    }

    @Override
    public String getFillColor() {
        return fillColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }
}
