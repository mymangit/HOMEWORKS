package kz.kaznu.muratTree;

import java.util.List;

public interface SearchTree<T> {
    /**
     * @param element to find
     * @return element if exists, otherwise - null
     */
    T find(T element);
    List<T> getSortedList();
    void add(T element);
}
