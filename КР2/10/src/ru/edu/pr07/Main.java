package ru.edu.pr07;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Path path = Path.of(args.length == 0 ? "data/sample.csv" : args[0]);
        DeliveryService service = new DeliveryService(new DeliveryPolicyFactory());
        try (var file = Files.newBufferedReader(path)) {
            if (!"type;distanceKm;weightKg;orderAmount".equals(file.readLine()))
                throw new IOException("Неверный заголовок CSV");
            int number = 1;
            String line;
            while ((line = file.readLine()) != null) {
                number++;
                try {
                    String[] f = line.split(";", -1);
                    if (f.length != 4) throw new IllegalArgumentException("Ожидалось четыре поля");
                    Arrays.setAll(f, i -> f[i].strip());
                    var request = new DeliveryRequest(DeliveryType.valueOf(f[0]),
                        Double.parseDouble(f[1]), Double.parseDouble(f[2]), Double.parseDouble(f[3]));
                    System.out.printf(Locale.US, "%s %.2f руб.%n", request.type(), service.calculate(request));
                } catch (IllegalArgumentException ex) {
                    System.out.println("Строка " + number + " — " + ex.getMessage());
                }
            }
        }
        
    }
}
