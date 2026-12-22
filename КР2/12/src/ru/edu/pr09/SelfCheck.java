package ru.edu.pr09;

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
        var service = new SalesAnalyticsService();
        Sale a = new Sale("A", "Lee", "X", 35);
        Sale b = new Sale("B", "Lee", "X", 165);
        Sale c = new Sale("C", "Ann", "Y", 165);
        var sales = List.of(a, b);
        test("Ровно 35 % исключено", service.countLargeSales(sales) == 1);
        test("Цикл и поток", service.countLargeLoop(sales) == service.countLargeSales(sales));
        test("Равенство сумм, порядок по id", service.topSales(List.of(c,b),165,1).equals(List.of(b)));
        test("Лимит 0", service.topSales(sales,0,0).isEmpty());
        test("Пустой максимум", service.maxSale(List.of()).isEmpty());
        test("Максимум 165", service.maxSale(sales).orElseThrow().equals(b));
        test("Итог Lee = 200", service.totalsByManager(sales).get("Lee") == 200);
        test("Среднее X = 100", service.averageByRegion(sales,"X") == 100);
        test("Нет региона Y", service.averageByRegion(sales,"Y") == 0);
        reject("Лимит −1", () -> service.topSales(sales,0,-1));
        reject("Пустой id", () -> new Sale("", "Lee", "X", 0));
        reject("Сумма NaN", () -> new Sale("S", "Lee", "X", Double.NaN));
    }
}
