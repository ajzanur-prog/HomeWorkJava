package lesson_4.blok2;

    public interface Shape {

        String getFillColor();
        String getBorderColor();

        double getArea();
        double getPerimeter();

        default void printInfo() {
            System.out.println("----- " + getClass().getSimpleName() + " -----");
            System.out.printf("Периметр:      %.2f%n", getPerimeter());
            System.out.printf("Площадь:       %.2f%n", getArea());
            System.out.println("Цвет заливки:  " + getFillColor());
            System.out.println("Цвет границы:  " + getBorderColor());
        }
    }

