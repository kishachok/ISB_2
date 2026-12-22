package ru.edu.pr06;

import java.util.*;

public class Warehouse {
    private static final int MAX_ISSUE = 35;
    private final Map<String,StockItem> items = new LinkedHashMap<>();
    private final List<StockMovement> movements = new ArrayList<>();

    public void addItem(StockItem item) {
        if (item == null || items.putIfAbsent(item.getCode(), item.copy()) != null)
            throw new IllegalArgumentException("Пустая карточка или повтор кода");
    }

    private StockItem find(String code) {
        StockItem item = items.get(code);
        if (item == null) throw new IllegalArgumentException("Код не найден");
        return item;
    }

    public void receive(String code, int q) {
        find(code).increase(q);
        movements.add(new StockMovement(code, MovementType.RECEIVE, q));
    }

    public void issue(String code, int q) {
        StockItem item = find(code);
        if (q > MAX_ISSUE) throw new IllegalArgumentException("Лимит выдачи " + MAX_ISSUE);
        item.decrease(q);
        movements.add(new StockMovement(code, MovementType.ISSUE, q));
    }

    public List<StockItem> findByCategory(Category c) {
        List<StockItem> result = new ArrayList<>();
        for (StockItem item : items.values())
            if (item.getCategory() == c) result.add(item.copy());
        return result;
    }

    public Map<Category,Integer> totalsByCategory() {
        Map<Category,Integer> result = new EnumMap<>(Category.class);
        for (StockItem item : items.values())
            result.merge(item.getCategory(), item.getQuantity(), Math::addExact);
        return result;
    }

    public Set<Category> categories() {
        Set<Category> result = EnumSet.noneOf(Category.class);
        for (StockItem item : items.values()) result.add(item.getCategory());
        return result;
    }
    public List<StockMovement> history() { return List.copyOf(movements); }
}
