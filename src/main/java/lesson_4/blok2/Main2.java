package lesson_4.blok2;

public class Main2 {

        public static void main(String[] args) {
            Shape circle    = new Circle(5.0, "Красный", "Чёрный");
            Shape rectangle = new Rectangle(4.0, 6.0, "Синий", "Жёлтый");
            Shape triangle  = new Triangle(3.0, 4.0, 5.0, "Зелёный", "Белый");

            Shape[] shapes = { circle, rectangle, triangle };
            for (Shape s : shapes) {
                s.printInfo();
                System.out.println();
            }
        }
    }

