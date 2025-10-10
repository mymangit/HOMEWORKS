package kz.kaznu.murat1;

public class MainApplication {
    public static void main(String[] args){
        Plate plate = new Plate(33);
        Cat[] cats = {
            new Cat("Tom", 6),
            new Cat("Mika", 10),
            new Cat("Machoni", 8),
            new Cat("Jerry", 9),
            new Cat("Xesus", 7)
        };

        for (Cat cat : cats) plate.eat(cat);
        for (Cat cat : cats) System.out.printf("%s is %s.%n", cat.getName(), cat.Full()? "full" : "starving");
    }
}
