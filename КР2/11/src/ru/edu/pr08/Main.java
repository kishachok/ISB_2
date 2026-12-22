package ru.edu.pr08;

import java.io.*;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Path path = Path.of(args.length == 0 ? "data/sample.csv" : args[0]);
        var result = new ClientImporter(new ClientRepository()).importFile(path);
        System.out.printf("Принято %d, отклонено %d%n", result.accepted(), result.errors().size());
        for (var error : result.errors())
            System.out.printf("Строка %d — %s%n", error.lineNumber(), error.message());
    }
}
