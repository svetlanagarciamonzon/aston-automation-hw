package org.example.lesson_4.shapes;

public class Triangle implements Shape {
    String fillColor;
    String borderColor;
    double a, b, c, h;

    public Triangle(String fillColor, String borderColor, double a, double b, double c, double h) {
        this.fillColor = fillColor;
        this.borderColor = borderColor;
        this.a = a;
        this.b = b;
        this.c = c;
        this.h = h;
    }

    @Override
    public double calculateArea() {
        return calculateArea(a, b, c);
    }

    @Override
    public double calculatePerimeter() {
        return calculatePerimeter(a, b, c);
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
