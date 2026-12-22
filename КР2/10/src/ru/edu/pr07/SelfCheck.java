package ru.edu.pr07;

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
        var service = new DeliveryService(new DeliveryPolicyFactory());
        var cargo = DeliveryType.CARGO;
        test("Самовывоз — 0", service.calculate(new DeliveryRequest(DeliveryType.PICKUP,0,10,1000)) == 0);
        test("Курьер 12 км — 294", service.calculate(new DeliveryRequest(DeliveryType.STANDARD,12,20,0)) == 294);
        test("Экспресс 15 км — 675", service.calculate(new DeliveryRequest(DeliveryType.EXPRESS,15,5,0)) == 675);
        reject("Экспресс 16 км", () -> service.calculate(new DeliveryRequest(DeliveryType.EXPRESS,16,5,0)));
        test("Груз 35 кг, 10 км — 1050", service.calculate(new DeliveryRequest(cargo,10,35,0)) == 1050);
        reject("Груз 35,01 кг", () -> service.calculate(new DeliveryRequest(cargo,10,35.01,0)));
        reject("Нулевая масса", () -> new DeliveryRequest(cargo,0,0,0));
        reject("Нет способа", () -> new DeliveryRequest(null,0,1,1));
        reject("Отрицательная сумма", () -> new DeliveryRequest(cargo,0,1,-1));
        reject("Расстояние NaN", () -> new DeliveryRequest(cargo,Double.NaN,1,1));
    }
}
