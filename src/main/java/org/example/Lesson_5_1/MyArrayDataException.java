package org.example.Lesson_5_1;

public class MyArrayDataException extends Exception {
    private int row, column;

    public MyArrayDataException(String message, int row, int column) {
        super(message);
        this.row = row;
        this.column = column;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }
}