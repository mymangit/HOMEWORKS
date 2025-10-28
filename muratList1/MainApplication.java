package kz.kaznu.muratList1;

import java.util.ArrayList;

public class MainApplication {
    public static void main(String[] args){
        ArrayList<Integer> array = arraylist(3, 8);
        System.out.println(array);

        int sum5 = sum5(array);
        System.out.println(sum5);

        setup(2, array);

        increase(-2, array);

        //.........................................
        // With the coworker class
        //.........................................

        ArrayList<Coworker> coworkers = new ArrayList<>();
        coworkers.add(new Coworker("Murat", 20));
        coworkers.add(new Coworker("Daniyal", 20));
        coworkers.add(new Coworker("Nursultan", 19));
        coworkers.add(new Coworker("Abai", 21));
        coworkers.add(new Coworker("Kiril", 20));
        coworkers.add(new Coworker("Yasmin", 20));
        coworkers.add(new Coworker("Mira", 23));

        ArrayList<String> names = infoNames(coworkers);
        System.out.println(names);

        ArrayList<String> ifNames = checkAge(coworkers, 21);
        System.out.println(ifNames);
        System.out.println(checkAverageAge(coworkers, 21));

        System.out.println(youngest(coworkers).infoNames());
    }

    // ................METHODS................

    public static ArrayList<Integer> arraylist(int min, int max){
        ArrayList<Integer> list = new ArrayList<Integer>();
        for (int i = min; i <= max; i++) list.add(i);
        return list;
    }

    public static int sum5(ArrayList<Integer> arraylist) {
        int sum = 0;
        for (int i : arraylist) if (i > 5) sum += i;
        return sum;
    }

    public static void setup(int number, ArrayList<Integer> arraylist) {
        arraylist.replaceAll(e -> number);
        System.out.println(arraylist);
    }

    public static void increase(int number, ArrayList<Integer> arraylist) {
        arraylist.replaceAll(e -> e + number);
        System.out.println(arraylist);
    }

    //.........................................
    // With the coworker class
    //.........................................

    public static ArrayList<String> infoNames(ArrayList<Coworker> coworkers) {
        if (coworkers.isEmpty()) {
            System.out.println("List of Coworkers is empty.");
            return null;
        }

        ArrayList<String> names = new ArrayList<>();
        for (Coworker c : coworkers) names.add(c.infoNames());
        return names;
    }

    public static ArrayList<String> checkAge(ArrayList<Coworker> coworkers, int minimalAge) {
        if (coworkers.isEmpty()) {
            System.out.println("List of Coworkers is empty.");
            return null;
        }

        ArrayList<String> names = new ArrayList<>();
        for (Coworker c : coworkers) if (c.infoAges() >= minimalAge) names.add(c.infoNames());
        return names;
    }

    public static boolean checkAverageAge(ArrayList<Coworker> coworkers, int averageAge) {
        if (coworkers.isEmpty()) {
            System.out.println("List of Coworkers is empty.");
            return false;
        }

        int sum = 0;
        for (Coworker c : coworkers) sum += c.infoAges();
        double average = (double) sum / coworkers.size();
        System.out.println(average);
        return average > averageAge;
    }

    public static Coworker youngest(ArrayList<Coworker> coworkers) {
        if (coworkers.isEmpty()) {
            System.out.println("List of Coworkers is empty.");
            return null;
        }

        int youngest = coworkers.get(0).infoAges();
        int index = 0;
        for (int i = 1; i < coworkers.size(); i++) {
            if (youngest > coworkers.get(i).infoAges()) {
                youngest = coworkers.get(i).infoAges();
                index = i;
            }
        }
        return coworkers.get(index);
    }
}
