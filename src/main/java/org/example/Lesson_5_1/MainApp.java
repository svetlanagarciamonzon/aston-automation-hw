package org.example.Lesson_5_1;

import java.util.Random;

//Реализация 3 и 4 заданий
public class MainApp {
    public static void main(String[] args) {
        ArrayProcessor processor = new ArrayProcessor();
        String[][] mas = new String[4][4];
        Random rand = new Random();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                mas[i][j] = String.valueOf(rand.nextInt(100));
            }
        }
        mas[0][3] = "letter";

        String[][] mas2 = new String[4][2];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 2; j++) {
                mas2[i][j] = String.valueOf(rand.nextInt(100));
            }
        }

        try {
            int sum = processor.arraySum(mas);
            System.out.println("The sum is " + sum);
        } catch (MyArrayDataException e) {
            System.out.println("The error of data type. " + e.getMessage());
        } catch (MyArraySizeException e) {
            System.out.println("The error of size. " + e.getMessage());
        }

        try {
            int sum2 = processor.arraySum(mas2);
            System.out.println("The sum is " + sum2);
        } catch (MyArraySizeException e) {
            System.out.println("The error of size. " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("The error of data type. " + e.getMessage());
        }

        try {
            System.out.println(mas2[0][3]);
            System.out.println("The command will never print because this cell doesn't exist");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("The error of out-of-bounds. " + e.getMessage());
        }
    }
}
