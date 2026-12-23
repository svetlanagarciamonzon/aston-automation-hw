package org.example.Lesson_5_1;

//Реализация 1 и 2 заданий
public class ArrayProcessor {
    public int arraySum(String[][] mas) throws MyArraySizeException, MyArrayDataException {
        if (mas.length != 4 || mas[0].length != 4) {
            throw new MyArraySizeException("The array is not 4x4");
        }
        int sum = 0;
        for (int i = 0; i < mas.length; i++) {
            for (int j = 0; j < mas[i].length; j++) {
                try {
                    sum += Integer.parseInt(mas[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException("The data type in the cell [ " + i + " ] [ " + j + "] is incorrect: " + mas[i][j],
                            i, j);
                }
            }
        }
        return sum;
    }
}
