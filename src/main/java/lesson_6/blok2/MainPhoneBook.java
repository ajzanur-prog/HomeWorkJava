package lesson_6.blok2;

public class MainPhoneBook {
    public static void main(String[] args) {
        PhoneBook book = new PhoneBook();

        book.add("Иванов", "+7-912-345-67-89");
        book.add("Петров", "+7-912-345-67-88");
        book.add("Иванов", "+7-912-345-67-87");
        book.add("Сидоров", "+7-912-345-67-86");

        printResult(book, "Иванов");
        printResult(book, "Петров");
        printResult(book, "Смирнов");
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