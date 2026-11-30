package lesson_4.blok1;

public class Bowl {
    private int food;

    public Bowl(int food){
        if (food < 0){
            System.out.println("Количество еды не может быть отрицательным");
        }

        this.food = food;
    }

    public boolean decreaseFood(int amount){
        if (amount <= 0){
            return false;
        }

        if (food >= amount){
            food -= amount;
            return true;
        }

        return false;
    }

    public void addFood(int amount){
        if (amount > 0){
            food += amount;
            System.out.println("Добавлено еды: " + amount);
        } else {
            System.out.println("Количество еды должно быть больше нуля");
        }
    }

    public  int getFood(){
        return food;
    }

}
