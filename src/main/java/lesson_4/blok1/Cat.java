package lesson_4.blok1;

public class Cat extends Animal {
    private static int catCount = 0;

    private boolean isSatiety = false;

    private int appetite;

    public Cat(String name, int appetite){
        super(name);

        if (appetite <=0){
            System.out.println("Аппетит не может быть отрицательным");
        }
        this.appetite = appetite;
        catCount++;
    }

    @Override
    public void run(int distance) {
        if (distance < 0){
            System.out.println("Не может быть отрицательным расстояние");
        } else if (distance <= 200){
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м.");
        }

    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать.");
    }



    public void eat(Bowl bowl){
        if (isSatiety){
            System.out.println("Уже сытый");
            return;
        }

        if (bowl.decreaseFood(appetite)){
            isSatiety = true;
            System.out.println(name + " покушал и сытый.");
        } else {
            System.out.println(name + " не покушал! Не хватает еды.");
        }
    }

    public boolean isSatiety() {
        return isSatiety;
    }

    public static int getCatCount(){
        return catCount;
    }

}
