package lesson_5;

public class MyArrayDataException extends Exception {

    public MyArrayDataException(int row, int col, String value) {
            super("Неверные данные в ячейке [" + row + "][" + col + "]: " + value);
        }
    }