package ru.edu.pr09;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Path path = Path.of(args.length == 0 ? "data/sample.csv" : args[0]);
        List<Sale> sales = new ArrayList<>();
        try (var file = Files.newBufferedReader(path)) {
            if (!"id;manager;region;amount".equals(file.readLine()))
                throw new IOException("Неверный заголовок CSV");
            int number = 1;
            String line;
            while ((line = file.readLine()) != null) {
                number++;
                try {
                    String[] f = line.split(";", -1);
                    if (f.length != 4) throw new IllegalArgumentException("Ожидалось четыре поля");
                    Arrays.setAll(f, i -> f[i].strip());
                    sales.add(new Sale(f[0], f[1], f[2], Double.parseDouble(f[3])));
                } catch (IllegalArgumentException ex) {
                    System.out.println("Строка " + number + " — " + ex.getMessage());
                }
            }
        }
        var service = new SalesAnalyticsService();
        for (Sale sale : service.topSales(sales, 100000, 3))
            System.out.println(sale.id() + " " + sale.amount());
        System.out.println("Максимум — " + service.maxSale(sales).map(Sale::id).orElse("нет"));
        System.out.println(service.totalsByManager(sales));
        System.out.println("Среднее (Moscow) — " + service.averageByRegion(sales, "Moscow"));
        System.out.println("Крупных продаж — " + service.countLargeSales(sales));
    }
}
