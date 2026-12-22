package ru.edu.pr06;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Path path = Path.of(args.length == 0 ? "data/sample.csv" : args[0]);
        Warehouse warehouse = new Warehouse();
        try (var file = Files.newBufferedReader(path)) {
            if (!"code;name;category;quantity".equals(file.readLine()))
                throw new IOException("Неверный заголовок CSV");
            int number = 1;
            String line;
            while ((line = file.readLine()) != null) {
                number++;
                try {
                    String[] f = line.split(";", -1);
                    if (f.length != 4) throw new IllegalArgumentException("Ожидалось четыре поля");
                    Arrays.setAll(f, i -> f[i].strip());
                    warehouse.addItem(new StockItem(f[0], f[1], Category.valueOf(f[2]), Integer.parseInt(f[3])));
                } catch (IllegalArgumentException ex) {
                    System.out.println("Строка " + number + " — " + ex.getMessage());
                }
            }
        }
        for (Category category : warehouse.categories())
            System.out.println(category + " " + warehouse.findByCategory(category));
        System.out.println(warehouse.totalsByCategory());
    }
}
