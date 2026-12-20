package org.example.lesson_4.shapes;

public class Circle implements Shape {
    String fillColor;
    String borderColor;
    double r;

    public Circle(String fillColor, String borderColor, double r) {
        this.fillColor = fillColor;
        this.borderColor = borderColor;
        this.r = r;
    }

    @Override
    public double calculateArea() {
        return Math.pow(r, 2) * Math.PI;
    }

    // у окружности нет сторон, базовый метод calculatePerimeter c varargs неприменим
    @Override
    public double calculatePerimeter() {
        return 2 * r * Math.PI;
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
