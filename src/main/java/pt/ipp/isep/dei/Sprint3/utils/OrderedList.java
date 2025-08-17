package pt.ipp.isep.dei.Sprint3.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrderedList<T extends Comparable<T>> {
    List<T> list;

    public OrderedList() {
        list = new ArrayList<>();
    }

    public boolean add(T t) {
        return list.add(t);
    }

    public int size() {
        return list.size();
    }

    public T getNext() {
        Collections.sort(list);
        return list.get(0);
    }

    public boolean removeNext() {
        Collections.sort(list);
        try {
            list.remove(0);
            return true;
        } catch(Exception e) {
            return false;
        }
    }

    public T getAndRemoveNext() {
        T element = this.getNext();
        this.removeNext();
        return element;
    }
}
