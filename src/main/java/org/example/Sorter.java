package org.example;

import java.util.Comparator;

public class Sorter {

    // Insertion sort: move each item left until it's in the right place
    public static <T> void sort(MyList<T> list, Comparator<T> order) {
        Object[] items = new Object[list.size()];
        int count = 0;
        for (T item : list) {
            int i = count++;
            while (i > 0 && order.compare((T) items[i - 1], item) > 0) {
                items[i] = items[i - 1];
                i--;
            }
            items[i] = item;
        }
        list.clear();
        for (Object item : items) {
            list.add((T) item);
        }
    }
}