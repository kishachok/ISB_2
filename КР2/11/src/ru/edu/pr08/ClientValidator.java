package ru.edu.pr08;

import java.util.*;

public class ClientValidator {
    public List<String> validate(ClientDraft draft) {
        List<String> errors = new ArrayList<>();
        if (!draft.inn().matches("[0-9]{10}([0-9]{2})?")) errors.add("ИНН должен содержать 10 или 12 цифр");
        if (draft.name().isBlank()) errors.add("Не указано имя");
        if (!draft.email().matches("[^@\\s]+@[^@\\s]+")) errors.add("Неверный email");
        return errors;
    }
}
