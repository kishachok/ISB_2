package ru.edu.pr07;

public record DeliveryRequest(DeliveryType type, double distanceKm, double weightKg, double orderAmount) {
    public DeliveryRequest {
        if (type == null) throw new IllegalArgumentException("Не задан способ доставки");
        if (!Double.isFinite(distanceKm) || distanceKm < 0)
            throw new IllegalArgumentException("Некорректное расстояние");
        if (!Double.isFinite(weightKg) || weightKg <= 0)
            throw new IllegalArgumentException("Некорректная масса");
        if (!Double.isFinite(orderAmount) || orderAmount < 0)
            throw new IllegalArgumentException("Некорректная сумма");
    }
}
