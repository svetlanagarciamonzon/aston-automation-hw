package org.example;

import java.util.Arrays;
import java.util.Random;


public class Lesson2 {
    public static void main(String[] args) {
        // --- Задания 1–4: вывод в консоль ---
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumbers();

        // --- Задания 5–9: методы с параметрами и возвратом значений ---
        System.out.println(checkSumFrom10To20(0, 10));
        checkNumber(0);
        System.out.println(isNegative(-170));
        printString("Hola", 5);
        System.out.println(isLeap(2061));

        // --- Задание 10: метод с массивом из 0 и 1, инверсия ---
        invertArray(10);

        // --- Задание 11: метод с массивом длиной 100 ---
        fillArray100();

        // --- Задание 12: метод с массивом [ 1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1 ] ---
        multiplyArray6();

        // --- Задание 13: метод с квадратным двумерныим целочисленным массивом ---
        dimArray(5);
        // --- Задание 14: вывод массива через метод и заданные параметры ---
        System.out.println(Arrays.toString(createArray(6, 8)));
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

    public static void invertArray(int len) {
        int[] mas = new int[len];
        for (int i = 0; i < mas.length; i++) {
            mas[i] = (int) (Math.random() * 2);
        }
        System.out.println(Arrays.toString(mas));

        for (int i = 0; i < mas.length; i++) {
            mas[i] = mas[i] == 0 ? 1 : 0;
        }
        System.out.println(Arrays.toString(mas));
    }

    public static void fillArray100() {
        int[] array = new int[100];
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
        }
        System.out.println(Arrays.toString(array));
    }

    public static void multiplyArray6() {
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] *= 2;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void dimArray(int len) {
        int[][] dimarr = new int[len][len];
        Random rand = new Random();

        for (int i = 0; i < dimarr.length; i++) {
            for (int j = 0; j < dimarr[i].length; j++) {
                dimarr[i][j] = rand.nextInt(10);
            }
        }
        System.out.println(Arrays.deepToString(dimarr));

        for (int i = 0; i < dimarr.length; i++) {
            for (int j = 0; j < dimarr[i].length; j++) {
                if (i == j || j == dimarr[i].length - 1 - i) {
                    dimarr[i][j] = 1;
                }
            }
        }
        System.out.println(Arrays.deepToString(dimarr));
    }

    public static int[] createArray(int len, int initialValue) {
        int[] mass = new int[len];
        Arrays.fill(mass, initialValue);
        return mass;
    }

}


