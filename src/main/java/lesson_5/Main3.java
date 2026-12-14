package lesson_5;

public class Main3 {
    public static void main(String[] args) {
        String[][] good = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        String[][] badSize = {
                {"1", "2", "3"},
                {"4", "5", "6"}
        };

        String[][] badData = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "десять", "11", "12"},
                {"13", "14", "15", "16"}
        };

        testArray("Хороший массив", good);
        testArray("Неверный размер", badSize);
        testArray("Неверные данные", badData);

        System.out.println("=== Демо ArrayIndexOutOfBoundsException ===");
        int[] numbers = {10, 20, 30};
        try {
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поймали: " + e.getMessage());
        }
    }

    public static void testArray(String label, String[][] arr) {
        System.out.println("=== " + label + " ===");
        try {
            int sum = sumArray(arr);
            System.out.println("Сумма: " + sum);
        } catch (MyArraySizeException e) {
            System.out.println("Ошибка размера: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("Ошибка данных: " + e.getMessage());
        }
        System.out.println();
    }

    public static int sumArray(String[][] arr)
            throws MyArraySizeException, MyArrayDataException {

        if (arr.length != 4) {
            throw new MyArraySizeException(
                    "Массив должен быть 4x4, а получили строк: " + arr.length);
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length != 4) {
                throw new MyArraySizeException(
                        "Массив должен быть 4x4, а строка " + i
                                + " имеет длину " + arr[i].length);
            }
        }

        int sum = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                try {
                    sum += Integer.parseInt(arr[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(
                            "Неверные данные в ячейке [" + i + "][" + j + "]: \""
                                    + arr[i][j] + "\"");
                }
            }
        }
        return sum;
    }
}
