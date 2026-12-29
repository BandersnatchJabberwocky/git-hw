package main.java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ShoppingList {

    private final List<String> items = new ArrayList<>();

    public void add(String item) {
        if (item == null || item.isBlank()) {
            throw new IllegalArgumentException("Товар не может быть пустым");
        }
        items.add(item.trim());
    }

    public void print() {
        if (items.isEmpty()) {
            System.out.println("Список пуст");
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, items.get(i));
        }
    }

    /**
     * Удаляет все вхождения заданного элемента.
     *
     * @return количество удалённых вхождений
     */
    public int removeAll(String target) {
        int removed = 0;
        Iterator<String> it = items.iterator();
        while (it.hasNext()) {
            if (it.next().equals(target)) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }
}
