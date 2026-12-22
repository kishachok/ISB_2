package ru.edu.pr08;

import java.io.*;
import java.nio.file.*;

public class ClientImporter {
    private final ClientCsvParser parser = new ClientCsvParser();
    private final ClientValidator validator = new ClientValidator();
    private final ClientRepository repository;

    public ClientImporter(ClientRepository repository) { this.repository = repository; }

    public ImportResult importFile(Path path) throws IOException {
        var result = new ImportResult();
        try (var reader = Files.newBufferedReader(path)) {
            String header = reader.readLine();
            if (header == null || !header.replaceFirst("^\uFEFF", "").equals("inn;name;email"))
                throw new IOException("Ожидался заголовок inn;name;email");
            int number = 1;
            String line;
            while ((line = reader.readLine()) != null) {
                number++;
                try {
                    var draft = parser.parse(line, number);
                    var errors = validator.validate(draft);
                    if (!errors.isEmpty()) throw new IllegalArgumentException(String.join(", ", errors));
                    if (repository.findByInn(draft.inn()) != null)
                        throw new IllegalArgumentException("Повтор ИНН " + draft.inn());
                    repository.save(new Client(draft.inn(), draft.name(), draft.email()));
                    result.addAccepted();
                } catch (IllegalArgumentException ex) {
                    result.addError(new ImportError(number, ex.getMessage()));
                }
            }
        }
        return result;
    }
}
