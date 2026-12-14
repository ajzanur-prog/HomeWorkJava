package lesson_6.blok1;

import java.util.*;

public class Main4 {
    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();

        students.add(new Student("Иван",   "A-1", 1, Map.of("Математика", 5, "Физика", 4)));
        students.add(new Student("Петр",   "A-1", 1, Map.of("Математика", 2, "Физика", 3)));
        students.add(new Student("Анна",   "B-2", 2, Map.of("Математика", 4, "Физика", 5)));
        students.add(new Student("Ольга",  "B-2", 2, Map.of("Математика", 3, "Физика", 3)));
        students.add(new Student("Сергей", "C-3", 3, Map.of("Математика", 1, "Физика", 2)));

        System.out.println("=== Исходный список ===");
        students.forEach(System.out::println);

        System.out.println("\n=== Удаляем средний балл < 3 ===");
        StudentManager.removeLowPerformers(students);
        students.forEach(System.out::println);

        System.out.println("\n=== Переводим на следующий курс (ср. балл >= 3) ===");
        StudentManager.promoteStudents(students);
        students.forEach(System.out::println);

        System.out.println();
        StudentManager.printStudents(students, 2); // кто теперь на 2 курсе
    }
}