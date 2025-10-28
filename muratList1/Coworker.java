package kz.kaznu.muratList1;

import java.util.ArrayList;

public class Coworker {
    private String name;
    private int age;

    public Coworker(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String infoNames() {
        return name;
    }

    public int infoAges() {
        return age;
    }
}
