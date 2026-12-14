package org.example;

import java.util.Arrays;


public class Lesson2 {
    public static void main(String[] args) {
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumbers();
        System.out.println(checkSumFrom10To20(0, 10));
        checkNumber(0);
        System.out.println(isNegative(-170));
        printString("Hola", 5);
        System.out.println(isLeap(2061));

        int[] mas = new int[10];
        for (int i = 0; i < mas.length; i++) {
            mas[i] = (int) (Math.random() * 2);
        }
        System.out.println(Arrays.toString(mas));

        for (int i = 0; i < mas.length; i++) {
            switch (mas[i]) {
                case 0:
                    mas[i] = 1;
                    break;
                case 1:
                    mas[i] = 0;
                    break;
            }
        }
        System.out.println(Arrays.toString(mas));
    }

    public static void printThreeWords() {
        System.out.println("Orange\nBanana\nApple");
    }

    public static void checkSumSign() {
        int a = 5;
        int b = -17;
        if (a + b >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    public static void printColor() {
        int value = 101;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value > 0 && value <= 100) {
            System.out.println("Желтый");
        } else System.out.println("Зеленый");
    }

    public static void compareNumbers() {
        int a = 0;
        int b = 0;
        if (a >= b) {
            System.out.println("a >= b");
        } else System.out.println("a < b");
    }

    public static boolean checkSumFrom10To20(int a, int b) {
        return a + b >= 10 && a + b <= 20;
    }

    public static void checkNumber(int number) {
        if (number >= 0) {
            System.out.println("Число " + number + " положительное");
        } else System.out.println("Число " + number + " отрицательное");
    }

    public static boolean isNegative(int number) {
        return number < 0;
    }

    public static void printString(String line, int num) {
        for (int i = 0; i < num; i++) {
            System.out.println(line);
        }
    }

    public static boolean isLeap(int year) {
        return year % 4 == 0 && year % 100 != 0 || year % 400 == 0;
    }

}


