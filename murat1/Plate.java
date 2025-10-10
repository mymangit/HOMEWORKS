package kz.kaznu.murat1;

public class Plate {
    private int maxFoods;
    private int currentFoods;

    public Plate(int maxFoods) {
        this.maxFoods = maxFoods;
        currentFoods = maxFoods;
    }

    public Plate() {
    }

    public void addFood(int amount) {
        currentFoods += amount;
        if (currentFoods <= maxFoods) {
            System.out.printf("%d foods are added to the plate. Total amount: %d%n", amount, currentFoods);
            if (currentFoods == maxFoods) System.out.println("Plate is full");
        } else {
            System.out.printf("Plate is full. %d food remains removed%n", currentFoods - maxFoods);
            currentFoods = maxFoods;
        }
    }

    public boolean eat(Cat cat) {
        if (currentFoods >= cat.Appetite()) {
            currentFoods -= cat.Appetite();
            cat.makeFull(true);
            System.out.printf("%s has eaten foods from the plate.%n", cat.getName());
            System.out.printf("Total amount of foods left: %d.%n", currentFoods);
            return true;
        } else {
            System.out.printf("The plate doesn't have enough food for %s.%n", cat.getName());
            return false;
        }
    }
}
