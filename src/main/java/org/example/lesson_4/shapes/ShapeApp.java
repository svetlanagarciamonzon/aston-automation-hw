package org.example.lesson_4.shapes;

public class ShapeApp {
    public static void main(String[] args) {
        Shape circle = new Circle("green", "black", 5.0);
        Shape triangle = new Triangle("white", "blue", 3.0, 4.0, 5.0, 4.0);
        Shape rectangle = new Rectangle("yellow", "grey", 6.0, 1.7);
        Shape[] shapes = {circle, triangle, rectangle};
        for (Shape s : shapes) {
            s.printInfo();
        }

    }

}
