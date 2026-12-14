package lesson_6.blok2;

public class MainPhoneBook {
    public static void main(String[] args) {
        PhoneBook book = new PhoneBook();

        book.add("Иванов", "+7-900-111-11-11");
        book.add("Петров", "+7-900-222-22-22");
        book.add("Иванов", "+7-900-333-33-33");
        book.add("Сидоров", "+7-900-444-44-44");

        printResult(book, "Иванов");
        printResult(book, "Петров");
        printResult(book, "Смирнов"); // нет такого
    }

    static void printResult(PhoneBook book, String surname) {
        var phones = book.get(surname);
        if (phones.isEmpty()) {
            System.out.println(surname + ": записей не найдено");
        } else {
            System.out.println(surname + ": " + phones);
        }
    }
}
