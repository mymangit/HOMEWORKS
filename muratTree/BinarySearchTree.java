package kz.kaznu.muratTree;

import java.util.LinkedList;
import java.util.List;

public class BinarySearchTree<T extends Comparable<T>> implements SearchTree<T> {
    private Root<T> root;

    private static class Root<T> {
        T value;
        Root<T> left;
        Root<T> right;
    }

    @Override

    public void add(T element) {
        root = insert(root, element);
    }

    public T find(T element) {
        Root<T> found = find(root, element);
        if(found == null)
            return null;
        else
            return found.value;
    }

    public List<T> getSortedList() {
        List<T> sortedList = new LinkedList<>();
        return getSortedList(root, sortedList);
    }

    private Root<T> insert(Root<T> root, T element) {
        if (root == null) {
            Root<T> newRoot = new Root<>();
            newRoot.value = element;
            System.out.println("The element " + element + " is inserted in the Tree.");
            return newRoot;
        }

        if (element.compareTo(root.value) < 0)
            root.left = insert(root.left, element);
        else if (element.compareTo(root.value) > 0)
            root.right = insert(root.right, element);
        else {
            System.out.println("The element " + element + " had been already inserted in the Tree.");
        }
        return root;
    }

    private Root<T> find(Root<T> root, T element) {
        if (root == null) {
            System.out.println("There is no element " + element + " in the Tree.");
            return null;
        }

        if (element.compareTo(root.value) < 0)
            return find(root.left, element);
        else if (element.compareTo(root.value) > 0)
            return find(root.right, element);
        else
            System.out.println("The element " + root.value + " is in the Tree.");
            return root;
    }

    private List<T> getSortedList(Root<T> root, List<T> list) {
        if (root == null)
            return list;
        else {
            getSortedList(root.left, list);
            list.add(root.value);
            getSortedList(root.right, list);
        }
        return list;
    }
}
