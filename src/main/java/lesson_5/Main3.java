package lesson_5;

public class Main3 {
    public static int sumArray(String[][] array) throws MyArraySizeException, MyArrayDataException {

        if (array == null || array.length != 4) {
            throw new MyArraySizeException("Массив должен быть размером 4x4 (строк: "
                    + (array == null ? "0" : array.length) + ")");
        }
        for (int i = 0; i < 4; i++) {
            if (array[i] == null || array[i].length != 4) {
                throw new MyArraySizeException("Строка " + i + " должна иметь длину 4");
            }
        }

        int sum = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                String value = array[i][j];
                int number;
                try {
                    number = Integer.parseInt(value);
                } catch (NumberFormatException e) {

                    throw new MyArrayDataException(i, j, value);
                }
                sum += number;
            }
        }
        return sum;
    }

    public static void main(String[] args) {

        String[][] good = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        String[][] badData = {
                {"1", "2", "3", "4"},
                {"5", "X", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        String[][] badSize = {
                {"1", "2", "3"},
                {"4", "5", "6"}
        };

        runDemo("Корректный массив", good);
        runDemo("Массив с неверными данными", badData);
        runDemo("Массив неверного размера", badSize);
    }

    private static void runDemo(String title, String[][] array) {
        System.out.println("=== " + title + " ===");
        try {
            int result = sumArray(array);
            System.out.println("Сумма: " + result);
        } catch (MyArraySizeException e) {
            System.out.println("Ошибка размера: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("Ошибка данных: " + e.getMessage());
        }
        System.out.println();
    }

    private static void demoIndexOutOfBounds() {
        int[] numbers = {10, 20, 30};   // индексы: 0, 1, 2
        try {

            int x = numbers[5];
            System.out.println("Значение: " + x);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поймано исключение: " + e.getClass().getSimpleName());
            System.out.println("Сообщение: " + e.getMessage());
        }
    }
}
