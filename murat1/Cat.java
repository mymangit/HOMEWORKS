package kz.kaznu.murat1;

public class Cat {
    private String name;
    private int appetite;
    private boolean full;
    public Cat(String name, int appetite) {
        this.name = name;
        this.appetite = appetite;
        full = false;
    }

    public String getName() {
        return name;
    }

    public int Appetite() {
        return appetite;
    }

    public void makeFull(boolean full) {
        this.full = full;
    }

    public boolean Full() {
        return full;
    }
}
