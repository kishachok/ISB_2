package ru.edu.pr08;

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
        var repo = new ClientRepository();
        var importer = new ClientImporter(repo);
        Path path = Files.createTempFile("clients", ".csv");
        try {
            Files.write(path, List.of("inn;name;email",
                "0123456789;First;a@b", "0123456789;Second;c@d", "12345678901;X;a@b",
                "1234567890;Y;a@@b", "1234567890;Z;", "bad", "1234567890; ;a@b",
                "123456789012;Last;b@c"));
            var result = importer.importFile(path);
            test("ИНН 10 и 12 цифр", result.accepted() == 2);
            test("Первое имя сохранено", repo.findByInn("0123456789").name().equals("First"));
            test("Шесть отказов", result.errors().size() == 6);
            String[] reasons = {"Повтор", "ИНН", "email", "email", "три поля", "имя"};
            for (int i = 0; i < reasons.length; i++) {
                var error = result.errors().get(i);
                test("Строка " + (i + 3) + " — " + reasons[i],
                    error.lineNumber() == i + 3 && error.message().contains(reasons[i]));
            }
            test("После ошибок импорт продолжен", repo.findByInn("123456789012") != null);
        } finally {
            Files.deleteIfExists(path);
        }
        try {
            importer.importFile(path);
            throw new AssertionError();
        } catch (NoSuchFileException ex) {
            test("Нет файла", true);
        }
    }
}
