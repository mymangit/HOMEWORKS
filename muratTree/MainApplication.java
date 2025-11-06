package kz.kaznu.muratTree;

import java.util.List;

public class MainApplication {
    public static void main(String[] args){
        List<Integer> list = List.of(15, 20, 35, 5 , 0, 10, 60, 45);
        SearchTree<Integer> tree = new BinarySearchTree<>();

        tree.getSortedList();
        for (int i : list) {
            tree.add(i);
        }
        tree.find(5);
        tree.find(0);
        tree.find(25);
        System.out.println(tree.getSortedList());

        tree.add(3);
        tree.add(100);
        System.out.println(tree.getSortedList());
        tree.add(20);
    }
}
