package lesson_4.blok1;

public class Main {

    public static void main(String[] args) {

        Dog dogBobik = new Dog("Бобик");
        Dog dogKarat = new Dog("Карат");

        Cat catBulka = new Cat("Булка", 10);
        Cat catBarsik = new Cat("Барсик", 20);
        Cat catMurzik = new Cat("Мурзик", 15);

        System.out.println("Проверяем животных:");

        dogBobik.run(130);
        dogKarat.run(610);
        dogBobik.swim(9);
        dogKarat.swim(15);

        catBulka.run(110);
        catBarsik.run(210);
        catMurzik.run(15);
        catMurzik.swim(10);

        System.out.println("Считаем животных: ");
        System.out.println("Всего животных:" + Animal.getAnimalCount());
        System.out.println("Собак: " + Dog.getDogCount());
        System.out.println("Котов: " + Cat.getCatCount());

        System.out.println("Кормим котов: ");

        Bowl bowl = new Bowl(30);

        Cat[] cats = {catBulka, catBarsik, catMurzik};

        for (Cat cat : cats){
            cat.eat(bowl);
        }

        System.out.println("Состояние котов: ");

        for (Cat cat : cats){
            System.out.println("Кот сыт: " + cat.isSatiety());
        }

        System.out.println("Осталось еды: " + bowl.getFood());

        System.out.println("Добавляем еду для  котов: ");

        bowl.addFood(40);

        for (Cat cat : cats){
            cat.eat(bowl);
        }

        System.out.println("ИТОГ: " );

        for (Cat cat : cats){
            System.out.println("Кот сыт: " + cat.isSatiety());
        }

        System.out.println("Осталось еды: " + bowl.getFood());
    }
}
