package ru.edu.pr06;

import java.util.*;
import java.nio.file.*;
import java.io.IOException;

public class SelfCheck {
    static void test(String name, boolean passed) {
        if (!passed) throw new AssertionError(name);
        System.out.println("PASS  " + name);
    }

    static void reject(String name, Runnable operation) {
        try {
            operation.run();
        } catch (IllegalArgumentException ex) {
            test(name, true);
            return;
        }
        throw new AssertionError(name);
    }

    public static void main(String[] args) throws IOException {
        Warehouse w = new Warehouse();
        Category c = Category.NETWORK;
        StockItem item = new StockItem("R", "Router", c, 30);
        w.addItem(item);
        reject("Дубликат кода R", () -> w.addItem(item));
        reject("Пустой код", () -> new StockItem("", "X", c, 2));
        reject("Неизвестный код", () -> w.issue("Q", 1));
        reject("Нулевой приход", () -> w.receive("R", 0));
        w.receive("R", 10);
        reject("36 при остатке 40", () -> w.issue("R", 36));
        w.issue("R", 35);
        test("40 − 35 = 5", w.totalsByCategory().get(c) == 5);
        reject("6 при остатке 5", () -> w.issue("R", 6));
        var found = w.findByCategory(c);
        found.get(0).increase(1);
        found.clear();
        test("Копия изолирована", w.totalsByCategory().get(c) == 5);
        w.issue("R", 5);
        test("Остаток 0, три движения", w.history().size() == 3 && w.totalsByCategory().get(c) == 0);
        w.addItem(new StockItem("S", "Switch", c, 2));
        test("Одна категория", w.categories().size() == 1 && w.totalsByCategory().get(c) == 2);
    }
}
