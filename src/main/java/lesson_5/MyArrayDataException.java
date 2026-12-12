package lesson_5;

public class MyArrayDataException extends Exception {
    public final int row;
    public final int col;

    public MyArrayDataException(int row, int col, String value) {
        super("Неверные данные в ячейке [" + row + "][" + col + "]: \"" + value + "\"");
        this.row = row;
        this.col = col;
    }
}
