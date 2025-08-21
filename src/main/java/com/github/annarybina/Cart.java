package com.github.annarybina;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private final Map<Long, Integer> items = new HashMap<>();

    // SRP - этот класс отвечает только за корзину
    public void addItem(long productId, int quantity) {
        items.put(productId, items.getOrDefault(productId, 0) + quantity);
    }

    public Map<Long, Integer> getItems() {
        return new HashMap<>(items);
    }

    public void clear() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
