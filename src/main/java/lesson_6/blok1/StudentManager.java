package lesson_6.blok1;

import java.util.*;

public class StudentManager {

    public static void removeLowPerformers(Set<Student> students) {
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.getAverageGrade() < 3) {
                it.remove();
            }
        }
    }

    public static void promoteStudents(Set<Student> students) {
        for (Student s : students) {
            if (s.getAverageGrade() >= 3) {
                s.setCourse(s.getCourse() + 1);
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        System.out.println("Студенты " + course + " курса:");
        for (Student s : students) {
            if (s.getCourse() == course) {
                System.out.println(" - " + s.getName());
            }
        }
    }
}